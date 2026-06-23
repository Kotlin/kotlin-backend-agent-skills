package com.example.orders.repository

import com.example.orders.entity.Order
import com.example.orders.entity.OrderItem
import com.example.orders.entity.OrderStatus
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager
import org.springframework.data.domain.PageRequest
import org.springframework.test.context.ActiveProfiles

@DataJpaTest
@ActiveProfiles("test")
class OrderRepositoryTest {

    @Autowired
    private lateinit var entityManager: TestEntityManager

    @Autowired
    private lateinit var orderRepository: OrderRepository

    private fun createOrder(
        email: String = "test@example.com",
        status: OrderStatus = OrderStatus.CREATED
    ): Order {
        val order = Order(customerEmail = email, status = status)
        val item = OrderItem(productName = "Widget", quantity = 1, unitPrice = java.math.BigDecimal("10.00"))
        order.addItem(item)
        return entityManager.persistAndFlush(order)
    }

    @Test
    fun `should save and retrieve order`() {
        val order = createOrder()

        val found = orderRepository.findById(order.id)

        assertThat(found).isPresent
        assertThat(found.get().customerEmail).isEqualTo("test@example.com")
    }

    @Test
    fun `should find order with items`() {
        val order = createOrder()

        val found = orderRepository.findWithItemsById(order.id)

        assertThat(found).isNotNull
        assertThat(found!!.items).hasSize(1)
        assertThat(found.items[0].productName).isEqualTo("Widget")
    }

    @Test
    fun `should return null when order not found by id`() {
        val found = orderRepository.findWithItemsById(999L)

        assertThat(found).isNull()
    }

    @Test
    fun `should find orders by status`() {
        createOrder(email = "a@example.com", status = OrderStatus.CREATED)
        createOrder(email = "b@example.com", status = OrderStatus.CONFIRMED)
        createOrder(email = "c@example.com", status = OrderStatus.CREATED)

        val page = orderRepository.findByStatus(OrderStatus.CREATED, PageRequest.of(0, 10))

        assertThat(page.totalElements).isEqualTo(2)
        assertThat(page.content).allMatch { it.status == OrderStatus.CREATED }
    }

    @Test
    fun `should paginate orders`() {
        repeat(5) { i -> createOrder(email = "user$i@example.com") }

        val page = orderRepository.findAllPaged(PageRequest.of(0, 3))

        assertThat(page.totalElements).isEqualTo(5)
        assertThat(page.content).hasSize(3)
    }

    @Test
    fun `should return empty page when no orders match status`() {
        createOrder(status = OrderStatus.CREATED)

        val page = orderRepository.findByStatus(OrderStatus.SHIPPED, PageRequest.of(0, 10))

        assertThat(page.totalElements).isEqualTo(0)
        assertThat(page.content).isEmpty()
    }

    @Test
    fun `should persist items with cascade`() {
        val order = createOrder()
        entityManager.clear()

        val found = orderRepository.findWithItemsById(order.id)

        assertThat(found).isNotNull
        assertThat(found!!.items).hasSize(1)
    }
}
