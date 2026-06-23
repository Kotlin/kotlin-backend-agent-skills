package com.example.inventory.repository

import com.example.inventory.domain.Product
import org.springframework.data.jpa.repository.EntityGraph
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.Query

interface ProductRepository : JpaRepository<Product, Long> {
    @EntityGraph(attributePaths = ["variants"])
    @Query("SELECT DISTINCT p FROM Product p")
    fun findAllWithVariants(): List<Product>
}
