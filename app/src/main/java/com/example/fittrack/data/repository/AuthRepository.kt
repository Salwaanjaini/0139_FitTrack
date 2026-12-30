package com.example.fittrack.data.repository

import android.content.Context
import com.example.fittrack.data.model.AuthData
import com.example.fittrack.data.model.LoginRequest
import com.example.fittrack.data.model.RegisterRequest
import com.example.fittrack.data.model.User
import com.example.fittrack.data.remote.RetrofitClient

class AuthRepository(context: Context) {

    private val api = RetrofitClient.apiService

    private val preferences = context.applicationContext
        .getSharedPreferences(
            "fittrack_session",
            Context.MODE_PRIVATE
        )

    // =========================
    // REGISTER
    // =========================

    suspend fun register(
        nama: String,
        email: String,
        password: String
    ): AuthData {

        val response = api.register(
            RegisterRequest(
                nama = nama.trim(),
                email = email.trim().lowercase(),
                password = password
            )
        )

        if (!response.success) {
            throw Exception(response.message)
        }

        val result = response.data

        saveToken(result.token)

        return result
    }

    // =========================
    // LOGIN
    // =========================

    suspend fun login(
        email: String,
        password: String
    ): AuthData {

        val response = api.login(
            LoginRequest(
                email = email.trim().lowercase(),
                password = password
            )
        )

        if (!response.success) {
            throw Exception(response.message)
        }

        val result = response.data

        saveToken(result.token)

        return result
    }

    // =========================
    // GET PROFILE
    // =========================

    suspend fun getProfile(): User {

        val token = getToken()
            ?: throw Exception(
                "Token autentikasi tidak ditemukan."
            )

        val response = api.getProfile(
            "Bearer $token"
        )

        if (!response.success) {
            throw Exception(response.message)
        }

        return response.data
    }

    // =========================
    // TOKEN MANAGEMENT
    // =========================

    fun saveToken(token: String) {
        preferences.edit()
            .putString("access_token", token)
            .apply()
    }

    fun getToken(): String? {
        return preferences.getString(
            "access_token",
            null
        )
    }

    fun isLoggedIn(): Boolean {
        return !getToken().isNullOrBlank()
    }

    // =========================
    // LOGOUT
    // =========================

    fun clearSession() {

        // Hapus token autentikasi.
        preferences.edit()
            .clear()
            .apply()

        // Hapus cache daftar akun lama dari versi sebelumnya.
        // Daftar akun selanjutnya harus diambil dari API.
        preferences.edit()
            .clear()
            .apply()
    }
}