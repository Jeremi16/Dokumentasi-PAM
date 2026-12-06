package com.example.myapplication.detail

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.myapplication.model.StatusLaporan
import com.example.myapplication.ui.LabelStatus

// P5 Bagian 3 no. 2: tiga keadaan ditampilkan dengan when.
@Composable
fun LayarDetail(id: Int, kembali: () -> Unit, vm: DetailViewModel = viewModel(key = "detail-$id") { DetailViewModel(id) }) {
    val state by vm.uiState.collectAsStateWithLifecycle()
    Column(
        Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        when (val s = state) {
            DetailUiState.Memuat -> CircularProgressIndicator()
            is DetailUiState.TidakDitemukan -> {
                Text("Laporan #${s.id} tidak ditemukan", style = MaterialTheme.typography.titleMedium)
                Button(onClick = kembali) { Text("Kembali") }
            }
            is DetailUiState.Ada -> {
                val l = s.laporan
                Text("#${l.id} ${l.judul}", style = MaterialTheme.typography.headlineSmall)
                Text("${l.lokasi} • ${l.waktu}")
                LabelStatus(l.status)
                // Bagian 3 no. 3: status diubah, layar ikut berubah karena StateFlow.
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedButton(onClick = { vm.ubahStatus(StatusLaporan.Diproses("Pak Joko")) }) { Text("Proses") }
                    Button(onClick = { vm.ubahStatus(StatusLaporan.Selesai("Sudah diperbaiki")) }) { Text("Selesai") }
                }
            }
        }
    }
}
