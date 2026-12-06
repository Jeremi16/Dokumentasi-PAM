package com.example.myapplication.form

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel

// Bagian 3 no. 1: Screen membaca uiState dan meneruskan event ke ViewModel.
@Composable
fun FormLaporanScreen(
    selesai: () -> Unit = {},
    vm: FormLaporanViewModel = viewModel { FormLaporanViewModel() }
) {
    val state by vm.uiState.collectAsStateWithLifecycle()
    // P5 Bagian 2 no. 1: setelah terkirim, beri tahu pemanggil (NavHost) satu kali saja.
    LaunchedEffect(state.terkirim) {
        if (state.terkirim) {
            vm.terkirimDitangani()
            selesai()
        }
    }
    FormLaporanIsi(state, vm::ubahJudul, vm::ubahLokasi, vm::ubahDeskripsi, vm::kosongkan, vm::kirim)
}

@Composable
fun FormLaporanIsi(
    state: FormLaporanUiState,
    onJudul: (String) -> Unit,
    onLokasi: (String) -> Unit,
    onDeskripsi: (String) -> Unit,
    onKosongkan: () -> Unit,
    onKirim: () -> Unit
) {
    Column(Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        KolomTeks("Judul", state.judul, onJudul, galat = state.galatJudul)
        KolomTeks("Lokasi", state.lokasi, onLokasi)
        KolomTeks("Deskripsi", state.deskripsi, onDeskripsi, satuBaris = false)
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            OutlinedButton(onClick = onKosongkan) { Text("Kosongkan") }
            Button(onClick = onKirim, enabled = state.bisaKirim && !state.sedangKirim) { Text("Kirim") }
        }
        if (state.sedangKirim) Text("Mengirim...")
        state.pesan?.let { Text(it) }
    }
}
