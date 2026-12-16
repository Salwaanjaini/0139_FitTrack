package com.example.fittrack.data.model

import com.google.gson.annotations.SerializedName

data class RegisterRequest(
    @SerializedName("nama")
    val nama: String,

    @SerializedName("email")
    val email: String,

    @SerializedName("password")
    val password: String
)

data class LoginRequest(
    @SerializedName("email")
    val email: String,

    @SerializedName("password")
    val password: String
)

data class AuthData(
    @SerializedName("user")
    val user: User,

    @SerializedName("token")
    val token: String
)

data class User(
    @SerializedName("id_user")
    val idUser: Int,

    @SerializedName("nama")
    val nama: String,

    @SerializedName("email")
    val email: String,

    @SerializedName("role")
    val role: String,

    @SerializedName("foto_path")
    val fotoPath: String?,

    @SerializedName("created_at")
    val createdAt: String?
)
