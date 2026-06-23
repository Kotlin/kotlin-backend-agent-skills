package com.example.orders.domain

import jakarta.persistence.*
import java.math.BigDecimal
import java.time.Instant
import com.example.orders.domain.PaymentInfoConverter

@Entity
@Table(name = "orders")
class Order(
    @Column(name = "customer_email", nullable = false)
    var customerEmail: String
) {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    var status: OrderStatus = OrderStatus.CREATED

    @Column(name = "total_amount", nullable = false, precision = 19, scale = 2)
    var totalAmount: BigDecimal = BigDecimal.ZERO

    @Column(name = "created_at", nullable = false)
    var createdAt: Instant = Instant.now()

    @Column(name = "updated_at", nullable = false)
    var updatedAt: Instant = Instant.now()

    @Column(name = "payment_info", length = 2048)
    @Convert(converter = PaymentInfoConverter::class)
    var paymentInfo: PaymentInfo? = null

    @OneToMany(cascade = [CascadeType.ALL], orphanRemoval = true, fetch = FetchType.LAZY)
    @JoinColumn(name = "order_id", nullable = false)
    val items: MutableList<OrderItem> = mutableListOf()

    fun computeAndSetTotal() {
        totalAmount = items.sumOf { item ->
            val lineDiscount = item.discount ?: BigDecimal.ZERO
            item.unitPrice.multiply(item.quantity.toBigDecimal()).subtract(lineDiscount)
        }
    }

    @PrePersist
    fun prePersist() {
        val now = Instant.now()
        createdAt = now
        updatedAt = now
        computeAndSetTotal()
    }

    @PreUpdate
    fun preUpdate() {
        updatedAt = Instant.now()
        computeAndSetTotal()
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is Order) return false
        return id != 0L && id == other.id
    }

    override fun hashCode(): Int = javaClass.hashCode()

    override fun toString(): String = "Order(id=$id, status=$status, customerEmail=$customerEmail)"
}
