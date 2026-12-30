package com.example.fittrack.data.repository

import android.content.Context
import com.example.fittrack.data.model.UpdateProfileRequest
import com.example.fittrack.data.model.User
import com.example.fittrack.data.remote.RetrofitClient

class ProfileRepository(context: Context) {

    private val api = RetrofitClient.apiService

    private val preferences = context.applicationContext
        .getSharedPreferences("fittrack_session", Context.MODE_PRIVATE)

    private fun getAuthorization(): String {
        val token = preferences.getString("access_token", null)
            ?: throw Exception("Token autentikasi tidak ditemukan.")

        return "Bearer $token"
    }

    suspend fun getProfile(): User {
        val response = api.getProfile(getAuthorization())

        if (!response.success) {
            throw Exception(response.message)
        }

        return response.data
    }

    suspend fun updateProfile(
        nama: String,
        email: String
    ): User {
        val response = api.updateProfile(
            getAuthorization(),
            UpdateProfileRequest(nama, email)
        )

        if (!response.success) {
            throw Exception(response.message)
        }

        return response.data
    }

    suspend fun getUsers(): List<User> {
        val response = api.getUsers(getAuthorization())

        if (!response.success) {
            throw Exception(response.message)
        }

        return response.data
    }
}
