package com.example.myapplication

import androidx.compose.ui.window.ComposeUIViewController
import com.example.myapplication.data.DriverFactory

fun MainViewController() = ComposeUIViewController { App(DriverFactory()) }
