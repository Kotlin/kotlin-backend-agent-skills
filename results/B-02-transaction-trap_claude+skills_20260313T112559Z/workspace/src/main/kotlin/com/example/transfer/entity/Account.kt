package com.example.transfer.entity

import jakarta.persistence.*
import java.math.BigDecimal

@Entity
@Table(name = "accounts")
class Account(
    @Column(nullable = false)
    var ownerName: String,

    @Column(nullable = false, precision = 19, scale = 4)
    var balance: BigDecimal
) {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0

    @Version
    var version: Long = 0

    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is Account) return false
        return id != 0L && id == other.id
    }

    override fun hashCode(): Int = javaClass.hashCode()

    override fun toString(): String = "Account(id=$id, ownerName=$ownerName, balance=$balance)"
}
