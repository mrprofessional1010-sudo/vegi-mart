package com.example.vegiemart.data.repository

import com.example.vegiemart.data.local.SharedPrefsManager
import kotlinx.coroutines.delay

class AuthRepository(private val prefsManager: SharedPrefsManager) {

    // Mock Login Logic
    suspend fun login(email: String, password: String): Result<Boolean> {
        delay(1500) // Simulate network delay

        // Simple validation logic for mock
        return if (email == "user@vegiemart.com" && password == "123456") {
            prefsManager.saveLoginSession(email, "Sunil")
            Result.success(true)
        } else {
            Result.failure(Exception("Invalid credentials"))
        }
    }

    fun isLoggedIn(): Boolean {
        return prefsManager.isLoggedIn()
    }

    fun logout() {
        prefsManager.logout()
    }
}
