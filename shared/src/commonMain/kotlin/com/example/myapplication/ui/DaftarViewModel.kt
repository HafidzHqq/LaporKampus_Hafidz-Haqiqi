package com.example.myapplication.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.data.SumberLaporanOffline
import com.example.myapplication.model.Laporan
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class DaftarViewModel(private val sumber: SumberLaporanOffline) : ViewModel() {
    val laporan: StateFlow<List<Laporan>> = sumber.pantauSemua()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    private val _pesan = MutableStateFlow<String?>(null)
    val pesan: StateFlow<String?> = _pesan.asStateFlow()

    init {
        segarkan()
    }

    fun segarkan() {
        viewModelScope.launch {
            _pesan.value = try {
                sumber.segarkan()
                null
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                "Offline. Menampilkan data terakhir."
            }
        }
    }
}
