package com.example.myapplication.form

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.data.SumberLaporanJaringan
import com.example.myapplication.data.PESAN_TERKIRIM
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class FormLaporanUiState(
    val judul: String = "",
    val lokasi: String = "",
    val deskripsi: String = "",
    val sedangKirim: Boolean = false,
    val pesan: String? = null,
    val terkirim: Boolean = false
) {
    val galatJudul: String?
        get() = if (judul.isNotEmpty() && judul.trim().length < 3) "Judul minimal 3 huruf" else null
    val bisaKirim: Boolean
        get() = judul.trim().length >= 3 && lokasi.isNotBlank()
}

class FormLaporanViewModel(
    private val sumber: SumberLaporanJaringan = SumberLaporanJaringan()
) : ViewModel() {
    private val _uiState = MutableStateFlow(FormLaporanUiState())
    val uiState: StateFlow<FormLaporanUiState> = _uiState.asStateFlow()

    fun ubahJudul(v: String) = _uiState.update { it.copy(judul = v, pesan = null) }
    fun ubahLokasi(v: String) = _uiState.update { it.copy(lokasi = v, pesan = null) }
    fun ubahDeskripsi(v: String) = _uiState.update { it.copy(deskripsi = v, pesan = null) }
    fun kosongkan() = _uiState.update { FormLaporanUiState() }

    // P6 Bagian 3 no. 3: kirim lewat jaringan. Form hanya kembali kalau pesannya "Laporan terkirim".
    fun kirim() {
        val s = _uiState.value
        if (!s.bisaKirim || s.sedangKirim) return
        _uiState.update { it.copy(sedangKirim = true, pesan = null) }
        viewModelScope.launch {
            val pesan = sumber.kirim(s.judul.trim(), s.lokasi.trim(), s.deskripsi.trim())
            _uiState.update {
                if (pesan == PESAN_TERKIRIM) FormLaporanUiState(pesan = pesan, terkirim = true)
                else it.copy(sedangKirim = false, pesan = pesan)
            }
        }
    }

    fun terkirimDitangani() = _uiState.update { it.copy(terkirim = false) }
}
