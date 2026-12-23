package com.example.fittrack.data.model

import com.google.gson.annotations.SerializedName

data class ScheduleItem(
    @SerializedName("id_jadwal")
    val idJadwal: Int,

    @SerializedName("id_user")
    val idUser: Int,

    @SerializedName("id_olahraga")
    val idOlahraga: Int,

    @SerializedName("tanggal")
    val tanggal: String,

    @SerializedName("waktu")
    val waktu: String,

    @SerializedName("status")
    val status: String
)

data class ScheduleRequest(
    @SerializedName("id_olahraga")
    val idOlahraga: Int,

    @SerializedName("tanggal")
    val tanggal: String,

    @SerializedName("waktu")
    val waktu: String,

    @SerializedName("status")
    val status: String
)
