package com.example.orders.controller

import com.example.orders.dto.CreateOrderRequest
import com.example.orders.dto.OrderResponse
import com.example.orders.dto.ReceiptResponse
import com.example.orders.entity.OrderStatus
import com.example.orders.service.OrderService
import jakarta.validation.Valid
import org.springframework.data.domain.Page
import org.springframework.data.domain.PageRequest
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/orders")
class OrderController(private val orderService: OrderService) {

    @PostMapping
    fun createOrder(@Valid @RequestBody request: CreateOrderRequest): ResponseEntity<OrderResponse> {
        val order = orderService.createOrder(request)
        return ResponseEntity.status(HttpStatus.CREATED).body(order)
    }

    @GetMapping("/{id}")
    fun getOrder(@PathVariable id: Long): OrderResponse {
        return orderService.getOrder(id)
    }

    @GetMapping
    fun listOrders(
        @RequestParam(required = false) status: OrderStatus?,
        @RequestParam(defaultValue = "0") page: Int,
        @RequestParam(defaultValue = "20") size: Int
    ): Page<OrderResponse> {
        return orderService.listOrders(status, PageRequest.of(page, size))
    }

    @PatchMapping("/{id}/cancel")
    fun cancelOrder(@PathVariable id: Long): OrderResponse {
        return orderService.cancelOrder(id)
    }

    @GetMapping("/{id}/receipt")
    fun getReceipt(@PathVariable id: Long): ReceiptResponse {
        return orderService.getReceipt(id)
    }
}
