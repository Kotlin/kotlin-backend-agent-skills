package com.example.userprofile.dto

import com.example.userprofile.entity.UserProfile
import jakarta.validation.constraints.Email
import jakarta.validation.constraints.NotBlank
import java.time.Instant

data class CreateProfileRequest(
    @field:NotBlank val userName: String,
    @field:NotBlank @field:Email val emailAddress: String,
    val bio: String? = null
)

data class UpdateProfileRequest(
    @field:NotBlank @field:Email val emailAddress: String,
    val bio: String? = null
)

data class UserProfileResponse(
    val id: Long,
    val userName: String,
    val emailAddress: String,
    val bio: String?,
    val createdAt: Instant
) {
    companion object {
        fun from(profile: UserProfile) = UserProfileResponse(
            id = profile.id,
            userName = profile.userName,
            emailAddress = profile.email,
            bio = profile.bio,
            createdAt = profile.createdAt
        )
    }
}

data class ErrorResponse(
    val status: Int,
    val error: String,
    val message: String,
    val details: List<String> = emptyList()
)
