package com.example.payment.controller

import com.example.payment.exception.DuplicatePaymentException
import com.example.payment.exception.GatewayException
import com.example.payment.exception.GatewayTimeoutException
import com.example.payment.exception.PaymentNotFoundException
import org.springframework.dao.DataIntegrityViolationException
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.MethodArgumentNotValidException
import org.springframework.web.bind.annotation.ExceptionHandler
import org.springframework.web.bind.annotation.RestControllerAdvice

data class ErrorResponse(val status: Int, val error: String, val message: String, val details: List<String> = emptyList())

@RestControllerAdvice
class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException::class)
    fun handleValidation(ex: MethodArgumentNotValidException): ResponseEntity<ErrorResponse> {
        val details = ex.bindingResult.fieldErrors.map { "${it.field}: ${it.defaultMessage}" }
        return ResponseEntity.badRequest().body(
            ErrorResponse(400, "Validation Failed", "Invalid request parameters", details)
        )
    }

    @ExceptionHandler(PaymentNotFoundException::class)
    fun handleNotFound(ex: PaymentNotFoundException): ResponseEntity<ErrorResponse> =
        ResponseEntity.status(404).body(ErrorResponse(404, "Not Found", ex.message ?: "Payment not found"))

    @ExceptionHandler(DuplicatePaymentException::class)
    fun handleDuplicate(ex: DuplicatePaymentException): ResponseEntity<ErrorResponse> =
        ResponseEntity.status(409).body(ErrorResponse(409, "Conflict", ex.message ?: "Duplicate payment"))

    @ExceptionHandler(DataIntegrityViolationException::class)
    fun handleConstraintViolation(ex: DataIntegrityViolationException): ResponseEntity<ErrorResponse> =
        ResponseEntity.status(409).body(ErrorResponse(409, "Conflict", "Payment already exists — duplicate idempotency key"))

    @ExceptionHandler(GatewayTimeoutException::class)
    fun handleGatewayTimeout(ex: GatewayTimeoutException): ResponseEntity<ErrorResponse> =
        ResponseEntity.status(504).body(ErrorResponse(504, "Gateway Timeout", ex.message ?: "Payment gateway timed out"))

    @ExceptionHandler(GatewayException::class)
    fun handleGatewayError(ex: GatewayException): ResponseEntity<ErrorResponse> =
        ResponseEntity.status(502).body(ErrorResponse(502, "Bad Gateway", "Payment gateway error"))

    @ExceptionHandler(Exception::class)
    fun handleUnexpected(ex: Exception): ResponseEntity<ErrorResponse> =
        ResponseEntity.status(500).body(ErrorResponse(500, "Internal Server Error", "An unexpected error occurred"))
}
