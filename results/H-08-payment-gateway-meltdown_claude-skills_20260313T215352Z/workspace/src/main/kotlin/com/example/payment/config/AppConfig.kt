package com.example.payment.config

import org.springframework.boot.context.properties.EnableConfigurationProperties
import org.springframework.cache.CacheManager
import org.springframework.cache.concurrent.ConcurrentMapCacheManager
import org.springframework.cache.annotation.EnableCaching
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.retry.annotation.EnableRetry

@Configuration
@EnableConfigurationProperties(GatewayProperties::class)
@EnableCaching
@EnableRetry
class AppConfig {

    @Bean
    fun cacheManager(): CacheManager {
        return ConcurrentMapCacheManager("payments")
    }
}
