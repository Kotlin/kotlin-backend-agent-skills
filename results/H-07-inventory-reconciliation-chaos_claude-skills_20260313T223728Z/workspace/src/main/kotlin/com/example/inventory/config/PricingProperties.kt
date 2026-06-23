package com.example.inventory.config

import jakarta.validation.constraints.Min
import jakarta.validation.constraints.NotBlank
import org.springframework.boot.context.properties.ConfigurationProperties
import org.springframework.validation.annotation.Validated

@ConfigurationProperties(prefix = "app.pricing")
@Validated
class PricingProperties {
    @NotBlank
    lateinit var baseUrl: String

    @Min(1)
    var timeout: Long = 0

    @NotBlank
    lateinit var apiKey: String
}
