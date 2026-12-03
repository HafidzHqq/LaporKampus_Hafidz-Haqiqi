package com.example.myapplication.data

import kotlin.system.measureTimeMillis
import kotlinx.coroutines.async
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking

fun main() = runBlocking {
    launch { println("Notifikasi terkirim") }

    // 1. Bersamaan (async dijalankan dulu, baru await)
    val bersamaan = measureTimeMillis {
        val a = async { ambilLaporan(7) }
        val b = async { ambilRiwayat(7) }
        a.await()
        b.await()
    }

    // 2. Berurutan (tanpa async)
    val berurutan = measureTimeMillis {
        ambilLaporan(7)
        ambilRiwayat(7)
    }

    // 3. async {}.await() satu baris (kembali berjalan berurutan)
    val satuBaris = measureTimeMillis {
        val a = async { ambilLaporan(7) }.await()
        val b = async { ambilRiwayat(7) }.await()
        println("Hasil satu baris: ${a.judul} | $b")
    }

    println("Bersamaan : $bersamaan ms")
    println("Berurutan : $berurutan ms")
    println("Satu baris: $satuBaris ms")
}
