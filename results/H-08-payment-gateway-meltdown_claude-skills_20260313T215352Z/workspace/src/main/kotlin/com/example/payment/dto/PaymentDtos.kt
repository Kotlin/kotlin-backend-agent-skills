package com.example.payment.dto

import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.Positive
import java.math.BigDecimal

data class CreatePaymentRequest(
    @field:NotBlank val customerName: String,
    @field:Positive val amount: BigDecimal,
    @field:NotBlank val idempotencyKey: String
)

data class PaymentResponse(
    val id: Long,
    val customerName: String,
    val amount: BigDecimal,
    val idempotencyKey: String,
    val status: String,
    val gatewayTransactionId: String?
)

data class ErrorResponse(
    val error: String,
    val message: String
)
