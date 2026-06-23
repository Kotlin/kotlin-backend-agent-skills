package com.example.transfer

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication
import org.springframework.retry.annotation.EnableRetry

@SpringBootApplication
@EnableRetry
class TransferApplication

fun main(args: Array<String>) {
    runApplication<TransferApplication>(*args)
}
