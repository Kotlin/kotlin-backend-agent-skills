package com.example.userprofile.service

import com.example.userprofile.dto.CreateProfileRequest
import com.example.userprofile.dto.UpdateProfileRequest
import com.example.userprofile.dto.UserProfileResponse
import com.example.userprofile.entity.UserProfile
import com.example.userprofile.exception.DuplicateUserNameException
import com.example.userprofile.exception.UserProfileNotFoundException
import com.example.userprofile.exception.UserProfileNotFoundByNameException
import com.example.userprofile.repository.UserProfileRepository
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
class UserProfileService(private val repository: UserProfileRepository) {

    @Transactional
    fun createProfile(request: CreateProfileRequest): UserProfileResponse {
        if (repository.existsByUserName(request.userName)) {
            throw DuplicateUserNameException(request.userName)
        }
        val profile = UserProfile(
            userName = request.userName,
            email = request.emailAddress,
            bio = request.bio
        )
        return UserProfileResponse.from(repository.save(profile))
    }

    @Transactional(readOnly = true)
    fun getProfileById(id: Long): UserProfileResponse {
        val profile = repository.findById(id).orElseThrow { UserProfileNotFoundException(id) }
        return UserProfileResponse.from(profile)
    }

    @Transactional(readOnly = true)
    fun getProfileByUserName(userName: String): UserProfileResponse {
        val profile = repository.findByUserName(userName)
            ?: throw UserProfileNotFoundByNameException(userName)
        return UserProfileResponse.from(profile)
    }

    @Transactional
    fun updateProfile(id: Long, request: UpdateProfileRequest): UserProfileResponse {
        val profile = repository.findById(id).orElseThrow { UserProfileNotFoundException(id) }
        profile.email = request.emailAddress
        profile.bio = request.bio
        return UserProfileResponse.from(repository.save(profile))
    }
}
