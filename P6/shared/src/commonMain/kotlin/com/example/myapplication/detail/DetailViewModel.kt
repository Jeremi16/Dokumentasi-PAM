package com.example.myapplication.detail

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.data.PenyimpananLaporan
import com.example.myapplication.model.Laporan
import com.example.myapplication.model.StatusLaporan
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.stateIn

// P5 Bagian 3 no. 1: tiga keadaan layar detail.
sealed interface DetailUiState {
    data object Memuat : DetailUiState
    data class Ada(val laporan: Laporan) : DetailUiState
    data class TidakDitemukan(val id: Int) : DetailUiState
}

// Detail hanya menerima id, lalu memuat datanya sendiri dari PenyimpananLaporan.
class DetailViewModel(
    private val id: Int,
    private val penyimpanan: PenyimpananLaporan = PenyimpananLaporan
) : ViewModel() {
    val uiState: StateFlow<DetailUiState> = penyimpanan.cari(id)
        .map { if (it == null) DetailUiState.TidakDitemukan(id) else DetailUiState.Ada(it) }
        .onStart<DetailUiState> { emit(DetailUiState.Memuat) }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), DetailUiState.Memuat)

    fun ubahStatus(status: StatusLaporan) = penyimpanan.ubahStatus(id, status)
}
