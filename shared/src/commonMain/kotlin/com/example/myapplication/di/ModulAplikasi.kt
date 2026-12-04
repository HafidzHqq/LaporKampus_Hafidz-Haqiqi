package com.example.myapplication.di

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
import com.example.myapplication.ui.AsistenViewModel
import com.example.myapplication.ui.DaftarViewModel
import com.example.myapplication.ui.DetailViewModel
import com.example.myapplication.ui.FormLaporanViewModel
import id.ac.itera.laporkampus.db.LaporKampusDb
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

fun buatDataModule(
    driverFactory: DriverFactory? = null,
    geminiApiKey: String = "",
) = module {
    single { buatClient(timeoutMillis = 15_000L) }
    single { LaporanApi(get()) }
    single<Sumber<Laporan>> { SumberLaporanJaringan(get()) }
    single<AsistenLaporan> {
        if (geminiApiKey.isNotBlank()) AsistenGemini(get(), geminiApiKey) else AsistenPalsu()
    }
    if (driverFactory != null) {
        single { LaporKampusDb(driverFactory.createDriver()) }
        single { get<LaporKampusDb>().drafQueries }
        single { SumberLaporanOffline(get(), get()) }
    }
}

val dataModule = buatDataModule()

val uiModule = module {
    viewModel { FormLaporanViewModel(get(), getOrNull()) }
    viewModel { AsistenViewModel(get()) }
    viewModel { DaftarViewModel(get()) }
    viewModel { (id: Int) -> DetailViewModel(id, get()) }
}
