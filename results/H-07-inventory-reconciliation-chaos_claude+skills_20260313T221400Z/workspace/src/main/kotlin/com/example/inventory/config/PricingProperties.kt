package com.example.inventory.config

import org.springframework.boot.context.properties.ConfigurationProperties
import java.time.Duration

@ConfigurationProperties(prefix = "app.pricing")
data class PricingProperties(
    val baseUrl: String,
    val timeout: Duration = Duration.ofSeconds(5),
    val apiKey: String? = null
)
