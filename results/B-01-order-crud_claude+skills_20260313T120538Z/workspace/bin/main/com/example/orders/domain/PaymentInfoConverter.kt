package com.example.orders.domain

import com.fasterxml.jackson.module.kotlin.jacksonObjectMapper
import com.fasterxml.jackson.module.kotlin.readValue
import jakarta.persistence.AttributeConverter
import jakarta.persistence.Converter

@Converter
class PaymentInfoConverter : AttributeConverter<PaymentInfo, String> {

    companion object {
        private val objectMapper = jacksonObjectMapper()
    }

    override fun convertToDatabaseColumn(attribute: PaymentInfo?): String? =
        attribute?.let { objectMapper.writeValueAsString(it) }

    override fun convertToEntityAttribute(dbData: String?): PaymentInfo? =
        dbData?.let { objectMapper.readValue<PaymentInfo>(it) }
}
