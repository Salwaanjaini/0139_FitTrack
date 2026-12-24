package com.example.fittrack.data.model

import com.google.gson.annotations.SerializedName

data class UpdateProfileRequest(
    @SerializedName("nama")
    val nama: String,

    @SerializedName("email")
    val email: String
)

data class ProfilePhotoData(
    @SerializedName("foto_path")
    val fotoPath: String
)