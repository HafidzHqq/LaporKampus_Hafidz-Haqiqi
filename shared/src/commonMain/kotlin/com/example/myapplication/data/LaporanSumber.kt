package com.example.myapplication.data

import com.example.myapplication.model.Laporan
import kotlinx.coroutines.delay

suspend fun ambilLaporan(id: Int): Laporan {
    delay(1000) // pura-pura menunggu server
    return Laporan(id, "Proyektor mati", "GKU 1 R201", null)
}

suspend fun ambilRiwayat(id: Int): List<String> {
    delay(1500) // diganti dari delay(800) menjadi delay(1500)
    return listOf("Dikirim 08.10", "Diterima 08.40")
}
