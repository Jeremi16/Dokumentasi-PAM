package com.example.myapplication.daftar

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.myapplication.data.PenyimpananLaporan
import com.example.myapplication.model.Laporan
import com.example.myapplication.ui.LayarUtama

@Composable
fun LayarDaftar(onKlik: (Laporan) -> Unit, vm: DaftarViewModel = viewModel { DaftarViewModel() }) {
    val state by vm.uiState.collectAsStateWithLifecycle()
    when (val s = state) {
        DaftarUiState.Memuat -> Tengah { CircularProgressIndicator(); Text("Memuat laporan...") }
        is DaftarUiState.Gagal -> Tengah {
            Text(s.pesan)
            Button(onClick = vm::muat) { Text("Coba lagi") }
        }
        is DaftarUiState.Berhasil -> {
            // Daftar dibaca dari PenyimpananLaporan supaya laporan baru dari form ikut tampil.
            val daftar by PenyimpananLaporan.daftar.collectAsStateWithLifecycle()
            LayarUtama(daftar, onKlik = onKlik)
        }
        DaftarUiState.Kosong -> Tengah {
            Text("Belum ada laporan")
            Button(onClick = vm::muat) { Text("Muat ulang") }
        }
    }
}

@Composable
private fun Tengah(isi: @Composable () -> Unit) {
    Column(
        Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp, Alignment.CenterVertically),
        horizontalAlignment = Alignment.CenterHorizontally
    ) { isi() }
}
