package com.example.orders.converter

import com.example.orders.dto.PaymentInfo
import com.fasterxml.jackson.databind.ObjectMapper
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule
import com.fasterxml.jackson.module.kotlin.KotlinModule
import com.fasterxml.jackson.module.kotlin.readValue
import jakarta.persistence.AttributeConverter
import jakarta.persistence.Converter

@Converter
class PaymentInfoConverter : AttributeConverter<PaymentInfo?, String?> {

    private val objectMapper = ObjectMapper().apply {
        registerModule(KotlinModule.Builder().build())
        registerModule(JavaTimeModule())
    }

    override fun convertToDatabaseColumn(attribute: PaymentInfo?): String? =
        attribute?.let { objectMapper.writeValueAsString(it) }

    override fun convertToEntityAttribute(dbData: String?): PaymentInfo? =
        dbData?.let { objectMapper.readValue<PaymentInfo>(it) }
}
