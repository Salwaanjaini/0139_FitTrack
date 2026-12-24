package com.example.fittrack.data.repository

import android.content.Context
import com.example.fittrack.data.model.ActivityItem
import com.example.fittrack.data.model.SportItem
import com.example.fittrack.data.remote.RetrofitClient

class StatisticsRepository(context: Context) {

    private val api = RetrofitClient.apiService

    private val preferences = context.applicationContext
        .getSharedPreferences("fittrack_session", Context.MODE_PRIVATE)

    private fun getAuthorization(): String {
        val token = preferences.getString("access_token", null)
            ?: throw Exception("Token autentikasi tidak ditemukan.")

        return "Bearer $token"
    }

    suspend fun getActivities(): List<ActivityItem> {
        val response = api.getActivities(getAuthorization())

        if (!response.success) {
            throw Exception(response.message)
        }

        return response.data
    }

    suspend fun getSports(): List<SportItem> {
        val response = api.getSports(getAuthorization())

        if (!response.success) {
            throw Exception(response.message)
        }

        return response.data
    }
}