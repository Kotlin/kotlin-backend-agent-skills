package com.example.transfer.entity

import jakarta.persistence.*
import java.math.BigDecimal
import java.time.Instant

enum class TransferStatus {
    SUCCESS, FAILED
}

@Entity
@Table(name = "transfer_logs")
class TransferLog(
    @Column(name = "from_account_id", nullable = false)
    val fromAccountId: Long,

    @Column(name = "to_account_id", nullable = false)
    val toAccountId: Long,

    @Column(nullable = false, precision = 19, scale = 4)
    val amount: BigDecimal,

    @Column(name = "transfer_timestamp", nullable = false)
    val timestamp: Instant,

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    val status: TransferStatus,

    @Column
    val reason: String? = null
) {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0

    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is TransferLog) return false
        return id != 0L && id == other.id
    }

    override fun hashCode(): Int = javaClass.hashCode()

    override fun toString(): String = "TransferLog(id=$id, status=$status, amount=$amount)"
}
