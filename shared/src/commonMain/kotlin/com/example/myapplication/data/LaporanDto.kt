package com.example.myapplication.data

import kotlinx.serialization.Serializable

@Serializable
data class LaporanDto(
    val id: Int,
    val judul: String,
    val lokasi: String,
    val status: String = "Baru",
    val petugas: String? = null,
    val catatan: String? = null,
)

@Serializable
data class LaporanBaruDto(
    val judul: String,
    val lokasi: String,
)
