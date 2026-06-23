package com.example.inventory.repository

import com.example.inventory.domain.Product
import org.springframework.data.jpa.repository.EntityGraph
import org.springframework.data.jpa.repository.JpaRepository
import java.util.Optional

interface ProductRepository : JpaRepository<Product, Long> {

    @EntityGraph(attributePaths = ["variants"])
    override fun findAll(): List<Product>

    @EntityGraph(attributePaths = ["variants"])
    override fun findById(id: Long): Optional<Product>
}
