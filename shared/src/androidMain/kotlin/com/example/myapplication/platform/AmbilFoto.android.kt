package com.example.myapplication.platform

import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalContext
import com.example.myapplication.ui.bukaPengaturan
import android.Manifest
import android.graphics.Bitmap
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.runtime.Composable
import java.io.ByteArrayOutputStream

@Composable
actual fun rememberAmbilFoto(hasil: (ByteArray?) -> Unit): () -> Unit {
    val kamera = rememberLauncherForActivityResult(
        ActivityResultContracts.TakePicturePreview(),
    ) { bitmap ->
        hasil(
            bitmap?.let { b ->
                val keluar = ByteArrayOutputStream()
                b.compress(Bitmap.CompressFormat.JPEG, 85, keluar)
                keluar.toByteArray()
            },
        )
    }
    val context = LocalContext.current
    var ditolak by remember { mutableStateOf(false) }
    if (ditolak) {
        AlertDialog(
            onDismissRequest = { ditolak = false },
            text = { Text("Izin kamera ditolak. Tanpa foto, laporan tetap bisa dikirim.") },
            confirmButton = {
                TextButton(onClick = {
                    ditolak = false
                    bukaPengaturan(context)
                }) { Text("Buka Pengaturan") }
            },
            dismissButton = {
                TextButton(onClick = { ditolak = false }) { Text("Tutup") }
            },
        )
    }
    val izin = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission(),
    ) { boleh ->
        if (boleh) {
            kamera.launch(null)
        } else {
            ditolak = true
            hasil(null)
        }
    }
    return { izin.launch(Manifest.permission.CAMERA) }
}
