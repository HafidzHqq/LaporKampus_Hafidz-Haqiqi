package com.example.myapplication.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun DaftarScreen(
    bukaDetail: (Int) -> Unit,
    bukaForm: () -> Unit,
    vm: DaftarViewModel = koinViewModel(),
) {
    val laporan by vm.laporan.collectAsState()
    val pesan by vm.pesan.collectAsState()
    Column {
        pesan?.let { teks ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(0xFFF6EDCF))
                    .padding(12.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(teks, Modifier.weight(1f))
                TextButton(onClick = vm::segarkan) { Text("Coba lagi") }
            }
        }
        LayarDaftar(laporan, bukaDetail, bukaForm)
    }
}

@Composable
fun PesanGagal(pesan: String, onCobaLagi: () -> Unit) {
    Column(
        modifier = Modifier.padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Text(pesan)
        Button(onClick = onCobaLagi) {
            Text("Coba lagi")
        }
    }
}
