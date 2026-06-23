package com.example.orders.service

import com.example.orders.domain.Order
import com.example.orders.domain.OrderItem
import com.example.orders.domain.OrderStatus
import com.example.orders.dto.*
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
@Transactional
class OrderService(private val orderRepository: OrderRepository) {

    fun createOrder(request: CreateOrderRequest): OrderResponse {
        val order = Order(customerEmail = request.customerEmail)
        order.paymentInfo = request.paymentInfo
        request.items.forEach { itemRequest ->
            val discount = itemRequest.discount?.orElse(null)
            order.items.add(
                OrderItem(
                    productName = itemRequest.productName,
                    quantity = itemRequest.quantity,
                    unitPrice = itemRequest.unitPrice,
                    discount = discount
                )
            )
        }
        order.computeAndSetTotal()
        val saved = orderRepository.save(order)
        return toResponse(saved)
    }

    @Transactional(readOnly = true)
    fun getOrder(id: Long): OrderResponse {
        val order = orderRepository.findByIdWithItems(id)
            ?: throw OrderNotFoundException(id)
        return toResponse(order)
    }

    @Transactional(readOnly = true)
    fun listOrders(status: OrderStatus?, pageable: Pageable): Page<OrderResponse> {
        val page = if (status != null) {
            orderRepository.findByStatus(status, pageable)
        } else {
            orderRepository.findAll(pageable)
        }
        return page.map { toResponse(it) }
    }

    fun cancelOrder(id: Long): OrderResponse {
        val order = orderRepository.findByIdWithItems(id)
            ?: throw OrderNotFoundException(id)

        if (order.status !in setOf(OrderStatus.CREATED, OrderStatus.CONFIRMED)) {
            throw OrderCancellationException(id, order.status)
        }

        order.status = OrderStatus.CANCELLED
        val saved = orderRepository.save(order)
        return toResponse(saved)
    }

    @Transactional(readOnly = true)
    fun getReceipt(id: Long): ReceiptResponse {
        val order = orderRepository.findByIdWithItems(id)
            ?: throw OrderNotFoundException(id)

        val receiptItems = order.items.map { item ->
            val lineDiscount = item.discount ?: BigDecimal.ZERO
            val lineTotal = item.unitPrice.multiply(item.quantity.toBigDecimal()).subtract(lineDiscount)
            ReceiptItemResponse(
                productName = item.productName,
                quantity = item.quantity,
                unitPrice = item.unitPrice,
                discount = item.discount,
                lineTotal = lineTotal
            )
        }

        val subtotal = receiptItems.sumOf { it.lineTotal }
        return ReceiptResponse(
            orderId = order.id,
            customerEmail = order.customerEmail,
            items = receiptItems,
            subtotal = subtotal,
            total = subtotal,
            paymentInfo = order.paymentInfo,
            issuedAt = Instant.now()
        )
    }

    private fun toResponse(order: Order): OrderResponse = OrderResponse(
        id = order.id,
        customerEmail = order.customerEmail,
        status = order.status,
        items = order.items.map { item ->
            OrderItemResponse(
                id = item.id,
                productName = item.productName,
                quantity = item.quantity,
                unitPrice = item.unitPrice,
                discount = item.discount
            )
        },
        totalAmount = order.totalAmount,
        createdAt = order.createdAt,
        updatedAt = order.updatedAt,
        paymentInfo = order.paymentInfo
    )
}
