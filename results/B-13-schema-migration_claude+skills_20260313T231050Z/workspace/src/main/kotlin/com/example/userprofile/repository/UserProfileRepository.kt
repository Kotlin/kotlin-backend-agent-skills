package com.example.userprofile.repository

import com.example.userprofile.entity.UserProfile
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface UserProfileRepository : JpaRepository<UserProfile, Long> {
    fun findByUserName(userName: String): UserProfile?
    fun existsByUserName(userName: String): Boolean
}
