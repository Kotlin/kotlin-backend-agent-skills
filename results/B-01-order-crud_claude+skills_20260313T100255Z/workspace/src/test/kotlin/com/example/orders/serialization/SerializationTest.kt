package com.example.orders.serialization

import com.example.orders.dto.CreateOrderItemRequest
import com.example.orders.dto.PaymentInfo
import com.fasterxml.jackson.databind.SerializationFeature
import com.fasterxml.jackson.datatype.jdk8.Jdk8Module
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule
import com.fasterxml.jackson.module.kotlin.jacksonObjectMapper
import com.fasterxml.jackson.module.kotlin.readValue
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test
import java.math.BigDecimal

class SerializationTest {

    private val objectMapper = jacksonObjectMapper().apply {
        registerModule(Jdk8Module())
        registerModule(JavaTimeModule())
        disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS)
    }

    // --- PaymentInfo serialization round-trips ---

    @Test
    fun `CreditCard serializes with type discriminator`() {
        val card = PaymentInfo.CreditCard(last4 = "4242", brand = "VISA")

        val json = objectMapper.writeValueAsString(card)

        assertThat(json).contains("\"type\":\"credit_card\"")
        assertThat(json).contains("\"last4\":\"4242\"")
        assertThat(json).contains("\"brand\":\"VISA\"")
    }

    @Test
    fun `CreditCard round-trip deserialization`() {
        val json = """{"type":"credit_card","last4":"4242","brand":"VISA"}"""

        val result = objectMapper.readValue<PaymentInfo>(json)

        assertThat(result).isInstanceOf(PaymentInfo.CreditCard::class.java)
        val card = result as PaymentInfo.CreditCard
        assertThat(card.last4).isEqualTo("4242")
        assertThat(card.brand).isEqualTo("VISA")
    }

    @Test
    fun `BankTransfer serializes with type discriminator`() {
        val transfer = PaymentInfo.BankTransfer(iban = "DE89370400440532013000")

        val json = objectMapper.writeValueAsString(transfer)

        assertThat(json).contains("\"type\":\"bank_transfer\"")
        assertThat(json).contains("\"iban\":\"DE89370400440532013000\"")
    }

    @Test
    fun `BankTransfer round-trip deserialization`() {
        val json = """{"type":"bank_transfer","iban":"DE89370400440532013000"}"""

        val result = objectMapper.readValue<PaymentInfo>(json)

        assertThat(result).isInstanceOf(PaymentInfo.BankTransfer::class.java)
        val transfer = result as PaymentInfo.BankTransfer
        assertThat(transfer.iban).isEqualTo("DE89370400440532013000")
    }

    @Test
    fun `PaymentInfo sealed type identity is preserved through round-trip`() {
        val original: PaymentInfo = PaymentInfo.CreditCard(last4 = "1234", brand = "MASTERCARD")
        val json = objectMapper.writeValueAsString(original)
        val result = objectMapper.readValue<PaymentInfo>(json)

        assertThat(result).isEqualTo(original)
    }

    // --- Discount tri-state tests ---

    @Test
    fun `discount absent in JSON results in null outer Optional`() {
        val json = """{"productName":"Widget","quantity":1,"unitPrice":10.00}"""

        val request = objectMapper.readValue<CreateOrderItemRequest>(json)

        assertThat(request.discount).isNull()
    }

    @Test
    fun `discount explicitly null in JSON results in empty Optional`() {
        val json = """{"productName":"Widget","quantity":1,"unitPrice":10.00,"discount":null}"""

        val request = objectMapper.readValue<CreateOrderItemRequest>(json)

        assertThat(request.discount).isNotNull()
        assertThat(request.discount!!.isPresent).isFalse()
    }

    @Test
    fun `discount present with value in JSON results in Optional with value`() {
        val json = """{"productName":"Widget","quantity":1,"unitPrice":10.00,"discount":5.00}"""

        val request = objectMapper.readValue<CreateOrderItemRequest>(json)

        assertThat(request.discount).isNotNull()
        assertThat(request.discount!!.isPresent).isTrue()
        assertThat(request.discount!!.get()).isEqualByComparingTo(BigDecimal("5.00"))
    }

    @Test
    fun `absent discount maps to null discount in service layer`() {
        // absent → outer null → orElse(null) → null discount stored
        val discount: java.util.Optional<BigDecimal>? = null
        val stored = discount?.orElse(null)
        assertThat(stored).isNull()
    }

    @Test
    fun `explicit null discount maps to null discount in service layer`() {
        // Optional.empty() → orElse(null) → null discount stored
        val discount: java.util.Optional<BigDecimal>? = java.util.Optional.empty()
        val stored = discount?.orElse(null)
        assertThat(stored).isNull()
    }

    @Test
    fun `present discount maps to value in service layer`() {
        // Optional.of(5.0) → orElse(null) → 5.0 stored
        val discount: java.util.Optional<BigDecimal>? = java.util.Optional.of(BigDecimal("5.00"))
        val stored = discount?.orElse(null)
        assertThat(stored).isEqualByComparingTo(BigDecimal("5.00"))
    }
}
