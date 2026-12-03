package com.example.myapplication.modifierdemo

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.BatteryFull
import androidx.compose.material.icons.filled.SignalCellular4Bar
import androidx.compose.material.icons.filled.Wifi
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.ImageComposeScene
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import androidx.compose.ui.window.rememberWindowState
import com.example.myapplication.contohLaporan
import com.example.myapplication.ui.LayarDaftar
import com.example.myapplication.ui.LayarUtama
import java.io.File
import org.jetbrains.skia.EncodedImageFormat

@Composable
fun ContohModifier(bukaDetail: () -> Unit = {}) {
    MaterialTheme {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = Color.White,
        ) {
            Box(modifier = Modifier.fillMaxSize()) {
                Text(
                    text = "Diproses",
                    modifier = Modifier
                        .padding(16.dp)
                        .background(Color(0xFFF6EDCF))
                        .padding(8.dp)
                        .clickable { bukaDetail() },
                )
            }
        }
    }
}

@Composable
private fun PhoneFrame(content: @Composable () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF1E2229))
            .padding(24.dp),
        contentAlignment = Alignment.Center,
    ) {
        // Outer metallic/black phone bezel
        Box(
            modifier = Modifier
                .fillMaxSize()
                .clip(RoundedCornerShape(44.dp))
                .background(Color(0xFF111318))
                .border(3.dp, Color(0xFF6B7280), RoundedCornerShape(44.dp))
                .padding(10.dp),
        ) {
            // Inner phone screen
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .clip(RoundedCornerShape(34.dp))
                    .background(Color.White),
            ) {
                // Status bar + punch-hole camera
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(34.dp)
                        .background(Color.White)
                        .padding(horizontal = 20.dp),
                ) {
                    Text(
                        text = "09:41",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = Color(0xFF111827),
                        modifier = Modifier.align(Alignment.CenterStart),
                    )
                    Box(
                        modifier = Modifier
                            .size(13.dp)
                            .clip(CircleShape)
                            .background(Color(0xFF111318))
                            .align(Alignment.Center),
                    )
                    Row(
                        modifier = Modifier.align(Alignment.CenterEnd),
                        horizontalArrangement = Arrangement.spacedBy(4.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Icon(
                            imageVector = Icons.Default.SignalCellular4Bar,
                            contentDescription = null,
                            tint = Color(0xFF111827),
                            modifier = Modifier.size(13.dp),
                        )
                        Icon(
                            imageVector = Icons.Default.Wifi,
                            contentDescription = null,
                            tint = Color(0xFF111827),
                            modifier = Modifier.size(13.dp),
                        )
                        Icon(
                            imageVector = Icons.Default.BatteryFull,
                            contentDescription = null,
                            tint = Color(0xFF111827),
                            modifier = Modifier.size(14.dp),
                        )
                    }
                }

                // App screen content
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f),
                ) {
                    content()
                }

                // Bottom gesture indicator bar
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(22.dp)
                        .background(Color.White),
                    contentAlignment = Alignment.Center,
                ) {
                    Box(
                        modifier = Modifier
                            .width(110.dp)
                            .height(4.dp)
                            .clip(RoundedCornerShape(50))
                            .background(Color(0xFF1F2937)),
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalComposeUiApi::class)
private fun renderPhonePng(
    outputFile: File,
    width: Int = 860,
    height: Int = 1720,
    density: Float = 2f,
    content: @Composable () -> Unit,
) {
    val scene = ImageComposeScene(
        width = width,
        height = height,
        density = Density(density),
    ) {
        PhoneFrame {
            content()
        }
    }
    try {
        scene.render()
        val bytes = scene.render()
            .encodeToData(EncodedImageFormat.PNG)
            ?.bytes
            ?: error("Gagal encode PNG")
        outputFile.parentFile?.mkdirs()
        outputFile.writeBytes(bytes)
        println("Saved: ${outputFile.absolutePath}")
    } finally {
        scene.close()
    }
}

fun main(args: Array<String>) {
    if (args.firstOrNull() == "--capture-all") {
        val outDir = File(args.getOrNull(1) ?: ".")

        // Bagian 2 No. 4: padding(16.dp).background(...).padding(8.dp)
        renderPhonePng(File(outDir, "screenshot_modifier.png")) {
            ContohModifier()
        }

        // Bagian 2 No. 1: LayarDaftar dengan spacedBy, SpaceBetween, dan Center
        renderPhonePng(File(outDir, "screenshot_layar_daftar_spacedby.png")) {
            MaterialTheme {
                Surface(modifier = Modifier.fillMaxSize(), color = Color.White) {
                    LayarDaftar(contohLaporan, Arrangement.spacedBy(12.dp))
                }
            }
        }
        renderPhonePng(File(outDir, "screenshot_layar_daftar_spacebetween.png")) {
            MaterialTheme {
                Surface(modifier = Modifier.fillMaxSize(), color = Color.White) {
                    LayarDaftar(contohLaporan, Arrangement.SpaceBetween)
                }
            }
        }
        renderPhonePng(File(outDir, "screenshot_layar_daftar_center.png")) {
            MaterialTheme {
                Surface(modifier = Modifier.fillMaxSize(), color = Color.White) {
                    LayarDaftar(contohLaporan, Arrangement.Center)
                }
            }
        }

        // Bagian 3: LayarUtama
        renderPhonePng(File(outDir, "screenshot_layar_utama.png")) {
            MaterialTheme {
                LayarUtama(contohLaporan)
            }
        }
        return
    }

    application {
        Window(
            onCloseRequest = ::exitApplication,
            title = "ContohModifier",
            state = rememberWindowState(width = 430.dp, height = 860.dp),
        ) {
            PhoneFrame {
                ContohModifier(bukaDetail = { println("Buka detail") })
            }
        }
    }
}
