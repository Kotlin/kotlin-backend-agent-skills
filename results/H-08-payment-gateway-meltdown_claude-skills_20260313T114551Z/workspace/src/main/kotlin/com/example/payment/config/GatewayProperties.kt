package com.example.payment.config

import jakarta.validation.constraints.NotBlank
import org.springframework.boot.context.properties.ConfigurationProperties
import org.springframework.validation.annotation.Validated

@ConfigurationProperties(prefix = "app.gateway")
@Validated
data class GatewayProperties(
    @field:NotBlank(message = "app.gateway.base-url must be configured")
    val baseUrl: String,
    val timeout: Long = 5000,
    val apiKey: String? = null
)
