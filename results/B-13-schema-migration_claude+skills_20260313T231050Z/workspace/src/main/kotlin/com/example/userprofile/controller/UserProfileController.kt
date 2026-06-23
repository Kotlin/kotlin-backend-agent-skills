package com.example.userprofile.controller

import com.example.userprofile.dto.CreateProfileRequest
import com.example.userprofile.dto.ErrorResponse
import com.example.userprofile.dto.UpdateProfileRequest
import com.example.userprofile.dto.UserProfileResponse
import com.example.userprofile.exception.DuplicateUserNameException
import com.example.userprofile.exception.UserProfileNotFoundException
import com.example.userprofile.exception.UserProfileNotFoundByNameException
import com.example.userprofile.service.UserProfileService
import jakarta.validation.Valid
import org.springframework.dao.DataIntegrityViolationException
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.MethodArgumentNotValidException
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/profiles")
class UserProfileController(private val service: UserProfileService) {

    @PostMapping
    fun createProfile(@Valid @RequestBody request: CreateProfileRequest): ResponseEntity<UserProfileResponse> {
        val response = service.createProfile(request)
        return ResponseEntity.status(HttpStatus.CREATED).body(response)
    }

    @GetMapping("/{id}")
    fun getProfileById(@PathVariable id: Long): UserProfileResponse {
        return service.getProfileById(id)
    }

    @GetMapping
    fun getProfileByUserName(@RequestParam username: String): UserProfileResponse {
        return service.getProfileByUserName(username)
    }

    @PutMapping("/{id}")
    fun updateProfile(
        @PathVariable id: Long,
        @Valid @RequestBody request: UpdateProfileRequest
    ): UserProfileResponse {
        return service.updateProfile(id, request)
    }
}

@RestControllerAdvice
class GlobalExceptionHandler {

    @ExceptionHandler(DuplicateUserNameException::class)
    fun handleDuplicate(ex: DuplicateUserNameException): ResponseEntity<ErrorResponse> =
        ResponseEntity.status(409).body(
            ErrorResponse(409, "Conflict", ex.message ?: "Duplicate userName")
        )

    @ExceptionHandler(DataIntegrityViolationException::class)
    fun handleConstraintViolation(ex: DataIntegrityViolationException): ResponseEntity<ErrorResponse> =
        ResponseEntity.status(409).body(
            ErrorResponse(409, "Conflict", "Resource conflict — duplicate or constraint violation")
        )

    @ExceptionHandler(UserProfileNotFoundException::class)
    fun handleNotFound(ex: UserProfileNotFoundException): ResponseEntity<ErrorResponse> =
        ResponseEntity.status(404).body(
            ErrorResponse(404, "Not Found", ex.message ?: "UserProfile not found")
        )

    @ExceptionHandler(UserProfileNotFoundByNameException::class)
    fun handleNotFoundByName(ex: UserProfileNotFoundByNameException): ResponseEntity<ErrorResponse> =
        ResponseEntity.status(404).body(
            ErrorResponse(404, "Not Found", ex.message ?: "UserProfile not found")
        )

    @ExceptionHandler(MethodArgumentNotValidException::class)
    fun handleValidation(ex: MethodArgumentNotValidException): ResponseEntity<ErrorResponse> {
        val details = ex.bindingResult.fieldErrors.map { "${it.field}: ${it.defaultMessage}" }
        return ResponseEntity.badRequest().body(
            ErrorResponse(400, "Validation Failed", "Invalid request", details)
        )
    }
}
