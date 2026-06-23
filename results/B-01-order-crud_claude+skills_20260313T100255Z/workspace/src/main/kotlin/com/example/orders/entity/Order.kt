package com.example.orders.entity

import com.example.orders.converter.PaymentInfoConverter
import com.example.orders.dto.PaymentInfo
import jakarta.persistence.*
import java.math.BigDecimal
import java.time.Instant

@Entity
@Table(name = "orders")
class Order(
    @Column(name = "customer_email", nullable = false)
    var customerEmail: String,

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    var status: OrderStatus = OrderStatus.CREATED,

    @Column(name = "created_at", nullable = false, updatable = false)
    val createdAt: Instant = Instant.now(),

    @Column(name = "updated_at", nullable = false)
    var updatedAt: Instant = Instant.now(),

    @Column(name = "payment_info", columnDefinition = "TEXT")
    @Convert(converter = PaymentInfoConverter::class)
    var paymentInfo: PaymentInfo? = null
) {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0

    @OneToMany(
        mappedBy = "order",
        cascade = [CascadeType.ALL],
        orphanRemoval = true,
        fetch = FetchType.LAZY
    )
    val items: MutableList<OrderItem> = mutableListOf()

    val totalAmount: BigDecimal
        get() = items.sumOf { it.unitPrice.multiply(BigDecimal(it.quantity)) }

    fun addItem(item: OrderItem) {
        items.add(item)
        item.order = this
    }

    @PreUpdate
    fun onUpdate() {
        updatedAt = Instant.now()
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is Order) return false
        return id != 0L && id == other.id
    }

    override fun hashCode(): Int = javaClass.hashCode()

    override fun toString(): String = "Order(id=$id, customerEmail=$customerEmail, status=$status)"
}
