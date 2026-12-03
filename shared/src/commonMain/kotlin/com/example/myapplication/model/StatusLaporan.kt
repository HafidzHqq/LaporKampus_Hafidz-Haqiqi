package com.example.myapplication.model

sealed class StatusLaporan {
    data object Baru : StatusLaporan()
    data class Diproses(val petugas: String) : StatusLaporan()
    data class Selesai(val catatan: String) : StatusLaporan()
    data class Ditolak(val alasan: String) : StatusLaporan()
}

fun warna(s: StatusLaporan): String = when (s) {
    StatusLaporan.Baru -> "Abu-abu"
    is StatusLaporan.Diproses -> "Kuning"
    is StatusLaporan.Selesai -> "Hijau"
    is StatusLaporan.Ditolak -> "Merah"
}

fun StatusLaporan.label(): String = when (this) {
    StatusLaporan.Baru -> "Menunggu Petugas"
    is StatusLaporan.Diproses -> "Ditangani $petugas"
    is StatusLaporan.Selesai -> "Selesai: $catatan"
    is StatusLaporan.Ditolak -> "Ditolak: $alasan"
}
