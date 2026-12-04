package com.example.myapplication.di

import com.example.myapplication.ai.AsistenGagal
import com.example.myapplication.ai.AsistenLaporan
import com.example.myapplication.data.Sumber
import com.example.myapplication.data.SumberUji
import com.example.myapplication.model.Laporan
import com.example.myapplication.ui.AsistenUiState
import com.example.myapplication.ui.AsistenViewModel
import com.example.myapplication.ui.DetailViewModel
import com.example.myapplication.ui.FormLaporanViewModel
import org.koin.core.context.startKoin
import org.koin.core.context.stopKoin
import org.koin.core.parameter.parametersOf
import org.koin.dsl.module
import org.koin.test.KoinTest
import org.koin.test.get
import kotlin.test.AfterTest
import kotlin.test.BeforeTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNotNull

val modulUji = module {
    single<Sumber<Laporan>> { SumberUji() }
    single<AsistenLaporan> { AsistenGagal() }
}

class ModulAplikasiTest : KoinTest {
    @BeforeTest
    fun mulai() {
        startKoin { modules(uiModule, modulUji) }
    }

    @AfterTest
    fun selesai() = stopKoin()

    @Test
    fun formViewModelDirakitKoin() {
        val vm = get<FormLaporanViewModel>()
        assertFalse(vm.uiState.value.bisaKirim)
    }

    @Test
    fun asistenDanDetailViewModelDirakitKoin() {
        val asistenVm = get<AsistenViewModel>()
        val detailVm = get<DetailViewModel> { parametersOf(1) }
        assertEquals(AsistenUiState.Kosong, asistenVm.ui.value)
        assertNotNull(detailVm)
    }
}
