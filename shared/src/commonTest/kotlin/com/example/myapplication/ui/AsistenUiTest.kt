package com.example.myapplication.ui

import androidx.compose.ui.test.ExperimentalTestApi
import androidx.compose.ui.test.assertIsEnabled
import androidx.compose.ui.test.assertIsNotEnabled
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextInput
import androidx.compose.ui.test.runComposeUiTest
import com.example.myapplication.ai.AsistenLaporan
import com.example.myapplication.ai.SaranLaporan
import kotlin.test.Test
import kotlin.test.assertEquals

@OptIn(ExperimentalTestApi::class)
class AsistenUiTest {
    private val saran = SaranLaporan("Listrik", "GKU 2", "Rendah", "lampu kedip")

    // Menjawab seketika, tanpa jaringan dan tanpa kunci API
    private val asisten = object : AsistenLaporan {
        override suspend fun sarankan(isi: String) = Result.success(saran)
    }

    @Test
    fun saranTampilLaluBisaDipakai() = runComposeUiTest {
        val vm = AsistenViewModel(asisten)
        var dipakai: SaranLaporan? = null
        setContent {
            AsistenScreen(onPakaiSaran = { s, _ -> dipakai = s }, vm = vm)
        }
        onNodeWithText("Minta saran").assertIsNotEnabled()
        onNodeWithText("Deskripsi kerusakan").performTextInput("Lampu R305 kedip")
        onNodeWithText("Minta saran").assertIsEnabled().performClick()
        waitForIdle()

        onNodeWithText("Kategori: Listrik").assertExists()
        onNodeWithText("Pakai").performClick()

        assertEquals(saran, dipakai)
    }
}
