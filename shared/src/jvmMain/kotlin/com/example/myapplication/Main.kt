package com.example.myapplication

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import com.example.myapplication.data.DriverFactory

fun main() = application {
    Window(
        onCloseRequest = ::exitApplication,
        title = "LaporKampus",
    ) {
        App(
            driverFactory = DriverFactory(),
            geminiApiKey = System.getenv("GEMINI_API_KEY") ?: "",
        )
    }
}
