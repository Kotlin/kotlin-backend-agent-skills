package com.example.orders

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class OrderManagementApplication

fun main(args: Array<String>) {
    runApplication<OrderManagementApplication>(*args)
}
