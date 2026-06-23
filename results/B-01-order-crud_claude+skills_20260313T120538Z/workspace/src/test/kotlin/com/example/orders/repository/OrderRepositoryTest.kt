package com.example.orders.repository

import com.example.orders.domain.Order
import com.example.orders.domain.OrderItem
import com.example.orders.domain.OrderStatus
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager
import org.springframework.data.domain.PageRequest
import java.math.BigDecimal

@DataJpaTest
class OrderRepositoryTest {

    @Autowired
    private lateinit var orderRepository: OrderRepository

    @Autowired
    private lateinit var entityManager: TestEntityManager

    private fun persistOrder(
        email: String = "test@example.com",
        status: OrderStatus = OrderStatus.CREATED,
        withItem: Boolean = true
    ): Order {
        val order = Order(customerEmail = email)
        order.status = status
        if (withItem) {
            order.items.add(OrderItem("Widget", 1, BigDecimal("10.00")))
        }
        order.computeAndSetTotal()
        return entityManager.persistAndFlush(order)
    }

    @Test
    fun `should save and find order by id`() {
        val saved = persistOrder(email = "save@example.com")
        entityManager.clear()

        val found = orderRepository.findById(saved.id)

        assertThat(found).isPresent
        assertThat(found.get().customerEmail).isEqualTo("save@example.com")
        assertThat(found.get().status).isEqualTo(OrderStatus.CREATED)
    }

    @Test
    fun `should find order with items by id`() {
        val saved = persistOrder(email = "items@example.com", withItem = true)
        entityManager.clear()

        val found = orderRepository.findByIdWithItems(saved.id)

        assertThat(found).isNotNull
        assertThat(found!!.items).hasSize(1)
        assertThat(found.items[0].productName).isEqualTo("Widget")
    }

    @Test
    fun `should return null when finding non-existent order`() {
        val found = orderRepository.findByIdWithItems(9999L)

        assertThat(found).isNull()
    }

    @Test
    fun `should find orders by status with pagination`() {
        persistOrder(email = "created1@example.com", status = OrderStatus.CREATED)
        persistOrder(email = "created2@example.com", status = OrderStatus.CREATED)
        persistOrder(email = "confirmed@example.com", status = OrderStatus.CONFIRMED)
        entityManager.clear()

        val pageable = PageRequest.of(0, 20)
        val result = orderRepository.findByStatus(OrderStatus.CREATED, pageable)

        assertThat(result.totalElements).isEqualTo(2)
        assertThat(result.content).allMatch { it.status == OrderStatus.CREATED }
    }

    @Test
    fun `should return empty page when no orders match status`() {
        persistOrder(status = OrderStatus.CREATED)
        entityManager.clear()

        val pageable = PageRequest.of(0, 20)
        val result = orderRepository.findByStatus(OrderStatus.SHIPPED, pageable)

        assertThat(result.totalElements).isEqualTo(0)
        assertThat(result.content).isEmpty()
    }

    @Test
    fun `should list all orders with pagination`() {
        persistOrder(email = "a@example.com")
        persistOrder(email = "b@example.com")
        persistOrder(email = "c@example.com")
        entityManager.clear()

        val pageable = PageRequest.of(0, 2)
        val result = orderRepository.findAll(pageable)

        assertThat(result.totalElements).isEqualTo(3)
        assertThat(result.content).hasSize(2)
        assertThat(result.totalPages).isEqualTo(2)
    }

    @Test
    fun `should compute total amount from items`() {
        val order = Order(customerEmail = "total@example.com")
        order.items.add(OrderItem("Product A", 2, BigDecimal("15.00")))
        order.items.add(OrderItem("Product B", 3, BigDecimal("10.00")))
        order.computeAndSetTotal()
        val saved = entityManager.persistAndFlush(order)
        entityManager.clear()

        val found = orderRepository.findById(saved.id)

        assertThat(found).isPresent
        assertThat(found.get().totalAmount).isEqualByComparingTo(BigDecimal("60.00"))
    }

    @Test
    fun `should cascade delete items when order is deleted`() {
        val saved = persistOrder(withItem = true)
        val orderId = saved.id
        entityManager.clear()

        orderRepository.deleteById(orderId)
        entityManager.flush()

        assertThat(orderRepository.findById(orderId)).isEmpty
    }
}
