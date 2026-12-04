package com.example.myapplication.ui

data class FormLaporanUiState(
    val judul: String = "",
    val lokasi: String = "",
    val deskripsi: String = "",
    val kategori: String = "",
    val urgensi: String = "Sedang",
    val prioritas: Int = 3,
    val sedangMengirim: Boolean = false,
    val pesan: String? = null,
    val foto: ByteArray? = null,
) {
    val galatJudul: String?
        get() = if (judul.isNotEmpty() && judul.trim().length < 3) {
            "Judul minimal 3 huruf"
        } else {
            null
        }

    val bisaKirim: Boolean
        get() = !sedangMengirim &&
            judul.trim().length >= 3 &&
            lokasi.isNotBlank()
}
