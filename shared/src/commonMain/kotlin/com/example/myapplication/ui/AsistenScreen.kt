package com.example.myapplication.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.myapplication.ai.SaranLaporan
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun AsistenScreen(
    onPakaiSaran: (SaranLaporan, String) -> Unit,
    onIsiManual: () -> Unit = {},
    vm: AsistenViewModel = koinViewModel(),
) {
    var deskripsi by rememberSaveable { mutableStateOf("") }
    val state by vm.ui.collectAsState()
    val sedangMemuat = state == AsistenUiState.Memuat

    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Text("Asisten", style = MaterialTheme.typography.headlineSmall)
        KolomTeks(
            label = "Deskripsi kerusakan",
            value = deskripsi,
            onValueChange = { deskripsi = it },
        )
        Text(
            text = "Teks deskripsi akan diproses layanan AI. Jangan sertakan NIM, nama, atau nomor HP.",
            style = MaterialTheme.typography.bodySmall,
        )
        Button(
            onClick = { vm.minta(deskripsi) },
            enabled = deskripsi.isNotBlank() && !sedangMemuat,
        ) {
            Text(if (sedangMemuat) "Meminta saran..." else "Minta saran")
        }

        when (val s = state) {
            AsistenUiState.Kosong -> Unit
            AsistenUiState.Memuat -> CircularProgressIndicator()
            is AsistenUiState.Saran -> KartuSaran(
                saran = s.isi,
                onPakai = {
                    onPakaiSaran(s.isi, deskripsi)
                    vm.abaikan()
                },
                onAbaikan = vm::abaikan,
            )
            is AsistenUiState.Gagal -> Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(s.pesan, color = MaterialTheme.colorScheme.error)
                OutlinedButton(onClick = onIsiManual) {
                    Text("Isi form manual")
                }
            }
        }
    }
}
