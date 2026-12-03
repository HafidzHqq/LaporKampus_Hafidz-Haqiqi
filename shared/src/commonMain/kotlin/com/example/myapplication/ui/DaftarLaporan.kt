package com.example.myapplication.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapplication.model.Laporan
import com.example.myapplication.model.StatusLaporan

@Composable
fun DaftarLaporan(
    semua: List<Laporan>,
    onPilih: (Laporan) -> Unit,
) {
    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        items(semua, key = { it.id }) { laporan ->
            KartuLaporan(laporan, onKlik = { onPilih(laporan) })
        }
    }
}

@Composable
fun LayarUtama(semua: List<Laporan>) {
    val belumSelesaiTerbaru = semua
        .filter { it.status !is StatusLaporan.Selesai }
        .sortedByDescending { it.id }

    Scaffold(
        floatingActionButton = {
            FloatingActionButton(onClick = { /* Pertemuan 5 */ }) {
                Icon(Icons.Default.Add, contentDescription = "Buat laporan baru")
            }
        }
    ) { padding ->
        Column(Modifier.padding(padding)) {
            Text(
                text = "LaporKampus",
                fontSize = 28.sp,
                modifier = Modifier.padding(16.dp),
            )
            DaftarLaporan(
                semua = belumSelesaiTerbaru,
                onPilih = { println("Dipilih #${it.id}") },
            )
        }
    }
}

fun ulangi(kali: Int, aksi: (Int) -> Unit) {
    for (i in 1..kali) {
        aksi(i)
    }
}
