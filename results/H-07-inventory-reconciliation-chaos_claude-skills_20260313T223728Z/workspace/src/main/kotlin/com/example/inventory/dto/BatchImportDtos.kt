package com.example.inventory.dto

import jakarta.validation.Valid
import jakarta.validation.constraints.NotBlank

data class CsvRow(
    @field:NotBlank val sku: String,
    val quantityChange: Int,
    val reason: String? = null
)

data class BatchImportRequest(
    @field:Valid val rows: List<CsvRow>
)

data class BatchImportResult(
    val imported: Int,
    val errors: List<String>
)
