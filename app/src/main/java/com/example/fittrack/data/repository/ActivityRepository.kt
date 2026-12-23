package com.example.fittrack.data.repository

import android.content.Context
import com.example.fittrack.data.model.ActivityItem
import com.example.fittrack.data.model.ActivityRequest
import com.example.fittrack.data.model.SportItem
import com.example.fittrack.data.remote.RetrofitClient

class ActivityRepository(context: Context) {

    private val api = RetrofitClient.apiService

    private val preferences = context.applicationContext
        .getSharedPreferences(
            "fittrack_session",
            Context.MODE_PRIVATE
        )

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

    suspend fun getActivityDetail(id: Int): ActivityItem {
        val response = api.getActivityDetail(
            getAuthorization(),
            id
        )

        if (!response.success) {
            throw Exception(response.message)
        }

        return response.data
    }

    suspend fun createActivity(request: ActivityRequest) {
        val response = api.createActivity(
            getAuthorization(),
            request
        )

        if (!response.success) {
            throw Exception(response.message)
        }
    }

    suspend fun updateActivity(
        id: Int,
        request: ActivityRequest
    ) {
        val response = api.updateActivity(
            getAuthorization(),
            id,
            request
        )

        if (!response.success) {
            throw Exception(response.message)
        }
    }

    suspend fun deleteActivity(id: Int) {
        val response = api.deleteActivity(
            getAuthorization(),
            id
        )

        if (!response.success) {
            throw Exception(response.message)
        }
    }
}
