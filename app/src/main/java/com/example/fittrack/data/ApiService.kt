package com.example.fittrack.data.remote

import retrofit2.http.GET

interface ApiService {

    @GET("health")
    suspend fun checkHealth(): ApiResponse<HealthData>

}
