package com.example.myapplication

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.example.myapplication.model.Laporan
import com.example.myapplication.model.StatusLaporan
import com.example.myapplication.nav.RuteAsisten
import com.example.myapplication.nav.RuteBeranda
import com.example.myapplication.nav.RuteDetail
import com.example.myapplication.nav.RuteForm
import com.example.myapplication.nav.RuteProfil
import com.example.myapplication.ui.FormLaporanScreen
import com.example.myapplication.ui.LayarDaftar
import com.example.myapplication.ui.LayarDetail

val contohLaporan = listOf(
    Laporan(1, "Proyektor mati", "GKU 1 R201", null),
    Laporan(2, "AC mati", "GKU 2 R305", null, StatusLaporan.Diproses("Pak Joko")),
    Laporan(3, "Keran bocor", "Perpustakaan", null, StatusLaporan.Selesai("Keran diganti")),
)

@Composable
fun App() = MaterialTheme {
    val nav = rememberNavController()
    NavHost(navController = nav, startDestination = RuteBeranda) {
        composable<RuteBeranda> {
            LayarDaftar(
                bukaDetail = { id -> nav.navigate(RuteDetail(id)) },
                bukaForm = { nav.navigate(RuteForm) },
            )
        }
        composable<RuteDetail> { entry ->
            val rute: RuteDetail = entry.toRoute()
            LayarDetail(id = rute.id, kembali = { nav.popBackStack() })
        }
        composable<RuteForm> {
            FormLaporanScreen()
        }
        composable<RuteAsisten> { Text("Asisten AI, diisi di Modul 9") }
        composable<RuteProfil> { Text("Profil") }
    }
}
