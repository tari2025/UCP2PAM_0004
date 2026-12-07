package com.example.ternak.datastore

import android.content.Context
import androidx.datastore.preferences.core.*
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.first

private val Context.dataStore by preferencesDataStore(
    name = "user_prefs"
)

class TokenDataStore(context: Context) {

    private val context = context.applicationContext

    companion object {
        private val TOKEN =
            stringPreferencesKey("ACCESS_TOKEN")
    }

    suspend fun saveToken(token: String) {
        context.dataStore.edit {
            it[TOKEN] = token
        }
    }

    suspend fun getToken(): String? {
        return context.dataStore.data.first()[TOKEN]
    }

    suspend fun clearToken() {
        context.dataStore.edit {
            it.remove(TOKEN)
        }
    }
}