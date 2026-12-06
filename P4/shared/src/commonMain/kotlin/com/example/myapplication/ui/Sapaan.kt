package com.example.myapplication.ui

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp

// Bagian 1 no. 1
@Composable
fun SapaanPelapor(nama: String, jumlahLaporan: Int) {
    Text(
        "Halo, $nama. Kamu punya $jumlahLaporan laporan aktif.",
        style = MaterialTheme.typography.titleMedium,
    )
}

// Bagian 1 no. 2: memanggil dari fungsi biasa ditolak compiler.
// fun sapaDariFungsiBiasa() { SapaanPelapor("Jeremi", 3) }
// Perbaikan: tandai pemanggilnya dengan @Composable.
@Composable
fun sapaDariComposable() = SapaanPelapor("Jeremi", 3)

// Bagian 1 no. 3
@Composable
fun TombolAksi(onKirim: () -> Unit, onDraf: () -> Unit, onBatal: () -> Unit) {
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        Button(onClick = onKirim) { Text("Kirim") }
        OutlinedButton(onClick = onDraf) { Text("Simpan Draf") }
        TextButton(onClick = onBatal) { Text("Batal") }
    }
}
