package com.example.myapplication.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.myapplication.platform.rememberAmbilFoto

@Composable
fun FormLaporanScreen(
    selesai: () -> Unit = {},
    vm: FormLaporanViewModel = viewModel { FormLaporanViewModel() },
) {
    val state by vm.uiState.collectAsState()
    val ambilFoto = rememberAmbilFoto { vm.lampirkanFoto(it) }
    LaunchedEffect(state.pesan) {
        if (state.pesan == "Laporan terkirim") selesai()
    }
    Column(
        modifier = Modifier
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        KolomTeks("Judul", state.judul, vm::ubahJudul, pesanGalat = state.galatJudul)
        KolomTeks("Lokasi", state.lokasi, vm::ubahLokasi)
        KolomTeks("Kategori", state.kategori, vm::ubahKategori)
        KolomTeks("Urgensi", state.urgensi, vm::ubahUrgensi)
        KolomTeks("Deskripsi", state.deskripsi, vm::ubahDeskripsi)
        OutlinedButton(onClick = ambilFoto) {
            Text("Ambil foto bukti")
        }
        state.foto?.let { Text("Foto terlampir, ${it.size / 1024} KB") }
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Button(onClick = vm::kirim, enabled = state.bisaKirim) {
                Text(if (state.sedangMengirim) "Mengirim..." else "Kirim")
            }
            OutlinedButton(onClick = vm::kosongkan, enabled = !state.sedangMengirim) {
                Text("Kosongkan")
            }
        }
        state.pesan?.let { Text(it) }
    }
}
