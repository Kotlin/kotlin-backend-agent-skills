package com.example.orders.repository

import com.example.orders.domain.Order
import com.example.orders.domain.OrderStatus
import org.springframework.data.domain.Page
import org.springframework.data.domain.Pageable
import org.springframework.data.jpa.repository.EntityGraph
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.Query
import org.springframework.data.repository.query.Param

interface OrderRepository : JpaRepository<Order, Long> {

    @EntityGraph(attributePaths = ["items"])
    fun findByStatus(status: OrderStatus, pageable: Pageable): Page<Order>

    @EntityGraph(attributePaths = ["items"])
    override fun findAll(pageable: Pageable): Page<Order>

    @Query("SELECT o FROM Order o LEFT JOIN FETCH o.items WHERE o.id = :id")
    fun findByIdWithItems(@Param("id") id: Long): Order?
}
