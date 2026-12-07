package com.example.ternak.repository

import com.example.ternak.datastore.TokenDataStore
import com.example.ternak.model.LoginRequest
import com.example.ternak.model.RegisterRequest
import com.example.ternak.network.RetrofitClient

class AuthRepository(
    private val tokenDataStore: TokenDataStore
) {

    private val api = RetrofitClient.apiService

    suspend fun login(
        email: String,
        password: String
    ) {
        val response = api.login(
            LoginRequest(email, password)
        )

        require(response.token.isNotBlank()) {
            "Token tidak tersedia"
        }

        tokenDataStore.saveToken(response.token)
    }

    suspend fun register(
        username: String,
        email: String,
        password: String
    ) {
        api.register(
            RegisterRequest(
                username,
                email,
                password
            )
        )
    }

    suspend fun isLoggedIn(): Boolean {
        return !tokenDataStore.getToken().isNullOrBlank()
    }

    suspend fun logout() {
        tokenDataStore.clearToken()
    }
}