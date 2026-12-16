package com.example.fittrack.data.remote

data class ApiResponse<T>(
    val success: Boolean,
    val message: String,
    val data: T
)

data class HealthData(
    val server: String,
    val database: String
)
