package com.example.myapplication.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.myapplication.model.Laporan
import com.example.myapplication.model.StatusLaporan

// Bagian 3 no. 1
@Composable
fun KartuLaporan(laporan: Laporan, ringkas: Boolean = false, onKlik: () -> Unit = {}) {
    Card(Modifier.fillMaxWidth().padding(vertical = 4.dp).clickable(onClick = onKlik)) {
        Column(Modifier.padding(12.dp)) {
            Text(laporan.judul, style = MaterialTheme.typography.titleMedium)
            if (!ringkas) BarisLokasi(laporan.lokasi, laporan.waktu)
            LabelStatus(laporan.status, Modifier.padding(top = 6.dp))
        }
    }
}

val contohLaporan = listOf(
    Laporan(1, "Proyektor mati", "GKU 1 R201", null, StatusLaporan.Baru, "07.45", 1),
    Laporan(2, "AC bocor", "Labtek 3", null, StatusLaporan.Diproses("Pak Joko"), "09.10", 2),
    Laporan(3, "Lampu putus", "Perpustakaan", null, StatusLaporan.Selesai("Diganti"), "10.00", 3),
    Laporan(4, "Kursi patah", "GKU 2 R305", null, StatusLaporan.Baru, "11.20", 4),
)

// Bagian 3 no. 3
val laporan200 = List(200) { Laporan(it + 1, "Laporan ke-${it + 1}", "Gedung ${it % 10}", null, dibuat = it.toLong()) }

// Bagian 3 no. 2
fun belumSelesaiTerbaru(daftar: List<Laporan>) =
    daftar.filter { it.status !is StatusLaporan.Selesai }.sortedByDescending { it.dibuat }

@Composable
fun LayarUtama(daftar: List<Laporan>, pakaiLazy: Boolean = true, onKlik: (Laporan) -> Unit = {}) {
    val tampil = belumSelesaiTerbaru(daftar)
    if (pakaiLazy) {
        LazyColumn(Modifier.padding(horizontal = 12.dp)) {
            items(tampil, key = { it.id }) { KartuLaporan(it) { onKlik(it) } }
        }
    } else {
        Column(Modifier.padding(horizontal = 12.dp).verticalScroll(rememberScrollState())) {
            tampil.forEach { KartuLaporan(it) { onKlik(it) } }
        }
    }
}

// Bagian 3 no. 4
fun ulangi(kali: Int, aksi: (Int) -> Unit) {
    var i = 0
    while (i < kali) { aksi(i); i++ }
}
