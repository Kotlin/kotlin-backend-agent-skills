package com.example.payment.exception

import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.MethodArgumentNotValidException
import org.springframework.web.bind.annotation.ExceptionHandler
import org.springframework.web.bind.annotation.RestControllerAdvice

data class ErrorResponse(val status: Int, val error: String, val message: String)

@RestControllerAdvice
class GlobalExceptionHandler {

    @ExceptionHandler(PaymentNotFoundException::class)
    fun handleNotFound(e: PaymentNotFoundException): ResponseEntity<ErrorResponse> =
        ResponseEntity.status(HttpStatus.NOT_FOUND)
            .body(ErrorResponse(HttpStatus.NOT_FOUND.value(), "Not Found", e.message ?: "Payment not found"))

    @ExceptionHandler(DuplicatePaymentException::class)
    fun handleDuplicate(e: DuplicatePaymentException): ResponseEntity<ErrorResponse> =
        ResponseEntity.status(HttpStatus.CONFLICT)
            .body(ErrorResponse(HttpStatus.CONFLICT.value(), "Conflict", e.message ?: "Duplicate payment"))

    @ExceptionHandler(GatewayTimeoutException::class)
    fun handleGatewayTimeout(e: GatewayTimeoutException): ResponseEntity<ErrorResponse> =
        ResponseEntity.status(HttpStatus.GATEWAY_TIMEOUT)
            .body(ErrorResponse(HttpStatus.GATEWAY_TIMEOUT.value(), "Gateway Timeout", e.message ?: "Gateway timed out"))

    @ExceptionHandler(GatewayException::class)
    fun handleGatewayError(e: GatewayException): ResponseEntity<ErrorResponse> =
        ResponseEntity.status(HttpStatus.BAD_GATEWAY)
            .body(ErrorResponse(HttpStatus.BAD_GATEWAY.value(), "Bad Gateway", e.message ?: "Gateway error"))

    @ExceptionHandler(MethodArgumentNotValidException::class)
    fun handleValidation(e: MethodArgumentNotValidException): ResponseEntity<ErrorResponse> {
        val message = e.bindingResult.fieldErrors.joinToString(", ") { "${it.field}: ${it.defaultMessage}" }
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
            .body(ErrorResponse(HttpStatus.BAD_REQUEST.value(), "Bad Request", message))
    }
}
