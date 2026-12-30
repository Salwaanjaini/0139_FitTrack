package com.example.fittrack.data.repository

import android.content.Context
import com.example.fittrack.data.model.CategoryItem
import com.example.fittrack.data.model.CategoryRequest
import com.example.fittrack.data.model.SportItem
import com.example.fittrack.data.model.SportRequest
import com.example.fittrack.data.remote.RetrofitClient

class AdminMasterRepository(context: Context) {

    private val api = RetrofitClient.apiService

    private val preferences = context.applicationContext
        .getSharedPreferences("fittrack_session", Context.MODE_PRIVATE)

    private fun authorization(): String {
        val token = preferences.getString("access_token", null)
            ?: throw Exception("Token autentikasi tidak ditemukan.")

        return "Bearer $token"
    }

    // =========================
    // KATEGORI
    // =========================

    suspend fun getCategories(): List<CategoryItem> {
        val response = api.getCategories(authorization())

        if (!response.success) {
            throw Exception(response.message)
        }

        return response.data
    }

    suspend fun createCategory(request: CategoryRequest) {
        val response = api.createCategory(authorization(), request)

        if (!response.success) {
            throw Exception(response.message)
        }
    }

    suspend fun updateCategory(
        id: Int,
        request: CategoryRequest
    ) {
        val response = api.updateCategory(
            authorization(),
            id,
            request
        )

        if (!response.success) {
            throw Exception(response.message)
        }
    }

    suspend fun deleteCategory(id: Int) {
        val response = api.deleteCategory(authorization(), id)

        if (!response.success) {
            throw Exception(response.message)
        }
    }

    // =========================
    // OLAHRAGA
    // =========================

    suspend fun getSports(): List<SportItem> {
        val response = api.getSports(authorization())

        if (!response.success) {
            throw Exception(response.message)
        }

        return response.data
    }

    suspend fun createSport(request: SportRequest) {
        val response = api.createSport(authorization(), request)

        if (!response.success) {
            throw Exception(response.message)
        }
    }

    suspend fun updateSport(
        id: Int,
        request: SportRequest
    ) {
        val response = api.updateSport(
            authorization(),
            id,
            request
        )

        if (!response.success) {
            throw Exception(response.message)
        }
    }

    suspend fun deleteSport(id: Int) {
        val response = api.deleteSport(authorization(), id)

        if (!response.success) {
            throw Exception(response.message)
        }
    }
}