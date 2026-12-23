package com.example.fittrack.data.model

import com.google.gson.annotations.SerializedName

data class TargetItem(
    @SerializedName("id_target")
    val idTarget: Int,

    @SerializedName("id_user")
    val idUser: Int,

    @SerializedName("nama_target")
    val namaTarget: String,

    @SerializedName("target_durasi_menit")
    val targetDurasiMenit: Int,

    @SerializedName("periode")
    val periode: String,

    @SerializedName("tanggal_mulai")
    val tanggalMulai: String,

    @SerializedName("tanggal_selesai")
    val tanggalSelesai: String,

    @SerializedName("status")
    val status: String
)

data class TargetRequest(
    @SerializedName("nama_target")
    val namaTarget: String,

    @SerializedName("target_durasi_menit")
    val targetDurasiMenit: Int,

    @SerializedName("periode")
    val periode: String,

    @SerializedName("tanggal_mulai")
    val tanggalMulai: String,

    @SerializedName("tanggal_selesai")
    val tanggalSelesai: String,

    @SerializedName("status")
    val status: String
)