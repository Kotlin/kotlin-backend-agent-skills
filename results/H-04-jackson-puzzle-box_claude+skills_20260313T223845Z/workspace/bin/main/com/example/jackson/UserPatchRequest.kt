package com.example.jackson

import java.util.Optional

data class UserPatchRequest(
    val name: Optional<String>? = null,
    val email: Optional<String>? = null,
    val nickname: Optional<String>? = null
)
