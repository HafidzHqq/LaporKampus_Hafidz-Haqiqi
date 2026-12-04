package com.example.myapplication.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.ai.SaranLaporan
import com.example.myapplication.data.Sumber
import com.example.myapplication.data.SumberLaporanPalsu
import com.example.myapplication.data.pesanUntuk
import com.example.myapplication.model.Laporan
import id.ac.itera.laporkampus.db.DrafQueries
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

fun FormLaporanUiState.keLaporan() = Laporan(
    id = 0,
    judul = judul.trim(),
    lokasi = lokasi.trim(),
    fotoUrl = null,
)

@OptIn(FlowPreview::class)
class FormLaporanViewModel(
    private val sumber: Sumber<Laporan> = SumberLaporanPalsu(),
    private val q: DrafQueries? = null,
) : ViewModel() {
    private val _uiState = MutableStateFlow(FormLaporanUiState())
    val uiState: StateFlow<FormLaporanUiState> = _uiState.asStateFlow()

    init {
        q?.ambilDraf()?.executeAsOneOrNull()?.let { d ->
            _uiState.update { it.copy(judul = d.judul, lokasi = d.lokasi) }
        }
        if (q != null) {
            viewModelScope.launch {
                _uiState.debounce(500).collect {
                    q.simpanDraf(it.judul, it.lokasi)
                }
            }
        }
    }

    fun ubahJudul(teks: String) =
        _uiState.update { it.copy(judul = teks.take(40), pesan = null) }

    fun ubahLokasi(teks: String) =
        _uiState.update { it.copy(lokasi = teks, pesan = null) }

    fun ubahDeskripsi(teks: String) =
        _uiState.update { it.copy(deskripsi = teks, pesan = null) }

    fun ubahKategori(teks: String) =
        _uiState.update { it.copy(kategori = teks, pesan = null) }

    fun ubahUrgensi(teks: String) =
        _uiState.update { it.copy(urgensi = teks, pesan = null) }

    fun terapkanSaran(saran: SaranLaporan, deskripsi: String) {
        _uiState.update {
            it.copy(
                lokasi = if (saran.gedung == "Tidak disebut") it.lokasi else saran.gedung,
                deskripsi = deskripsi,
                kategori = saran.kategori,
                urgensi = saran.urgensi,
                pesan = null,
            )
        }
    }

    fun lampirkanFoto(data: ByteArray?) {
        if (data != null) _uiState.update { it.copy(foto = data) }
    }

    fun kosongkan() {
        q?.hapusDraf()
        _uiState.update { FormLaporanUiState() }
    }

    fun kirim() {
        val s = _uiState.value
        if (!s.bisaKirim) return
        viewModelScope.launch {
            _uiState.value = s.copy(sedangMengirim = true, pesan = null)
            _uiState.value = try {
                sumber.kirim(s.keLaporan())
                q?.hapusDraf()
                FormLaporanUiState(pesan = "Laporan terkirim")
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                s.copy(sedangMengirim = false, pesan = pesanUntuk(e))
            }
        }
    }
}
