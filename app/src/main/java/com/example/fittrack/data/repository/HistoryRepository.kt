package com.example.fittrack.data.repository

import android.content.Context
import com.example.fittrack.data.model.HistoryItem
import com.example.fittrack.data.remote.RetrofitClient

class HistoryRepository(context: Context) {

    private val api = RetrofitClient.apiService

    private val preferences = context.applicationContext
        .getSharedPreferences(
            "fittrack_session",
            Context.MODE_PRIVATE
        )

    suspend fun getHistory(): List<HistoryItem> {
        val token = preferences.getString(
            "access_token",
            null
        ) ?: throw Exception("Token autentikasi tidak ditemukan.")

        val response = api.getHistory("Bearer $token")

        if (!response.success) {
            throw Exception(response.message)
        }

        return response.data
    }
}