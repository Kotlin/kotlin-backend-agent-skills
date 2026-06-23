package com.example.inventory.dto

import jakarta.validation.Valid
import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.NotNull

data class CsvRow(
    @field:NotBlank val sku: String,
    @field:NotNull val quantityChange: Int,
    val reason: String? = null
)

data class BatchImportRequest(
    @field:Valid val rows: List<CsvRow>
)

data class BatchImportResult(
    val imported: Int,
    val errors: List<String>
)
