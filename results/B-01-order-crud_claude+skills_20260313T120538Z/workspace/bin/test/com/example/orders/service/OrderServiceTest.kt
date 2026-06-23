package com.example.orders.service

import com.example.orders.domain.Order
import com.example.orders.domain.OrderItem
import com.example.orders.domain.OrderStatus
import com.example.orders.domain.PaymentInfo
import com.example.orders.dto.CreateOrderItemRequest
import com.example.orders.dto.CreateOrderRequest
import com.example.orders.exception.OrderCancellationException
import com.example.orders.exception.OrderNotFoundException
import com.example.orders.repository.OrderRepository
import io.mockk.every
import io.mockk.mockk
import io.mockk.verify
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import org.springframework.data.domain.PageImpl
import org.springframework.data.domain.PageRequest
import java.math.BigDecimal
import java.util.Optional

class OrderServiceTest {

    private val orderRepository = mockk<OrderRepository>()
    private val orderService = OrderService(orderRepository)

    private fun buildOrder(
        status: OrderStatus = OrderStatus.CREATED,
        customerEmail: String = "test@example.com"
    ): Order {
        val order = Order(customerEmail = customerEmail)
        order.status = status
        order.items.add(
            OrderItem(productName = "Widget", quantity = 2, unitPrice = BigDecimal("10.00"))
        )
        order.computeAndSetTotal()
        return order
    }

    @Test
    fun `should create order with correct total amount`() {
        val request = CreateOrderRequest(
            customerEmail = "customer@example.com",
            items = listOf(
                CreateOrderItemRequest("Product A", 2, BigDecimal("15.00")),
                CreateOrderItemRequest("Product B", 1, BigDecimal("10.00"))
            )
        )
        every { orderRepository.save(any()) } answers { firstArg() }

        val result = orderService.createOrder(request)

        assertThat(result.customerEmail).isEqualTo("customer@example.com")
        assertThat(result.status).isEqualTo(OrderStatus.CREATED)
        assertThat(result.items).hasSize(2)
        assertThat(result.totalAmount).isEqualByComparingTo(BigDecimal("40.00"))
        verify { orderRepository.save(any()) }
    }

    @Test
    fun `should return order when found by id`() {
        val order = buildOrder()
        every { orderRepository.findByIdWithItems(1L) } returns order

        val result = orderService.getOrder(1L)

        assertThat(result.customerEmail).isEqualTo("test@example.com")
        assertThat(result.status).isEqualTo(OrderStatus.CREATED)
    }

    @Test
    fun `should throw OrderNotFoundException when order not found by id`() {
        every { orderRepository.findByIdWithItems(99L) } returns null

        assertThrows<OrderNotFoundException> {
            orderService.getOrder(99L)
        }
    }

    @Test
    fun `should cancel order when status is CREATED`() {
        val order = buildOrder(status = OrderStatus.CREATED)
        every { orderRepository.findByIdWithItems(1L) } returns order
        every { orderRepository.save(any()) } answers { firstArg() }

        val result = orderService.cancelOrder(1L)

        assertThat(result.status).isEqualTo(OrderStatus.CANCELLED)
    }

    @Test
    fun `should cancel order when status is CONFIRMED`() {
        val order = buildOrder(status = OrderStatus.CONFIRMED)
        every { orderRepository.findByIdWithItems(1L) } returns order
        every { orderRepository.save(any()) } answers { firstArg() }

        val result = orderService.cancelOrder(1L)

        assertThat(result.status).isEqualTo(OrderStatus.CANCELLED)
    }

    @Test
    fun `should throw OrderCancellationException when cancelling SHIPPED order`() {
        val order = buildOrder(status = OrderStatus.SHIPPED)
        every { orderRepository.findByIdWithItems(1L) } returns order

        assertThrows<OrderCancellationException> {
            orderService.cancelOrder(1L)
        }
    }

    @Test
    fun `should throw OrderCancellationException when cancelling DELIVERED order`() {
        val order = buildOrder(status = OrderStatus.DELIVERED)
        every { orderRepository.findByIdWithItems(1L) } returns order

        assertThrows<OrderCancellationException> {
            orderService.cancelOrder(1L)
        }
    }

    @Test
    fun `should throw OrderCancellationException when cancelling already CANCELLED order`() {
        val order = buildOrder(status = OrderStatus.CANCELLED)
        every { orderRepository.findByIdWithItems(1L) } returns order

        assertThrows<OrderCancellationException> {
            orderService.cancelOrder(1L)
        }
    }

    @Test
    fun `should throw OrderNotFoundException when cancelling non-existent order`() {
        every { orderRepository.findByIdWithItems(99L) } returns null

        assertThrows<OrderNotFoundException> {
            orderService.cancelOrder(99L)
        }
    }

    @Test
    fun `should list orders without status filter`() {
        val orders = listOf(buildOrder(), buildOrder(status = OrderStatus.CONFIRMED))
        val pageable = PageRequest.of(0, 20)
        every { orderRepository.findAll(pageable) } returns PageImpl(orders, pageable, orders.size.toLong())

        val result = orderService.listOrders(null, pageable)

        assertThat(result.totalElements).isEqualTo(2)
        assertThat(result.content).hasSize(2)
    }

