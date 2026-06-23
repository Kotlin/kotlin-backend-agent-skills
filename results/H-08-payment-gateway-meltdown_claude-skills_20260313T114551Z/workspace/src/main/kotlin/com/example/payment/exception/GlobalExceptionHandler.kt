package com.example.payment.exception

import org.springframework.http.HttpStatus
import org.springframework.web.bind.MethodArgumentNotValidException
import org.springframework.web.bind.annotation.ExceptionHandler
import org.springframework.web.bind.annotation.ResponseStatus
import org.springframework.web.bind.annotation.RestControllerAdvice
import java.time.Instant

data class ErrorResponse(
    val error: String,
    val message: String,
    val timestamp: String = Instant.now().toString()
)

@RestControllerAdvice
class GlobalExceptionHandler {

    @ExceptionHandler(DuplicatePaymentException::class)
    @ResponseStatus(HttpStatus.CONFLICT)
    fun handleDuplicate(ex: DuplicatePaymentException): ErrorResponse =
        ErrorResponse("DUPLICATE_PAYMENT", ex.message ?: "Duplicate payment")

    @ExceptionHandler(PaymentNotFoundException::class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    fun handleNotFound(ex: PaymentNotFoundException): ErrorResponse =
        ErrorResponse("PAYMENT_NOT_FOUND", ex.message ?: "Payment not found")

    @ExceptionHandler(GatewayTimeoutException::class)
    @ResponseStatus(HttpStatus.GATEWAY_TIMEOUT)
    fun handleGatewayTimeout(ex: GatewayTimeoutException): ErrorResponse =
        ErrorResponse("GATEWAY_TIMEOUT", "Payment gateway timed out")

    @ExceptionHandler(GatewayException::class)
    @ResponseStatus(HttpStatus.BAD_GATEWAY)
    fun handleGatewayError(ex: GatewayException): ErrorResponse =
        ErrorResponse("GATEWAY_ERROR", "Payment gateway error")

    @ExceptionHandler(MethodArgumentNotValidException::class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    fun handleValidation(ex: MethodArgumentNotValidException): ErrorResponse {
        val errors = ex.bindingResult.fieldErrors.map { "${it.field}: ${it.defaultMessage}" }
        return ErrorResponse("VALIDATION_ERROR", errors.joinToString(", "))
    }

    @ExceptionHandler(Exception::class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    fun handleGeneral(ex: Exception): ErrorResponse =
        ErrorResponse("INTERNAL_ERROR", "An unexpected error occurred")
}
