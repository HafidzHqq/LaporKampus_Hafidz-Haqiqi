package com.example.myapplication

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.example.myapplication.ai.AsistenGemini
import com.example.myapplication.ai.AsistenLaporan
import com.example.myapplication.ai.AsistenPalsu
import com.example.myapplication.data.DriverFactory
import com.example.myapplication.data.LaporanApi
import com.example.myapplication.data.Sumber
import com.example.myapplication.data.SumberLaporanJaringan
import com.example.myapplication.data.SumberLaporanOffline
import com.example.myapplication.data.buatClient
import com.example.myapplication.model.Laporan
import com.example.myapplication.model.StatusLaporan
import com.example.myapplication.nav.RuteAsisten
import com.example.myapplication.nav.RuteBeranda
import com.example.myapplication.nav.RuteDetail
import com.example.myapplication.nav.RuteForm
import com.example.myapplication.nav.RuteProfil
import com.example.myapplication.nav.TAB
import com.example.myapplication.nav.pindahTab
import com.example.myapplication.ui.AsistenScreen
import com.example.myapplication.ui.AsistenViewModel
import com.example.myapplication.ui.DaftarScreen
import com.example.myapplication.ui.DaftarViewModel
import com.example.myapplication.ui.DetailViewModel
import com.example.myapplication.ui.FormLaporanScreen
import com.example.myapplication.ui.FormLaporanViewModel
import com.example.myapplication.ui.LayarDetail
import id.ac.itera.laporkampus.db.LaporKampusDb

val contohLaporan = listOf(
    Laporan(1, "Proyektor mati", "GKU 1 R201", null),
    Laporan(2, "AC mati", "GKU 2 R305", null, StatusLaporan.Diproses("Pak Joko")),
    Laporan(3, "Keran bocor", "Perpustakaan", null, StatusLaporan.Selesai("Keran diganti")),
)

@Composable
fun App(
    driverFactory: DriverFactory,
    geminiApiKey: String = "",
) = MaterialTheme {
    val db = remember { LaporKampusDb(driverFactory.createDriver()) }
    val client = remember { buatClient(timeoutMillis = 15_000L) }
    val api = remember { LaporanApi(client) }
    val sumberOffline = remember { SumberLaporanOffline(db, api) }
    val sumberJaringan: Sumber<Laporan> = remember { SumberLaporanJaringan(api) }
    val asisten: AsistenLaporan = remember {
        if (geminiApiKey.isNotBlank()) AsistenGemini(client, geminiApiKey) else AsistenPalsu()
    }
    val formVm = viewModel { FormLaporanViewModel(sumberJaringan, db.drafQueries) }
    val nav = rememberNavController()
    Scaffold(
        bottomBar = {
            NavigationBar {
                val entry by nav.currentBackStackEntryAsState()
                TAB.forEach { tab ->
                    NavigationBarItem(
                        selected = entry?.destination?.hasRoute(tab.rute::class) == true,
                        onClick = { pindahTab(nav, tab.rute) },
                        icon = { Icon(tab.ikon, contentDescription = null) },
                        label = { Text(tab.label) },
                    )
                }
            }
        }
    ) { padding ->
        NavHost(
            navController = nav,
            startDestination = RuteBeranda,
            modifier = Modifier.padding(padding),
        ) {
            composable<RuteBeranda> {
                val vm = viewModel { DaftarViewModel(sumberOffline) }
                DaftarScreen(
                    vm = vm,
                    bukaDetail = { id -> nav.navigate(RuteDetail(id)) },
                    bukaForm = { nav.navigate(RuteForm) },
                )
            }
            composable<RuteDetail> { entry ->
                val id = entry.toRoute<RuteDetail>().id
                val vm = viewModel(key = "detail_$id") { DetailViewModel(id) }
                val state by vm.uiState.collectAsState()
                LayarDetail(
                    state = state,
                    kembali = { nav.popBackStack() },
                    onUbahStatus = vm::ubahStatus,
                )
            }
            composable<RuteForm> {
                FormLaporanScreen(
                    selesai = { nav.popBackStack() },
                    vm = formVm,
                )
            }
            composable<RuteAsisten> {
                val vm = viewModel { AsistenViewModel(asisten) }
                AsistenScreen(
                    vm = vm,
                    onPakaiSaran = { saran, deskripsi ->
                        formVm.terapkanSaran(saran, deskripsi)
                        nav.navigate(RuteForm)
                    },
                    onIsiManual = { nav.navigate(RuteForm) },
                )
            }
            composable<RuteProfil> { Text("Profil") }
        }
    }
}
