package com.example.payment.config

import jakarta.validation.constraints.NotBlank
import org.springframework.boot.context.properties.ConfigurationProperties
import org.springframework.validation.annotation.Validated

@ConfigurationProperties(prefix = "app.gateway")
@Validated
class GatewayProperties {
    @field:NotBlank
    var baseUrl: String = ""
    var timeout: Long = 5000
    var apiKey: String? = null
}
