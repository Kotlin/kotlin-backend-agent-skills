package com.example.payment.config

import org.springframework.boot.context.properties.ConfigurationProperties
import java.time.Duration

@ConfigurationProperties(prefix = "app.gateway")
data class GatewayProperties(
    val baseUrl: String,
    val timeout: Duration = Duration.ofMillis(5000),
    val apiKey: String? = null
)
