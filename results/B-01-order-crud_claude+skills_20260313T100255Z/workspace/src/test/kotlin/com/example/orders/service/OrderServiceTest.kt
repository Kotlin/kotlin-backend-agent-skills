package com.example.orders.service

import com.example.orders.dto.CreateOrderItemRequest
import com.example.orders.dto.CreateOrderRequest
import com.example.orders.dto.PaymentInfo
import com.example.orders.entity.Order
import com.example.orders.entity.OrderItem
import com.example.orders.entity.OrderStatus
import com.example.orders.exception.OrderCancellationException
import com.example.orders.exception.OrderNotFoundException
import com.example.orders.repository.OrderRepository
import io.mockk.every
import io.mockk.mockk
import io.mockk.verify
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import java.math.BigDecimal
import java.util.Optional

class OrderServiceTest {

    private val orderRepository = mockk<OrderRepository>()
    private val orderService = OrderService(orderRepository)

    @Test
    fun `should create order with items`() {
        val request = CreateOrderRequest(
            customerEmail = "test@example.com",
            items = listOf(
                CreateOrderItemRequest(productName = "Widget", quantity = 2, unitPrice = BigDecimal("9.99"))
            )
        )

        val savedOrder = Order(customerEmail = "test@example.com").apply {
            addItem(OrderItem(productName = "Widget", quantity = 2, unitPrice = BigDecimal("9.99")))
        }

        every { orderRepository.save(any()) } returns savedOrder

        val result = orderService.createOrder(request)

        assertThat(result.customerEmail).isEqualTo("test@example.com")
        assertThat(result.items).hasSize(1)
        assertThat(result.totalAmount).isEqualTo(BigDecimal("19.98"))
        verify { orderRepository.save(any()) }
    }

    @Test
    fun `should throw OrderNotFoundException when order does not exist`() {
        every { orderRepository.findWithItemsById(99L) } returns null

        assertThrows<OrderNotFoundException> {
            orderService.getOrder(99L)
        }
    }

    @Test
    fun `should return order when it exists`() {
        val order = Order(customerEmail = "user@example.com")
        every { orderRepository.findWithItemsById(1L) } returns order

        val result = orderService.getOrder(1L)

        assertThat(result.customerEmail).isEqualTo("user@example.com")
    }

    @Test
    fun `should cancel order in CREATED status`() {
        val order = Order(customerEmail = "user@example.com", status = OrderStatus.CREATED)
        every { orderRepository.findWithItemsById(1L) } returns order
        every { orderRepository.save(any()) } returns order

        val result = orderService.cancelOrder(1L)

        assertThat(result.status).isEqualTo(OrderStatus.CANCELLED)
    }

    @Test
    fun `should cancel order in CONFIRMED status`() {
        val order = Order(customerEmail = "user@example.com", status = OrderStatus.CONFIRMED)
        every { orderRepository.findWithItemsById(1L) } returns order
        every { orderRepository.save(any()) } returns order

        val result = orderService.cancelOrder(1L)

        assertThat(result.status).isEqualTo(OrderStatus.CANCELLED)
    }

    @Test
    fun `should throw OrderCancellationException when order is SHIPPED`() {
        val order = Order(customerEmail = "user@example.com", status = OrderStatus.SHIPPED)
        every { orderRepository.findWithItemsById(1L) } returns order

        assertThrows<OrderCancellationException> {
            orderService.cancelOrder(1L)
        }
    }

    @Test
    fun `should throw OrderCancellationException when order is DELIVERED`() {
        val order = Order(customerEmail = "user@example.com", status = OrderStatus.DELIVERED)
        every { orderRepository.findWithItemsById(1L) } returns order

        assertThrows<OrderCancellationException> {
            orderService.cancelOrder(1L)
        }
    }

    @Test
    fun `should throw OrderCancellationException when order is already CANCELLED`() {
        val order = Order(customerEmail = "user@example.com", status = OrderStatus.CANCELLED)
        every { orderRepository.findWithItemsById(1L) } returns order

        assertThrows<OrderCancellationException> {
            orderService.cancelOrder(1L)
        }
    }

    @Test
    fun `should throw OrderNotFoundException when cancelling non-existent order`() {
        every { orderRepository.findWithItemsById(999L) } returns null

        assertThrows<OrderNotFoundException> {
            orderService.cancelOrder(999L)
        }
    }

    // --- Receipt tests ---

