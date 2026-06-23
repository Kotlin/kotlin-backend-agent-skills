package com.example.orders

import com.example.orders.domain.PaymentInfo
import com.example.orders.dto.CreateOrderItemRequest
import com.fasterxml.jackson.databind.ObjectMapper
import com.fasterxml.jackson.module.kotlin.readValue
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.autoconfigure.json.JsonTest
import java.math.BigDecimal
import java.time.Instant

@JsonTest
class PaymentInfoSerializationTest {

    @Autowired
    private lateinit var objectMapper: ObjectMapper

    // --- PaymentInfo round-trip tests ---

    @Test
    fun `CreditCard serializes with type discriminator`() {
        val paymentInfo: PaymentInfo = PaymentInfo.CreditCard(last4 = "4242", brand = "VISA")
        val json = objectMapper.writeValueAsString(paymentInfo)
        val node = objectMapper.readTree(json)

        assertThat(node.get("type").asText()).isEqualTo("credit_card")
        assertThat(node.get("last4").asText()).isEqualTo("4242")
        assertThat(node.get("brand").asText()).isEqualTo("VISA")
    }

    @Test
    fun `CreditCard deserializes round-trip`() {
        val json = """{"type":"credit_card","last4":"4242","brand":"VISA"}"""
        val result = objectMapper.readValue<PaymentInfo>(json)
        assertThat(result).isEqualTo(PaymentInfo.CreditCard("4242", "VISA"))
    }

    @Test
    fun `BankTransfer serializes with type discriminator`() {
        val paymentInfo: PaymentInfo = PaymentInfo.BankTransfer(iban = "DE89370400440532013000")
        val json = objectMapper.writeValueAsString(paymentInfo)
        val node = objectMapper.readTree(json)

        assertThat(node.get("type").asText()).isEqualTo("bank_transfer")
        assertThat(node.get("iban").asText()).isEqualTo("DE89370400440532013000")
    }

    @Test
    fun `BankTransfer deserializes round-trip`() {
        val json = """{"type":"bank_transfer","iban":"DE89370400440532013000"}"""
        val result = objectMapper.readValue<PaymentInfo>(json)
        assertThat(result).isEqualTo(PaymentInfo.BankTransfer("DE89370400440532013000"))
    }

    // --- Discount tri-state tests ---

    @Test
    fun `absent discount field results in null outer Optional`() {
        val json = """{"productName":"Widget","quantity":1,"unitPrice":"10.00"}"""
        val request = objectMapper.readValue<CreateOrderItemRequest>(json)
        assertThat(request.discount).isNull()
    }

    @Test
    fun `explicit null discount results in empty Optional`() {
        val json = """{"productName":"Widget","quantity":1,"unitPrice":"10.00","discount":null}"""
        val request = objectMapper.readValue<CreateOrderItemRequest>(json)
        assertThat(request.discount).isNotNull()
        assertThat(request.discount!!.isPresent).isFalse()
    }

    @Test
    fun `present discount value results in Optional with value`() {
        val json = """{"productName":"Widget","quantity":1,"unitPrice":"10.00","discount":5.00}"""
        val request = objectMapper.readValue<CreateOrderItemRequest>(json)
        assertThat(request.discount).isNotNull()
        assertThat(request.discount!!.isPresent).isTrue()
        assertThat(request.discount!!.get()).isEqualByComparingTo(BigDecimal("5.00"))
    }

    // --- Date/time format test ---

    @Test
    fun `Instant serializes as ISO 8601 UTC string`() {
        val instant = Instant.parse("2024-01-15T10:30:00Z")
        val json = objectMapper.writeValueAsString(instant)
        assertThat(json).isEqualTo("\"2024-01-15T10:30:00Z\"")
    }
}
