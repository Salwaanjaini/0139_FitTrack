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

val defaultMasterSports = listOf(
    SportItem(1, 1, "Bersepeda", "Olahraga sepeda", "aktif"),
    SportItem(2, 1, "Lari (Running)", "Olahraga lari", "aktif"),
    SportItem(3, 1, "Renang", "Olahraga renang", "aktif"),
    SportItem(4, 2, "Yoga", "Olahraga yoga", "aktif"),
    SportItem(5, 2, "Gym / Weight Training", "Latihan beban", "aktif"),
    SportItem(6, 3, "Basket", "Olahraga basket", "aktif"),
    SportItem(7, 3, "Futsal", "Olahraga futsal", "aktif"),
    SportItem(8, 2, "Jalan Santai", "Jalan kaki santai", "aktif")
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
