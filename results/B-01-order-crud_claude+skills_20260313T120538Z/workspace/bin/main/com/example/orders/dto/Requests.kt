package com.example.orders.dto

import com.example.orders.domain.PaymentInfo
import jakarta.validation.Valid
import jakarta.validation.constraints.*
import java.math.BigDecimal
import java.util.Optional

data class CreateOrderRequest(
    @field:NotBlank(message = "Customer email is required")
    @field:Email(message = "Customer email must be a valid email address")
    val customerEmail: String,

    @field:NotEmpty(message = "Order must contain at least one item")
    @field:Valid
    val items: List<CreateOrderItemRequest>,

    val paymentInfo: PaymentInfo? = null
)

data class CreateOrderItemRequest(
    @field:NotBlank(message = "Product name is required")
    val productName: String,

    @field:Positive(message = "Quantity must be greater than 0")
    val quantity: Int,

    @field:DecimalMin(value = "0.01", message = "Unit price must be greater than 0")
    val unitPrice: BigDecimal,

    // null = field absent in JSON, Optional.empty() = explicit null, Optional.of(v) = value
    val discount: Optional<BigDecimal>? = null
)
