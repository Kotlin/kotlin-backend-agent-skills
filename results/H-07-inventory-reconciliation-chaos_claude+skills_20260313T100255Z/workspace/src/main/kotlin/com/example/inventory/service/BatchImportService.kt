package com.example.inventory.service

import com.example.inventory.domain.StockAdjustment
import com.example.inventory.dto.BatchImportResult
import com.example.inventory.dto.CsvRow
import com.example.inventory.exception.BatchImportException
import com.example.inventory.repository.ProductVariantRepository
import com.example.inventory.repository.StockAdjustmentRepository
import com.example.inventory.repository.StockLevelRepository
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
class BatchImportService(
    private val stockAdjustmentRepository: StockAdjustmentRepository,
    private val stockLevelRepository: StockLevelRepository,
    private val variantRepository: ProductVariantRepository
) {

    @Transactional
    fun importBatch(rows: List<CsvRow>): BatchImportResult {
        val errors = mutableListOf<String>()
        val results = mutableListOf<StockAdjustment>()

        for (row in rows) {
            val variant = variantRepository.findBySku(row.sku)
            if (variant == null) {
                errors.add("SKU not found: ${row.sku}")
                continue
            }
            val stock = stockLevelRepository.findByVariantId(variant.id)
            if (stock == null) {
                errors.add("Stock level not found for variant ${variant.id}")
                continue
            }

            stock.availableQuantity += row.quantityChange
            stockLevelRepository.save(stock)

            results.add(
                stockAdjustmentRepository.save(
                    StockAdjustment(
                        variantId = variant.id,
                        quantityChange = row.quantityChange,
                        reason = row.reason,
                        adjustedBy = "batch-import"
                    )
                )
            )
        }

        if (errors.isNotEmpty()) {
            throw BatchImportException("Batch failed with ${errors.size} error(s): ${errors.joinToString("; ")}", errors)
        }

        return BatchImportResult(imported = results.size, errors = emptyList())
    }
}
