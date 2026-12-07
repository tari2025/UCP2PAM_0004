package com.example.ternak.viewmodel

import android.app.Application
import androidx.compose.runtime.*
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.ternak.datastore.TokenDataStore
import com.example.ternak.repository.AuthRepository
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.launch

class AuthViewModel(
    application: Application
) : AndroidViewModel(application) {

    private val repository = AuthRepository(
        TokenDataStore(application)
    )

    var loading by mutableStateOf(false)
        private set

    var error by mutableStateOf("")
        private set

    var loggedIn by mutableStateOf<Boolean?>(null)
        private set

    init {
        viewModelScope.launch {
            try {
                loggedIn = repository.isLoggedIn()
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                loggedIn = false
            }
        }
    }

    fun clearError() {
        error = ""
    }

    private fun execute(
        action: suspend () -> Unit
    ) {
        if (loading) return

        viewModelScope.launch {

            loading = true
            error = ""

            try {
                action()

            } catch (e: CancellationException) {
                throw e

            } catch (e: Exception) {
                error = e.message
                    ?: "Terjadi kesalahan"

            } finally {
                loading = false
            }
        }
    }

    fun login(
        email: String,
        password: String,
        onSuccess: () -> Unit
    ) {
        execute {

            require(
                email.isNotBlank() &&
                        password.isNotBlank()
            ) {
                "Email dan password wajib diisi"
            }

            repository.login(
                email.trim(),
                password
            )

            loggedIn = true

            onSuccess()
        }
    }

    fun register(
        username: String,
        email: String,
        password: String,
        onSuccess: () -> Unit
    ) {
        execute {

            require(
                username.isNotBlank() &&
                        email.isNotBlank() &&
                        password.isNotBlank()
            ) {
                "Semua kolom wajib diisi"
            }

            repository.register(
                username.trim(),
                email.trim(),
                password
            )

            onSuccess()
        }
    }

    fun logout(
        onSuccess: () -> Unit
    ) {
        execute {

            repository.logout()

            loggedIn = false

            onSuccess()
        }
    }
}