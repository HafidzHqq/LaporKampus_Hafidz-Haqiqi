package com.example.myapplication.flowdemo

import com.example.myapplication.data.pantauStatus
import com.example.myapplication.model.label
import kotlin.system.measureTimeMillis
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
}
