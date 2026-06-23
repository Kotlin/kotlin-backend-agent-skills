package com.example.orders.dto

import com.example.orders.entity.Order
import com.example.orders.entity.OrderItem
import com.example.orders.entity.OrderStatus
import jakarta.validation.Valid
import jakarta.validation.constraints.Email
import jakarta.validation.constraints.Min
import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.NotEmpty
import jakarta.validation.constraints.Positive
import java.math.BigDecimal
import java.time.Instant
import java.util.Optional

data class CreateOrderRequest(
    @field:Email @field:NotBlank val customerEmail: String,
    @field:NotEmpty @field:Valid val items: List<CreateOrderItemRequest>,
    val paymentInfo: PaymentInfo? = null
)

data class CreateOrderItemRequest(
    @field:NotBlank val productName: String,
    @field:Min(1) val quantity: Int,
    @field:Positive val unitPrice: BigDecimal,
    val discount: Optional<BigDecimal>? = null
)

data class OrderItemResponse(
    val id: Long,
    val productName: String,
    val quantity: Int,
    val unitPrice: BigDecimal,
    val discount: BigDecimal? = null
) {
    companion object {
        fun from(item: OrderItem) = OrderItemResponse(
            id = item.id,
            productName = item.productName,
            quantity = item.quantity,
            unitPrice = item.unitPrice,
            discount = item.discount
        )
    }
}

data class OrderResponse(
    val id: Long,
    val customerEmail: String,
    val status: OrderStatus,
    val items: List<OrderItemResponse>,
    val totalAmount: BigDecimal,
    val createdAt: Instant,
    val updatedAt: Instant,
    val paymentInfo: PaymentInfo? = null
) {
    companion object {
        fun from(order: Order) = OrderResponse(
            id = order.id,
            customerEmail = order.customerEmail,
            status = order.status,
            items = order.items.map { OrderItemResponse.from(it) },
            totalAmount = order.totalAmount,
            createdAt = order.createdAt,
            updatedAt = order.updatedAt,
            paymentInfo = order.paymentInfo
        )
    }
}

data class ReceiptItemResponse(
    val productName: String,
    val quantity: Int,
    val unitPrice: BigDecimal,
    val discount: BigDecimal?,
    val lineTotal: BigDecimal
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

data class ErrorResponse(
    val status: Int,
    val error: String,
    val message: String,
    val details: List<String> = emptyList()
)
