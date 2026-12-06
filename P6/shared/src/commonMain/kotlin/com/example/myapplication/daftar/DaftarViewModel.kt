package com.example.myapplication.daftar

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.data.SumberLaporanJaringan
import com.example.myapplication.data.pesanUntuk
import com.example.myapplication.model.Laporan
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

// P6 Bagian 3 no. 2 dan 4: tiga keadaan + keadaan keempat Kosong.
sealed interface DaftarUiState {
    data object Memuat : DaftarUiState
    data class Berhasil(val daftar: List<Laporan>) : DaftarUiState
    data class Gagal(val pesan: String) : DaftarUiState
    data object Kosong : DaftarUiState
}

class DaftarViewModel(
    private val sumber: SumberLaporanJaringan = SumberLaporanJaringan()
) : ViewModel() {
    private val _uiState = MutableStateFlow<DaftarUiState>(DaftarUiState.Memuat)
    val uiState: StateFlow<DaftarUiState> = _uiState.asStateFlow()

    init { muat() }

    fun muat() {
        _uiState.value = DaftarUiState.Memuat
        viewModelScope.launch {
            _uiState.value = sumber.muat().fold(
                onSuccess = { if (it.isEmpty()) DaftarUiState.Kosong else DaftarUiState.Berhasil(it) },
                onFailure = { DaftarUiState.Gagal(pesanUntuk(it)) }
            )
        }
    }
}
