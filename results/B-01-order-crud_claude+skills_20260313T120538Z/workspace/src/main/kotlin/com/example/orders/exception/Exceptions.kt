package com.example.orders.exception

import com.example.orders.domain.OrderStatus

class OrderNotFoundException(id: Long) : RuntimeException("Order not found with id: $id")

class OrderCancellationException(id: Long, status: OrderStatus) :
    RuntimeException("Cannot cancel order $id with status $status. Only CREATED or CONFIRMED orders can be cancelled.")
