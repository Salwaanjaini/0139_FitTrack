
package com.example.fittrack.data.remote

import com.example.fittrack.data.model.AuthData
import com.example.fittrack.data.model.LoginRequest
import com.example.fittrack.data.model.RegisterRequest
import com.example.fittrack.data.model.User
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.POST

interface ApiService {

    // TEST BACKEND
    @GET("health")
    suspend fun checkHealth(): ApiResponse<HealthData>

    // REGISTER
    @POST("auth/register")
    suspend fun register(
        @Body request: RegisterRequest
    ): ApiResponse<AuthData>

    // LOGIN
    @POST("auth/login")
    suspend fun login(
        @Body request: LoginRequest
    ): ApiResponse<AuthData>

    // GET USER SESSION
    @GET("auth/me")
    suspend fun getProfile(
        @Header("Authorization") token: String
    ): ApiResponse<User>
}
