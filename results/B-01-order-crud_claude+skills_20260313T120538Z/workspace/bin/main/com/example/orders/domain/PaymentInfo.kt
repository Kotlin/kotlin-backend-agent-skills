package com.example.orders.domain

import com.fasterxml.jackson.annotation.JsonSubTypes
import com.fasterxml.jackson.annotation.JsonTypeInfo

@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, include = JsonTypeInfo.As.PROPERTY, property = "type")
@JsonSubTypes(
    JsonSubTypes.Type(value = PaymentInfo.CreditCard::class, name = "credit_card"),
    JsonSubTypes.Type(value = PaymentInfo.BankTransfer::class, name = "bank_transfer")
)
sealed class PaymentInfo {
    data class CreditCard(val last4: String, val brand: String) : PaymentInfo()
    data class BankTransfer(val iban: String) : PaymentInfo()
}
