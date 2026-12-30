package com.example.fittrack.data.model

import com.google.gson.annotations.SerializedName

data class HistoryItem(
    @SerializedName("id_aktivitas")
    val idAktivitas: Int,

    @SerializedName("tanggal")
    val tanggal: String,

    @SerializedName("durasi_menit")
    val durasiMenit: Int,

    @SerializedName("intensitas")
    val intensitas: String,

    @SerializedName("catatan")
    val catatan: String?,

    @SerializedName("id_olahraga")
    val idOlahraga: Int,

    @SerializedName("nama_olahraga")
    val namaOlahraga: String,

    @SerializedName("id_kategori")
    val idKategori: Int,

    @SerializedName("nama_kategori")
    val namaKategori: String
)