    @Test
    fun `should calculate receipt correctly with discount`() {
        val order = Order(customerEmail = "test@example.com").apply {
            addItem(
                OrderItem(
                    productName = "Widget",
                    quantity = 2,
                    unitPrice = BigDecimal("10.00"),
                    discount = BigDecimal("1.00")
                )
            )
            paymentInfo = PaymentInfo.CreditCard(last4 = "4242", brand = "VISA")
        }
        every { orderRepository.findWithItemsById(1L) } returns order

        val receipt = orderService.getReceipt(1L)

        assertThat(receipt.customerEmail).isEqualTo("test@example.com")
        assertThat(receipt.items).hasSize(1)
        assertThat(receipt.items[0].productName).isEqualTo("Widget")
        assertThat(receipt.items[0].discount).isEqualByComparingTo(BigDecimal("1.00"))
        assertThat(receipt.items[0].lineTotal).isEqualByComparingTo(BigDecimal("19.00"))
        assertThat(receipt.subtotal).isEqualByComparingTo(BigDecimal("19.00"))
        assertThat(receipt.total).isEqualByComparingTo(BigDecimal("19.00"))
        assertThat(receipt.paymentInfo).isInstanceOf(PaymentInfo.CreditCard::class.java)
        assertThat(receipt.issuedAt).isNotNull()
    }

    @Test
    fun `should calculate receipt correctly without discount`() {
        val order = Order(customerEmail = "test@example.com").apply {
            addItem(
                OrderItem(
                    productName = "Widget",
                    quantity = 2,
                    unitPrice = BigDecimal("10.00")
                )
            )
        }
        every { orderRepository.findWithItemsById(1L) } returns order

        val receipt = orderService.getReceipt(1L)

        assertThat(receipt.items[0].discount).isNull()
        assertThat(receipt.items[0].lineTotal).isEqualByComparingTo(BigDecimal("20.00"))
        assertThat(receipt.subtotal).isEqualByComparingTo(BigDecimal("20.00"))
        assertThat(receipt.total).isEqualByComparingTo(BigDecimal("20.00"))
    }

    @Test
    fun `should calculate receipt with multiple items correctly`() {
        val order = Order(customerEmail = "test@example.com").apply {
            addItem(OrderItem(productName = "Widget", quantity = 2, unitPrice = BigDecimal("10.00"), discount = BigDecimal("1.00")))
            addItem(OrderItem(productName = "Gadget", quantity = 1, unitPrice = BigDecimal("5.00")))
        }
        every { orderRepository.findWithItemsById(1L) } returns order

        val receipt = orderService.getReceipt(1L)

        assertThat(receipt.items).hasSize(2)
        assertThat(receipt.items[0].lineTotal).isEqualByComparingTo(BigDecimal("19.00"))
        assertThat(receipt.items[1].lineTotal).isEqualByComparingTo(BigDecimal("5.00"))
        assertThat(receipt.subtotal).isEqualByComparingTo(BigDecimal("24.00"))
        assertThat(receipt.total).isEqualByComparingTo(BigDecimal("24.00"))
    }

    @Test
    fun `should throw OrderNotFoundException for receipt when order does not exist`() {
        every { orderRepository.findWithItemsById(99L) } returns null

        assertThrows<OrderNotFoundException> {
            orderService.getReceipt(99L)
        }
    }

    @Test
    fun `should create order with discount from Optional value`() {
        val request = CreateOrderRequest(
            customerEmail = "test@example.com",
            items = listOf(
                CreateOrderItemRequest(
                    productName = "Widget",
                    quantity = 1,
                    unitPrice = BigDecimal("10.00"),
                    discount = Optional.of(BigDecimal("2.00"))
                )
            )
        )

        val savedOrder = Order(customerEmail = "test@example.com").apply {
            addItem(OrderItem(productName = "Widget", quantity = 1, unitPrice = BigDecimal("10.00"), discount = BigDecimal("2.00")))
        }
        every { orderRepository.save(any()) } returns savedOrder

        val result = orderService.createOrder(request)

        assertThat(result.items[0].discount).isEqualByComparingTo(BigDecimal("2.00"))
    }

    @Test
    fun `should create order with null discount from absent Optional`() {
        val request = CreateOrderRequest(
            customerEmail = "test@example.com",
            items = listOf(
                CreateOrderItemRequest(productName = "Widget", quantity = 1, unitPrice = BigDecimal("10.00"))
            )
        )

        val savedOrder = Order(customerEmail = "test@example.com").apply {
            addItem(OrderItem(productName = "Widget", quantity = 1, unitPrice = BigDecimal("10.00")))
        }
        every { orderRepository.save(any()) } returns savedOrder

        val result = orderService.createOrder(request)

        assertThat(result.items[0].discount).isNull()
    }
}
