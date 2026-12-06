package com.example.myapplication.data

import com.example.myapplication.model.Laporan
import com.example.myapplication.ui.contohLaporan
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

// Bagian 3 no. 4: satu sumber data yang dipakai bersama oleh form dan layar daftar.
object PenyimpananLaporan {
    private val _daftar = MutableStateFlow(contohLaporan)
    val daftar: StateFlow<List<Laporan>> = _daftar.asStateFlow()

    fun tambah(judul: String, lokasi: String) {
        _daftar.update { lama ->
            val idBaru = (lama.maxOfOrNull { it.id } ?: 0) + 1
            listOf(Laporan(idBaru, judul, lokasi, null)) + lama
        }
    }
}
