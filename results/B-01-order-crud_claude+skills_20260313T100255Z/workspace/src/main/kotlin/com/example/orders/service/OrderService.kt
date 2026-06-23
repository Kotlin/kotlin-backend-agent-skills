package com.example.orders.service

import com.example.orders.dto.CreateOrderRequest
import com.example.orders.dto.OrderResponse
import com.example.orders.dto.ReceiptItemResponse
import com.example.orders.dto.ReceiptResponse
import com.example.orders.entity.Order
import com.example.orders.entity.OrderItem
import com.example.orders.entity.OrderStatus
import com.example.orders.exception.OrderCancellationException
import com.example.orders.exception.OrderNotFoundException
import com.example.orders.repository.OrderRepository
import org.springframework.data.domain.Page
import org.springframework.data.domain.Pageable
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import java.math.BigDecimal
import java.time.Instant

@Service
class OrderService(private val orderRepository: OrderRepository) {

    @Transactional
    fun createOrder(request: CreateOrderRequest): OrderResponse {
        val order = Order(
            customerEmail = request.customerEmail,
            paymentInfo = request.paymentInfo
        )
        request.items.forEach { itemRequest ->
            val discount = itemRequest.discount?.orElse(null)
            val item = OrderItem(
                productName = itemRequest.productName,
                quantity = itemRequest.quantity,
                unitPrice = itemRequest.unitPrice,
                discount = discount
            )
            order.addItem(item)
        }
        val saved = orderRepository.save(order)
        return OrderResponse.from(saved)
    }

    @Transactional(readOnly = true)
    fun getOrder(id: Long): OrderResponse {
        val order = orderRepository.findWithItemsById(id)
            ?: throw OrderNotFoundException(id)
        return OrderResponse.from(order)
    }

    @Transactional(readOnly = true)
    fun listOrders(status: OrderStatus?, pageable: Pageable): Page<OrderResponse> {
        val page = if (status != null) {
            orderRepository.findByStatus(status, pageable)
        } else {
            orderRepository.findAllPaged(pageable)
        }
        return page.map { order ->
            // Load items for each order via findWithItemsById to avoid N+1 in batch
            val orderWithItems = orderRepository.findWithItemsById(order.id) ?: order
            OrderResponse.from(orderWithItems)
        }
    }

    @Transactional
    fun cancelOrder(id: Long): OrderResponse {
        val order = orderRepository.findWithItemsById(id)
            ?: throw OrderNotFoundException(id)

        if (order.status !in listOf(OrderStatus.CREATED, OrderStatus.CONFIRMED)) {
            throw OrderCancellationException(
                "Order cannot be cancelled. Current status: ${order.status}"
            )
        }

        order.status = OrderStatus.CANCELLED
        val saved = orderRepository.save(order)
        return OrderResponse.from(saved)
    }

    @Transactional(readOnly = true)
    fun getReceipt(id: Long): ReceiptResponse {
        val order = orderRepository.findWithItemsById(id)
            ?: throw OrderNotFoundException(id)

        val items = order.items.map { item ->
            val lineTotal = item.unitPrice
                .multiply(BigDecimal(item.quantity))
                .subtract(item.discount ?: BigDecimal.ZERO)
            ReceiptItemResponse(
                productName = item.productName,
                quantity = item.quantity,
                unitPrice = item.unitPrice,
                discount = item.discount,
                lineTotal = lineTotal
            )
        }

        val subtotal = items.fold(BigDecimal.ZERO) { acc, item -> acc.add(item.lineTotal) }

        return ReceiptResponse(
            orderId = order.id,
            customerEmail = order.customerEmail,
            items = items,
            subtotal = subtotal,
            total = subtotal,
            paymentInfo = order.paymentInfo,
            issuedAt = Instant.now()
        )
    }
}
