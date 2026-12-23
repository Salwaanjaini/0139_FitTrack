package com.example.fittrack.data.repository

import android.content.Context
import com.example.fittrack.data.model.TargetItem
import com.example.fittrack.data.model.TargetRequest
import com.example.fittrack.data.remote.RetrofitClient

class TargetRepository(context: Context) {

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

    suspend fun getTargets(): List<TargetItem> {
        val response = api.getTargets(getAuthorization())

        if (!response.success) {
            throw Exception(response.message)
        }

        return response.data
    }

    suspend fun getTargetDetail(id: Int): TargetItem {
        val response = api.getTargetDetail(
            getAuthorization(),
            id
        )

        if (!response.success) {
            throw Exception(response.message)
        }

        return response.data
    }

    suspend fun createTarget(request: TargetRequest) {
        val response = api.createTarget(
            getAuthorization(),
            request
        )

        if (!response.success) {
            throw Exception(response.message)
        }
    }

    suspend fun updateTarget(
        id: Int,
        request: TargetRequest
    ) {
        val response = api.updateTarget(
            getAuthorization(),
            id,
            request
        )

        if (!response.success) {
            throw Exception(response.message)
        }
    }

    suspend fun deleteTarget(id: Int) {
        val response = api.deleteTarget(
            getAuthorization(),
            id
        )

        if (!response.success) {
            throw Exception(response.message)
        }
    }
}