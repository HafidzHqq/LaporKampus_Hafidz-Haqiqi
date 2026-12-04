package com.example.myapplication.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapplication.data.PenyimpananLaporan
import com.example.myapplication.model.Laporan

@Composable
fun LayarDaftar(
    semua: List<Laporan>,
    verticalArrangement: Arrangement.Vertical = Arrangement.spacedBy(12.dp),
) {
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = verticalArrangement,
    ) {
        Text("LaporKampus", fontSize = 28.sp)
        Text("${semua.size} laporan aktif", color = Color.Gray)
        semua.take(3).forEach { Text(it.judul) }
    }
}

@Composable
fun LayarDaftar(
    daftar: List<Laporan>,
    bukaDetail: (Int) -> Unit,
    bukaForm: () -> Unit,
) {
    Scaffold(
        floatingActionButton = {
            FloatingActionButton(onClick = bukaForm) {
                Icon(Icons.Default.Add, contentDescription = "Buat laporan")
            }
        }
    ) { padding ->
        Box(Modifier.padding(padding)) {
            DaftarLaporan(daftar, onPilih = { bukaDetail(it.id) })
        }
    }
}

@Composable
fun LayarDaftar(bukaDetail: (Int) -> Unit, bukaForm: () -> Unit) {
    val daftar by PenyimpananLaporan.daftar.collectAsState()
    LayarDaftar(daftar = daftar, bukaDetail = bukaDetail, bukaForm = bukaForm)
}

@Composable
fun BarisLokasi(lokasi: String, waktu: String) {
    Row(modifier = Modifier.fillMaxWidth()) {
        Text(
            text = lokasi,
            modifier = Modifier.weight(2f),
        )
        Text(
            text = waktu,
            modifier = Modifier.weight(1f),
            textAlign = TextAlign.End,
            color = Color.Gray,
        )
    }
}