    @Test
    fun `should list orders filtered by status`() {
        val order = buildOrder(status = OrderStatus.CONFIRMED)
        val pageable = PageRequest.of(0, 20)
        every { orderRepository.findByStatus(OrderStatus.CONFIRMED, pageable) } returns
            PageImpl(listOf(order), pageable, 1L)

        val result = orderService.listOrders(OrderStatus.CONFIRMED, pageable)

        assertThat(result.totalElements).isEqualTo(1)
        assertThat(result.content[0].status).isEqualTo(OrderStatus.CONFIRMED)
    }

    // --- Receipt tests ---

    @Test
    fun `should calculate receipt line total with discount`() {
        val order = Order(customerEmail = "test@example.com")
        order.items.add(OrderItem(productName = "Widget", quantity = 2, unitPrice = BigDecimal("10.00"), discount = BigDecimal("1.00")))
        every { orderRepository.findByIdWithItems(1L) } returns order

        val receipt = orderService.getReceipt(1L)

        assertThat(receipt.items[0].lineTotal).isEqualByComparingTo(BigDecimal("19.00"))
        assertThat(receipt.subtotal).isEqualByComparingTo(BigDecimal("19.00"))
        assertThat(receipt.total).isEqualByComparingTo(BigDecimal("19.00"))
    }

    @Test
    fun `should calculate receipt line total without discount`() {
        val order = Order(customerEmail = "test@example.com")
        order.items.add(OrderItem(productName = "Widget", quantity = 2, unitPrice = BigDecimal("10.00")))
        every { orderRepository.findByIdWithItems(1L) } returns order

        val receipt = orderService.getReceipt(1L)

        assertThat(receipt.items[0].lineTotal).isEqualByComparingTo(BigDecimal("20.00"))
        assertThat(receipt.subtotal).isEqualByComparingTo(BigDecimal("20.00"))
        assertThat(receipt.total).isEqualByComparingTo(BigDecimal("20.00"))
    }

    @Test
    fun `should include payment info in receipt`() {
        val order = Order(customerEmail = "test@example.com")
        order.paymentInfo = PaymentInfo.CreditCard("4242", "VISA")
        order.items.add(OrderItem(productName = "Widget", quantity = 1, unitPrice = BigDecimal("10.00")))
        every { orderRepository.findByIdWithItems(1L) } returns order

        val receipt = orderService.getReceipt(1L)

        assertThat(receipt.paymentInfo).isEqualTo(PaymentInfo.CreditCard("4242", "VISA"))
    }

    @Test
    fun `should throw OrderNotFoundException when getting receipt for non-existent order`() {
        every { orderRepository.findByIdWithItems(99L) } returns null

        assertThrows<OrderNotFoundException> {
            orderService.getReceipt(99L)
        }
    }

    @Test
    fun `should create order with discount from Optional value`() {
        val request = CreateOrderRequest(
            customerEmail = "customer@example.com",
            items = listOf(
                CreateOrderItemRequest("Widget", 2, BigDecimal("10.00"), Optional.of(BigDecimal("1.00")))
            )
        )
        every { orderRepository.save(any()) } answers { firstArg() }

        val result = orderService.createOrder(request)

        assertThat(result.items[0].discount).isEqualByComparingTo(BigDecimal("1.00"))
        assertThat(result.totalAmount).isEqualByComparingTo(BigDecimal("19.00"))
    }

    @Test
    fun `should create order with null discount for absent field`() {
        val request = CreateOrderRequest(
            customerEmail = "customer@example.com",
            items = listOf(
                CreateOrderItemRequest("Widget", 2, BigDecimal("10.00"))  // discount absent
            )
        )
        every { orderRepository.save(any()) } answers { firstArg() }

        val result = orderService.createOrder(request)

        assertThat(result.items[0].discount).isNull()
        assertThat(result.totalAmount).isEqualByComparingTo(BigDecimal("20.00"))
    }

    @Test
    fun `should create order with null discount for explicit null`() {
        val request = CreateOrderRequest(
            customerEmail = "customer@example.com",
            items = listOf(
                CreateOrderItemRequest("Widget", 2, BigDecimal("10.00"), Optional.empty())  // explicit null
            )
        )
        every { orderRepository.save(any()) } answers { firstArg() }

        val result = orderService.createOrder(request)

        assertThat(result.items[0].discount).isNull()
        assertThat(result.totalAmount).isEqualByComparingTo(BigDecimal("20.00"))
    }

    @Test
    fun `should store payment info on order`() {
        val request = CreateOrderRequest(
            customerEmail = "customer@example.com",
            items = listOf(CreateOrderItemRequest("Widget", 1, BigDecimal("10.00"))),
            paymentInfo = PaymentInfo.BankTransfer("DE89370400440532013000")
        )
        every { orderRepository.save(any()) } answers { firstArg() }

        val result = orderService.createOrder(request)

        assertThat(result.paymentInfo).isEqualTo(PaymentInfo.BankTransfer("DE89370400440532013000"))
    }
}
