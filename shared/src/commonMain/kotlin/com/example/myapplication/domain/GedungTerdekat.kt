package com.example.myapplication.domain

import com.example.myapplication.platform.Koordinat
import kotlin.math.pow

fun gedungTerdekat(posisi: Koordinat, gedung: Map<String, Koordinat>): String? =
    gedung.minByOrNull { (_, g) ->
        (g.lat - posisi.lat).pow(2) + (g.lon - posisi.lon).pow(2)
    }?.key
