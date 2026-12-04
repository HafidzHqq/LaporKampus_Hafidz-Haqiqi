package com.example.myapplication

import com.example.myapplication.data.artiStatus
import kotlin.test.Test
import kotlin.test.assertEquals

class StatusHttpTest {
    @Test
    fun artiStatusMengelompokkanKodeHttp() {
        assertEquals("berhasil", artiStatus(200))
        assertEquals("dialihkan", artiStatus(301))
        assertEquals("permintaan kita keliru", artiStatus(404))
        assertEquals("server bermasalah", artiStatus(500))
    }
}
