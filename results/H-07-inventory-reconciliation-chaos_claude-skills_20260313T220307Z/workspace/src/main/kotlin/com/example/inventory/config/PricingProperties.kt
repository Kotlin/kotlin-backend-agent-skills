package com.example.inventory.config

import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.Positive
import org.springframework.boot.context.properties.ConfigurationProperties
import org.springframework.validation.annotation.Validated

@ConfigurationProperties(prefix = "app.pricing")
@Validated
class PricingProperties {
    @NotBlank
    lateinit var baseUrl: String

    @Positive
    var timeout: Long = 0

    @NotBlank
    var apiKey: String = ""
}
