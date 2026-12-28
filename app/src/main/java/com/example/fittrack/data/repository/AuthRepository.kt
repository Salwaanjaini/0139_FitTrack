package com.example.fittrack.data.repository

import android.content.Context
import com.example.fittrack.data.model.AuthData
import com.example.fittrack.data.model.LoginRequest
import com.example.fittrack.data.model.RegisterRequest
import com.example.fittrack.data.model.User
import com.example.fittrack.data.remote.RetrofitClient
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

class AuthRepository(private val context: Context) {

    private val api = RetrofitClient.apiService

    private val preferences = context.applicationContext
        .getSharedPreferences("fittrack_session", Context.MODE_PRIVATE)

    private val userPrefs = context.applicationContext
        .getSharedPreferences("fittrack_registered_users", Context.MODE_PRIVATE)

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
        saveUserToRegisteredList(result.user)

        return result
    }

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
        saveUserToRegisteredList(result.user)

        return result
    }

    suspend fun getProfile(): User {
        val token = getToken()
            ?: throw Exception("Token autentikasi tidak ditemukan.")

        val response = api.getProfile("Bearer $token")

        if (!response.success) {
            throw Exception(response.message)
        }

        val user = response.data
        saveUserToRegisteredList(user)

        return user
    }

    fun saveUserToRegisteredList(user: User) {
        val gson = Gson()
        val existingJson = userPrefs.getString("users_json", null)
        val listType = object : TypeToken<MutableList<User>>() {}.type
        val list: MutableList<User> = if (!existingJson.isNullOrBlank()) {
            try {
                gson.fromJson(existingJson, listType) ?: mutableListOf()
            } catch (_: Exception) {
                mutableListOf()
            }
        } else {
            mutableListOf()
        }

        if (list.none { it.email.equals(user.email, ignoreCase = true) }) {
            list.add(user)
            userPrefs.edit().putString("users_json", gson.toJson(list)).apply()
        }
    }

    fun saveToken(token: String) {
        preferences.edit()
            .putString("access_token", token)
            .apply()
    }

    fun getToken(): String? {
        return preferences.getString("access_token", null)
    }

    fun clearSession() {
        preferences.edit()
            .remove("access_token")
            .apply()
    }

    fun isLoggedIn(): Boolean {
        return !getToken().isNullOrBlank()
    }
}
