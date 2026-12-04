package com.example.myapplication.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.data.Sumber
import com.example.myapplication.model.Laporan
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.emitAll
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn

sealed class DetailUiState {
    data object Memuat : DetailUiState()
    data class Ada(val laporan: Laporan) : DetailUiState()
    data object TidakDitemukan : DetailUiState()
}

class DetailViewModel(id: Int, sumber: Sumber<Laporan>) : ViewModel() {
    val uiState: StateFlow<DetailUiState> = flow { emitAll(sumber.pantau(id)) }
        .map<Laporan, DetailUiState> { DetailUiState.Ada(it) }
        .catch { emit(DetailUiState.TidakDitemukan) }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = DetailUiState.Memuat,
        )
}
