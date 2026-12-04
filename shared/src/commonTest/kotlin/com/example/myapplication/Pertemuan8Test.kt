package com.example.myapplication

import com.example.myapplication.domain.gedungTerdekat
import com.example.myapplication.platform.Koordinat
import com.example.myapplication.platform.PemberitahuPalsu
import kotlin.test.Test
import kotlin.test.assertEquals

class Pertemuan8Test {
    @Test
    fun gedungTerdekatDenganTigaDanEmpatGedung() {
        val tigaGedung = mapOf(
            "GKU 1" to Koordinat(1.0, 1.0),
            "GKU 2" to Koordinat(1.0, 3.0),
            "Labtek 1" to Koordinat(4.0, 1.0),
        )
        assertEquals("GKU 2", gedungTerdekat(Koordinat(1.2, 2.4), tigaGedung))

        val empatGedung = tigaGedung + ("Perpustakaan" to Koordinat(1.1, 2.3))
        assertEquals("Perpustakaan", gedungTerdekat(Koordinat(1.2, 2.4), empatGedung))
    }

    @Test
    fun pemberitahuPalsuMenyimpanPesan() {
        val palsu = PemberitahuPalsu()
        palsu.tampilkan("Laporan #7", "Diproses oleh Pak Joko")
        palsu.tampilkan("Laporan #7", "Selesai diperbaiki")

        assertEquals(
            listOf(
                "Laporan #7: Diproses oleh Pak Joko",
                "Laporan #7: Selesai diperbaiki",
            ),
            palsu.riwayat,
        )
    }
}
