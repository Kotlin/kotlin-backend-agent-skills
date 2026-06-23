package com.example.orders.exception

class OrderNotFoundException(id: Long) : RuntimeException("Order not found with id: $id")

class OrderCancellationException(message: String) : RuntimeException(message)
