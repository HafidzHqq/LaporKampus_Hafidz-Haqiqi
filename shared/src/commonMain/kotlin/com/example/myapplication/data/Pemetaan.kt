package com.example.myapplication.data

import com.example.myapplication.model.Laporan
import com.example.myapplication.model.StatusLaporan
import id.ac.itera.laporkampus.db.LaporanEntity

fun LaporanEntity.keLaporan() = Laporan(
    id = id.toInt(),
    judul = judul,
    lokasi = lokasi,
    fotoUrl = null,
    status = when (status) {
        "Diproses" -> StatusLaporan.Diproses(petugas.orEmpty())
        "Selesai" -> StatusLaporan.Selesai("")
        else -> StatusLaporan.Baru
    },
)
