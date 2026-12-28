package com.example.fittrack.data.remote

import com.example.fittrack.data.model.ActivityItem
import com.example.fittrack.data.model.ActivityRequest
import com.example.fittrack.data.model.AuthData
import com.example.fittrack.data.model.LoginRequest
import com.example.fittrack.data.model.ProfilePhotoData
import com.example.fittrack.data.model.RegisterRequest
import com.example.fittrack.data.model.ScheduleItem
import com.example.fittrack.data.model.ScheduleRequest
import com.example.fittrack.data.model.SportItem
import com.example.fittrack.data.model.TargetItem
import com.example.fittrack.data.model.TargetRequest
import com.example.fittrack.data.model.UpdateProfileRequest
import com.example.fittrack.data.model.User

import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path

import okhttp3.MultipartBody
import retrofit2.http.Multipart
import retrofit2.http.Part

interface ApiService {

    @GET("health")
    suspend fun checkHealth(): ApiResponse<HealthData>

    // AUTH
    @POST("auth/register")
    suspend fun register(
        @Body request: RegisterRequest
    ): ApiResponse<AuthData>

    @POST("auth/login")
    suspend fun login(
        @Body request: LoginRequest
    ): ApiResponse<AuthData>

    @GET("auth/me")
    suspend fun getProfile(
        @Header("Authorization") token: String
    ): ApiResponse<User>

    // OLAHRAGA
    @GET("olahraga")
    suspend fun getSports(
        @Header("Authorization") token: String
    ): ApiResponse<List<SportItem>>

    // AKTIVITAS
    @GET("aktivitas")
    suspend fun getActivities(
        @Header("Authorization") token: String
    ): ApiResponse<List<ActivityItem>>

    @GET("aktivitas/{id}")
    suspend fun getActivityDetail(
        @Header("Authorization") token: String,
        @Path("id") id: Int
    ): ApiResponse<ActivityItem>

    @POST("aktivitas")
    suspend fun createActivity(
        @Header("Authorization") token: String,
        @Body request: ActivityRequest
    ): ApiResponse<ActivityItem>

    @PUT("aktivitas/{id}")
    suspend fun updateActivity(
        @Header("Authorization") token: String,
        @Path("id") id: Int,
        @Body request: ActivityRequest
    ): ApiResponse<ActivityItem>

    @DELETE("aktivitas/{id}")
    suspend fun deleteActivity(
        @Header("Authorization") token: String,
        @Path("id") id: Int
    ): ApiResponse<Any?>

    // JADWAL
    @GET("jadwal")
    suspend fun getSchedules(
        @Header("Authorization") token: String
    ): ApiResponse<List<ScheduleItem>>

    @GET("jadwal/{id}")
    suspend fun getScheduleDetail(
        @Header("Authorization") token: String,
        @Path("id") id: Int
    ): ApiResponse<ScheduleItem>

    @POST("jadwal")
    suspend fun createSchedule(
        @Header("Authorization") token: String,
        @Body request: ScheduleRequest
    ): ApiResponse<ScheduleItem>

    @PUT("jadwal/{id}")
    suspend fun updateSchedule(
        @Header("Authorization") token: String,
        @Path("id") id: Int,
        @Body request: ScheduleRequest
    ): ApiResponse<ScheduleItem>

    @DELETE("jadwal/{id}")
    suspend fun deleteSchedule(
        @Header("Authorization") token: String,
        @Path("id") id: Int
    ): ApiResponse<Any?>

    // TARGET OLAHRAGA
    @GET("target")
    suspend fun getTargets(
        @Header("Authorization") token: String
    ): ApiResponse<List<TargetItem>>

    @GET("target/{id}")
    suspend fun getTargetDetail(
        @Header("Authorization") token: String,
        @Path("id") id: Int
    ): ApiResponse<TargetItem>

    @POST("target")
    suspend fun createTarget(
        @Header("Authorization") token: String,
        @Body request: TargetRequest
    ): ApiResponse<TargetItem>

    @PUT("target/{id}")
    suspend fun updateTarget(
        @Header("Authorization") token: String,
        @Path("id") id: Int,
        @Body request: TargetRequest
    ): ApiResponse<TargetItem>

    @DELETE("target/{id}")
    suspend fun deleteTarget(
        @Header("Authorization") token: String,
        @Path("id") id: Int
    ): ApiResponse<Any?>

    // PROFILE
    @PUT("profile")
    suspend fun updateProfile(
        @Header("Authorization") token: String,
        @Body request: UpdateProfileRequest
    ): ApiResponse<User>

    @Multipart
    @POST("profile/photo")
    suspend fun uploadProfilePhoto(
        @Header("Authorization") token: String,
        @Part foto: MultipartBody.Part
    ): ApiResponse<ProfilePhotoData>

    @DELETE("profile/photo")
    suspend fun deleteProfilePhoto(
        @Header("Authorization") token: String
    ): ApiResponse<Any?>

    @GET("users")
    suspend fun getUsers(
        @Header("Authorization") token: String
    ): ApiResponse<List<User>>
}