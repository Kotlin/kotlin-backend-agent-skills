package com.example.jackson

import com.fasterxml.jackson.annotation.JsonSubTypes
import com.fasterxml.jackson.annotation.JsonTypeInfo
import java.time.Instant

@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, property = "type")
@JsonSubTypes(
    JsonSubTypes.Type(value = UserCreatedEvent::class, name = "UserCreated"),
    JsonSubTypes.Type(value = OrderPlacedEvent::class, name = "OrderPlaced"),
    JsonSubTypes.Type(value = SystemAlertEvent::class, name = "SystemAlert")
)
sealed class Event {
    abstract val id: String
    abstract val timestamp: Instant
}

data class UserCreatedEvent(
    override val id: String,
    override val timestamp: Instant,
    val username: String,
    val email: String
) : Event()

data class OrderPlacedEvent(
    override val id: String,
    override val timestamp: Instant,
    val orderId: String,
    val amount: Double
) : Event()

data class SystemAlertEvent(
    override val id: String,
    override val timestamp: Instant,
    val severity: Severity,
    val message: String
) : Event()
