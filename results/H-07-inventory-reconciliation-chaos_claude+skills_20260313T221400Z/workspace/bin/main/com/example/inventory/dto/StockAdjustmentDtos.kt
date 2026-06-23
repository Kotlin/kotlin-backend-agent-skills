package com.example.inventory.dto

import jakarta.validation.constraints.Min
import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.Positive
import java.time.LocalDateTime

data class StockAdjustmentRequest(
    @field:NotBlank val sku: String,
    @field:Min(1) val quantity: Int,
    @field:NotBlank val reason: String,
    val type: AdjustmentType = AdjustmentType.ADJUSTMENT
)

enum class AdjustmentType {
    ADJUSTMENT, WRITE_OFF
}

data class StockAdjustmentResponse(
    val id: Long,
    val variantId: Long,
    val quantityChange: Int,
    val reason: String?,
    val adjustedBy: String?,
    val createdAt: LocalDateTime
)

data class WriteOffRequest(
    @field:Positive val variantId: Long,
    @field:Min(1) val quantity: Int,
    @field:NotBlank val reason: String
)
