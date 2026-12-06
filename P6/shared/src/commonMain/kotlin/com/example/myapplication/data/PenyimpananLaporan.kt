package com.example.myapplication.data

import com.example.myapplication.model.Laporan
import com.example.myapplication.ui.contohLaporan
import com.example.myapplication.model.StatusLaporan
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

// Bagian 3 no. 4: satu sumber data yang dipakai bersama oleh form dan layar daftar.
object PenyimpananLaporan {
    private val _daftar = MutableStateFlow(contohLaporan)
    val daftar: StateFlow<List<Laporan>> = _daftar.asStateFlow()

    // P6: isi daftar diganti dengan data dari server.
    fun ganti(baru: List<Laporan>) { _daftar.value = baru }

    fun tambah(judul: String, lokasi: String) {
        _daftar.update { lama ->
            val idBaru = (lama.maxOfOrNull { it.id } ?: 0) + 1
            listOf(Laporan(idBaru, judul, lokasi, null)) + lama
        }
    }

    // P5 Bagian 3: Detail memuat sendiri berdasarkan id.
    fun cari(id: Int): Flow<Laporan?> = _daftar.map { daftar -> daftar.find { it.id == id } }

    // P5 Bagian 3 no. 3: ubah status saat detail terbuka.
    fun ubahStatus(id: Int, status: StatusLaporan) {
        _daftar.update { daftar -> daftar.map { if (it.id == id) it.copy(status = status) else it } }
    }
}
