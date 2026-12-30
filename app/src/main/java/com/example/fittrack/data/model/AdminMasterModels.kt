package com.example.fittrack.data.model

import com.google.gson.annotations.SerializedName

data class CategoryRequest(
    @SerializedName("nama_kategori")
    val namaKategori: String,

    @SerializedName("deskripsi")
    val deskripsi: String?
)

data class SportRequest(
    @SerializedName("id_kategori")
    val idKategori: Int,

    @SerializedName("nama_olahraga")
    val namaOlahraga: String,

    @SerializedName("deskripsi")
    val deskripsi: String?,

    @SerializedName("status")
    val status: String
)