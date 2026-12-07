package com.example.ternak.model



import kotlinx.serialization.Serializable

@Serializable
data class Account(
    val id: String,
    val username: String,
    val email: String? = null
)