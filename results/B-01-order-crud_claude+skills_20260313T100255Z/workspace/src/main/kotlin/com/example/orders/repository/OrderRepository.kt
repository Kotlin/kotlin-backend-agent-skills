package com.example.orders.repository

import com.example.orders.entity.Order
import com.example.orders.entity.OrderStatus
import org.springframework.data.domain.Page
import org.springframework.data.domain.Pageable
import org.springframework.data.jpa.repository.EntityGraph
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.Query
import org.springframework.stereotype.Repository

@Repository
interface OrderRepository : JpaRepository<Order, Long> {

    @EntityGraph(attributePaths = ["items"])
    fun findWithItemsById(id: Long): Order?

    fun findByStatus(status: OrderStatus, pageable: Pageable): Page<Order>

    @Query("SELECT o FROM Order o")
    fun findAllPaged(pageable: Pageable): Page<Order>
}
