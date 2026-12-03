package com.example.myapplication.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun SapaanPelapor(nama: String) {
    Text(
        text = "Halo, $nama",
        fontSize = 24.sp,
    )
}

@Composable
fun TombolAksi(
    onKirim: () -> Unit = {},
    onSimpanDraf: () -> Unit = {},
    onBatal: () -> Unit = {},
) {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Button(onClick = onKirim) {
            Text("Kirim laporan")
        }
        OutlinedButton(onClick = onSimpanDraf) {
            Text("Simpan draf")
        }
        TextButton(onClick = onBatal) {
            Text("Batal")
        }
    }
}
