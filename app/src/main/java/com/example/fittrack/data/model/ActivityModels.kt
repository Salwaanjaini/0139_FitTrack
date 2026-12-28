package com.example.fittrack.data.model

import com.google.gson.annotations.SerializedName

data class ActivityItem(
    @SerializedName("id_aktivitas")
    val idAktivitas: Int,

    @SerializedName("id_user")
    val idUser: Int,

    @SerializedName("id_olahraga")
    val idOlahraga: Int,

    @SerializedName("tanggal")
    val tanggal: String,

    @SerializedName("durasi_menit")
    val durasiMenit: Int,

    @SerializedName("intensitas")
    val intensitas: String,

    @SerializedName("catatan")
    val catatan: String?
)

data class CategoryItem(
    @SerializedName("id_kategori")
    val idKategori: Int,

    @SerializedName("nama_kategori")
    val namaKategori: String,

    @SerializedName("deskripsi")
    val deskripsi: String?
)

data class SportItem(
    @SerializedName("id_olahraga")
    val idOlahraga: Int,

    @SerializedName("id_kategori")
    val idKategori: Int,

    @SerializedName("nama_olahraga")
    val namaOlahraga: String,

    @SerializedName("deskripsi")
    val deskripsi: String?,

    @SerializedName("status")
    val status: String?
)

data class ActivityRequest(
    @SerializedName("id_olahraga")
    val idOlahraga: Int,

    @SerializedName("tanggal")
    val tanggal: String,

    @SerializedName("durasi_menit")
    val durasiMenit: Int,

    @SerializedName("intensitas")
    val intensitas: String,

    @SerializedName("catatan")
    val catatan: String
)
