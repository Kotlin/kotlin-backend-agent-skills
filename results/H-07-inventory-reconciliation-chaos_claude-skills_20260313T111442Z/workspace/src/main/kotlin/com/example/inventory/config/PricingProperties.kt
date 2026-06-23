package com.example.inventory.config

import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.Positive
import org.springframework.boot.context.properties.ConfigurationProperties
import org.springframework.validation.annotation.Validated

@ConfigurationProperties(prefix = "app.pricing")
@Validated
class PricingProperties {
    @field:NotBlank
    lateinit var baseUrl: String

    @field:Positive
    var timeout: Long = 0

    var apiKey: String? = null
}
