package com.example.orders.dto

import com.example.orders.domain.OrderStatus
import com.example.orders.domain.PaymentInfo
import java.math.BigDecimal
import java.time.Instant

data class OrderResponse(
    val id: Long,
    val customerEmail: String,
    val status: OrderStatus,
    val items: List<OrderItemResponse>,
    val totalAmount: BigDecimal,
    val createdAt: Instant,
    val updatedAt: Instant,
    val paymentInfo: PaymentInfo? = null
)

data class OrderItemResponse(
    val id: Long,
    val productName: String,
    val quantity: Int,
    val unitPrice: BigDecimal,
    val discount: BigDecimal? = null
)

data class ReceiptResponse(
    val orderId: Long,
    val customerEmail: String,
    val items: List<ReceiptItemResponse>,
    val subtotal: BigDecimal,
    val total: BigDecimal,
    val paymentInfo: PaymentInfo?,
    val issuedAt: Instant
)

data class ReceiptItemResponse(
    val productName: String,
    val quantity: Int,
    val unitPrice: BigDecimal,
    val discount: BigDecimal?,
    val lineTotal: BigDecimal
)

data class ErrorResponse(
    val status: Int,
    val error: String,
    val message: String,
    val details: List<String> = emptyList()
)
