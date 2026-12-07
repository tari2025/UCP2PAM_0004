package com.example.ternak.model



import kotlinx.serialization.Serializable

@Serializable
data class LoginResponse(
    val message: String? = null,
    val token: String,
    val user: Account? = null
)

@Serializable
data class RegisterResponse(
    val message: String? = null,
    val data: Account? = null
)