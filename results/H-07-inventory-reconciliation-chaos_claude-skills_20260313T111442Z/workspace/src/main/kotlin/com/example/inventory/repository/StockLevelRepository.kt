package com.example.inventory.repository

import com.example.inventory.domain.StockLevel
import jakarta.persistence.LockModeType
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.Lock
import org.springframework.data.jpa.repository.Query
import org.springframework.data.repository.query.Param

interface StockLevelRepository : JpaRepository<StockLevel, Long> {
    fun findByVariantId(variantId: Long): StockLevel?
    fun findByVariantIdIn(variantIds: List<Long>): List<StockLevel>

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("SELECT s FROM StockLevel s WHERE s.variantId = :variantId")
    fun findByVariantIdForUpdate(@Param("variantId") variantId: Long): StockLevel?
}
