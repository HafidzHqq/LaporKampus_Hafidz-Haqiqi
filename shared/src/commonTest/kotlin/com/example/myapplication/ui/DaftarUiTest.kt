package com.example.myapplication.ui

import androidx.compose.ui.test.ExperimentalTestApi
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.runComposeUiTest
import com.example.myapplication.model.Laporan
import kotlin.test.Test
import kotlin.test.assertEquals

@OptIn(ExperimentalTestApi::class)
class DaftarUiTest {
    @Test
    fun ketukKartuMembukaDetailDenganIdnya() = runComposeUiTest {
        var dibuka: Int? = null
        setContent {
            LayarDaftar(
                daftar = listOf(Laporan(7, "AC mati", "GKU 1 R201", null)),
                bukaDetail = { dibuka = it },
                bukaForm = {},
            )
        }

        onNodeWithText("AC mati").assertIsDisplayed().performClick()

        assertEquals(7, dibuka)
    }
}
