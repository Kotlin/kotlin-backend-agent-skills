package com.example.payment.service

import com.example.payment.config.GatewayProperties
import com.example.payment.exception.GatewayException
import com.example.payment.exception.GatewayTimeoutException
import org.springframework.http.client.SimpleClientHttpRequestFactory
import org.springframework.stereotype.Service
import org.springframework.web.client.ResourceAccessException
import org.springframework.web.client.RestClient
import java.math.BigDecimal
import java.net.SocketTimeoutException
import java.time.Duration

data class GatewayChargeResponse(
    val transactionId: String,
    val status: String
)

@Service
class GatewayClient(private val gatewayProperties: GatewayProperties) {

    private val restClient: RestClient = run {
        val factory = SimpleClientHttpRequestFactory().apply {
            setConnectTimeout(Duration.ofMillis(gatewayProperties.timeout))
            setReadTimeout(Duration.ofMillis(gatewayProperties.timeout))
        }
        RestClient.builder()
            .baseUrl(gatewayProperties.baseUrl)
            .requestFactory(factory)
            .build()
    }

    fun charge(amount: BigDecimal, idempotencyKey: String): GatewayChargeResponse {
        try {
            val response = restClient.post()
                .uri("/api/charges")
                .header("X-Idempotency-Key", idempotencyKey)
                .header("X-Api-Key", gatewayProperties.apiKey ?: "")
                .body(mapOf("amount" to amount.toString()))
                .retrieve()
                .body(GatewayChargeResponse::class.java)
            return response ?: throw GatewayException("Empty response from gateway")
        } catch (e: Exception) {
            when {
                e is GatewayException -> throw e
                e is GatewayTimeoutException -> throw e
                e is SocketTimeoutException ||
                (e is ResourceAccessException && e.cause is SocketTimeoutException) ||
                e.message?.contains("timed out", ignoreCase = true) == true ||
                e.message?.contains("timeout", ignoreCase = true) == true ->
                    throw GatewayTimeoutException("Gateway timeout: ${e.message}")
                else -> throw GatewayException("Gateway error: ${e.message}", e)
            }
        }
    }
}
