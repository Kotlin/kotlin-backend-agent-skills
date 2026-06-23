package com.example.payment.exception

import com.example.payment.dto.ErrorResponse
import org.springframework.http.HttpStatus
import org.springframework.web.bind.MethodArgumentNotValidException
import org.springframework.web.bind.annotation.ExceptionHandler
import org.springframework.web.bind.annotation.ResponseStatus
import org.springframework.web.bind.annotation.RestControllerAdvice

@RestControllerAdvice
class GlobalExceptionHandler {

    @ExceptionHandler(PaymentNotFoundException::class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    fun handleNotFound(ex: PaymentNotFoundException): ErrorResponse {
        return ErrorResponse("NOT_FOUND", ex.message ?: "Payment not found")
    }

    @ExceptionHandler(DuplicatePaymentException::class)
    @ResponseStatus(HttpStatus.CONFLICT)
    fun handleDuplicate(ex: DuplicatePaymentException): ErrorResponse {
        return ErrorResponse("CONFLICT", ex.message ?: "Duplicate payment")
    }

    @ExceptionHandler(GatewayTimeoutException::class)
    @ResponseStatus(HttpStatus.GATEWAY_TIMEOUT)
    fun handleGatewayTimeout(ex: GatewayTimeoutException): ErrorResponse {
        return ErrorResponse("GATEWAY_TIMEOUT", "Payment gateway timed out")
    }

    @ExceptionHandler(GatewayException::class)
    @ResponseStatus(HttpStatus.BAD_GATEWAY)
    fun handleGatewayError(ex: GatewayException): ErrorResponse {
        return ErrorResponse("GATEWAY_ERROR", "Payment gateway error")
    }

    @ExceptionHandler(MethodArgumentNotValidException::class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    fun handleValidation(ex: MethodArgumentNotValidException): ErrorResponse {
        val errors = ex.bindingResult.fieldErrors.joinToString(", ") { "${it.field}: ${it.defaultMessage}" }
        return ErrorResponse("VALIDATION_ERROR", errors)
    }

    @ExceptionHandler(Exception::class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    fun handleGeneric(ex: Exception): ErrorResponse {
        return ErrorResponse("INTERNAL_ERROR", "An unexpected error occurred")
    }
}
