package com.example.myapplication.data

import com.example.myapplication.model.Laporan
import com.example.myapplication.model.StatusLaporan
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

fun LaporanDto.keLaporan() = Laporan(
    id = id,
    judul = judul,
    lokasi = lokasi,
    fotoUrl = null,
    status = when (status) {
        "Diproses" -> StatusLaporan.Diproses(petugas.orEmpty())
        "Selesai" -> StatusLaporan.Selesai(catatan.orEmpty())
        else -> StatusLaporan.Baru
    },
)
