package com.example.myapplication.flowdemo

import com.example.myapplication.data.SumberLaporanPalsu
import com.example.myapplication.data.muatAman
import com.example.myapplication.data.pantauStatus
import com.example.myapplication.model.StatusLaporan
import com.example.myapplication.model.label
import com.example.myapplication.model.ringkas
import kotlin.system.measureTimeMillis
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.runBlocking

fun main() = runBlocking {
    // Tugas 1: panggil aliran.collect {} dua kali berturut-turut dan ukur lamanya
    val aliran = pantauStatus(7)
    val totalMs = measureTimeMillis {
        println("=== Collect 1 ===")
        aliran.collect { status -> println(status.label()) }
        println("=== Collect 2 ===")
        aliran.collect { status -> println(status.label()) }
    }
    println("Total waktu 2x collect: $totalMs ms")

    // Tugas 2: tukar urutan map dan filter, lalu perbaiki kondisi filter (sudah bertipe String)
    println("\n=== Map dulu, baru Filter ===")
    pantauStatus(7)
        .map { it.label() }
        .filter { it != "Menunggu Petugas" }
        .onEach { println("Log: $it") }
        .collect { println("Notifikasi: $it") }

    // Tugas 3: SumberLaporanPalsu.pantau memancarkan 3 status dengan copy(status = ...)
    println("\n=== SumberLaporanPalsu.pantau ===")
    SumberLaporanPalsu().pantau(7).collect { laporan ->
        println("${laporan.ringkas()} -> ${laporan.status.label()}")
    }

    // MuatAman & operator catch
    println("\n=== muatAman & catch ===")
    println(muatAman(7))
    println(muatAman(0))
    pantauStatus(7)
        .onEach { if (it is StatusLaporan.Selesai) error("koneksi putus") }
        .map { it.label() }
        .catch { emit("Status tidak bisa dimuat") }
        .collect { println(it) }
}
