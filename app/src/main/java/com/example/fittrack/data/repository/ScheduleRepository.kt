
package com.example.fittrack.data.repository

import android.content.Context
import com.example.fittrack.data.model.ScheduleItem
import com.example.fittrack.data.model.ScheduleRequest
import com.example.fittrack.data.model.SportItem
import com.example.fittrack.data.remote.RetrofitClient

class ScheduleRepository(context: Context) {

    private val api = RetrofitClient.apiService

    private val preferences = context.applicationContext
        .getSharedPreferences(
            "fittrack_session",
            Context.MODE_PRIVATE
        )

    private fun authorization(): String {
        val token = preferences.getString("access_token", null)
            ?: throw Exception("Token autentikasi tidak ditemukan.")

        return "Bearer $token"
    }

    suspend fun getSchedules(): List<ScheduleItem> {
        val response = api.getSchedules(authorization())

        if (!response.success) {
            throw Exception(response.message)
        }

        return response.data
    }

    suspend fun getSports(): List<SportItem> {
        val response = api.getSports(authorization())

        if (!response.success) {
            throw Exception(response.message)
        }

        return response.data.filter {
            it.status.equals("aktif", ignoreCase = true)
        }
    }

    suspend fun getScheduleDetail(id: Int): ScheduleItem {
        val response = api.getScheduleDetail(
            authorization(),
            id
        )

        if (!response.success) {
            throw Exception(response.message)
        }

        return response.data
    }

    suspend fun createSchedule(request: ScheduleRequest) {
        val response = api.createSchedule(
            authorization(),
            request
        )

        if (!response.success) {
            throw Exception(response.message)
        }
    }

    suspend fun updateSchedule(
        id: Int,
        request: ScheduleRequest
    ) {
        val response = api.updateSchedule(
            authorization(),
            id,
            request
        )

        if (!response.success) {
            throw Exception(response.message)
        }
    }

    suspend fun deleteSchedule(id: Int) {
        val response = api.deleteSchedule(
            authorization(),
            id
        )

        if (!response.success) {
            throw Exception(response.message)
        }
    }
}