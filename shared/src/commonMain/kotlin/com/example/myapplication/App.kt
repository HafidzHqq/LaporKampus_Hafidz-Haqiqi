package com.example.myapplication

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.myapplication.data.PenyimpananLaporan
import com.example.myapplication.model.Laporan
import com.example.myapplication.model.StatusLaporan
import com.example.myapplication.ui.DaftarLaporan
import com.example.myapplication.ui.FormLaporanScreen

val contohLaporan = listOf(
    Laporan(1, "Proyektor mati", "GKU 1 R201", null),
    Laporan(2, "AC mati", "GKU 2 R305", null, StatusLaporan.Diproses("Pak Joko")),
    Laporan(3, "Keran bocor", "Perpustakaan", null, StatusLaporan.Selesai("Keran diganti")),
)

@Composable
fun App() = MaterialTheme {
    var diForm by remember { mutableStateOf(false) }
    val daftar by PenyimpananLaporan.daftar.collectAsState()
    Column(modifier = Modifier.safeContentPadding().fillMaxSize()) {
        Button(
            onClick = { diForm = !diForm },
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
        ) {
            Text(if (diForm) "Lihat daftar" else "Lapor")
        }
        if (diForm) {
            FormLaporanScreen()
        } else {
            DaftarLaporan(daftar, onPilih = { println("Dipilih #${it.id}") })
        }
    }
}
