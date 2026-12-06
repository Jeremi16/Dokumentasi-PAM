package com.example.myapplication.form

import androidx.lifecycle.ViewModel
import com.example.myapplication.data.PenyimpananLaporan
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

// Bagian 3 no. 1 dan 2
data class FormLaporanUiState(
    val judul: String = "",
    val lokasi: String = "",
    val deskripsi: String = "",
    val terkirim: Boolean = false
) {
    val galatJudul: String?
        get() = if (judul.isNotEmpty() && judul.trim().length < 3) "Judul minimal 3 huruf" else null
    val bisaKirim: Boolean
        get() = judul.trim().length >= 3 && lokasi.isNotBlank()
}

class FormLaporanViewModel(
    private val penyimpanan: PenyimpananLaporan = PenyimpananLaporan
) : ViewModel() {
    private val _uiState = MutableStateFlow(FormLaporanUiState())
    val uiState: StateFlow<FormLaporanUiState> = _uiState.asStateFlow()

    fun ubahJudul(v: String) = _uiState.update { it.copy(judul = v, terkirim = false) }
    fun ubahLokasi(v: String) = _uiState.update { it.copy(lokasi = v, terkirim = false) }
    fun ubahDeskripsi(v: String) = _uiState.update { it.copy(deskripsi = v, terkirim = false) }
    fun kosongkan() = _uiState.update { FormLaporanUiState() }

    fun kirim() {
        val s = _uiState.value
        if (!s.bisaKirim) return
        penyimpanan.tambah(s.judul.trim(), s.lokasi.trim())
        _uiState.value = FormLaporanUiState(terkirim = true)
    }

    // P5 Bagian 2 no. 1: dipanggil setelah layar bereaksi pada terkirim.
    fun terkirimDitangani() = _uiState.update { it.copy(terkirim = false) }
}
