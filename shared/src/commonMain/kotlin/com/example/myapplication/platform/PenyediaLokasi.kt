package com.example.myapplication.platform

data class Koordinat(val lat: Double, val lon: Double)

interface PenyediaLokasi {
    suspend fun sekarang(): Koordinat?
}
