package com.example.myapplication

import app.cash.sqldelight.driver.jdbc.sqlite.JdbcSqliteDriver
import com.example.myapplication.data.keLaporan
import com.example.myapplication.model.StatusLaporan
import id.ac.itera.laporkampus.db.LaporKampusDb
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull

class LaporKampusDbTest {
    @Test
    fun simpanBacaDanHapusLaporanDanDraf() {
        val driver = JdbcSqliteDriver(JdbcSqliteDriver.IN_MEMORY)
        LaporKampusDb.Schema.create(driver)
        val db = LaporKampusDb(driver)

        val q = db.laporanQueries
        q.simpan(7, "AC mati", "GKU 1 R201", "Diproses", "Pak Joko")
        q.simpan(8, "Kursi patah", "GKU 2 R305", "Baru", null)

        val semua = q.semua().executeAsList()
        assertEquals(listOf("Kursi patah", "AC mati"), semua.map { it.judul })

        val satu = q.byId(7).executeAsOneOrNull()
        assertEquals("Pak Joko", satu?.petugas)
        assertEquals(StatusLaporan.Diproses("Pak Joko"), satu?.keLaporan()?.status)

        val drafQ = db.drafQueries
        drafQ.simpanDraf("Pintu macet", "GKU 2 R305")
        val draf = drafQ.ambilDraf().executeAsOneOrNull()
        assertEquals("Pintu macet", draf?.judul)
        assertEquals("GKU 2 R305", draf?.lokasi)

        drafQ.hapusDraf()
        assertNull(drafQ.ambilDraf().executeAsOneOrNull())
    }
}
