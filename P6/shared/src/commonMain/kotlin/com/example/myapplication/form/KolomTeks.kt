package com.example.myapplication.form

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

// Bagian 2 no. 1: stateless. Nilai turun lewat `nilai`, event naik lewat `onUbah`.
@Composable
fun KolomTeks(
    label: String,
    nilai: String,
    onUbah: (String) -> Unit,
    modifier: Modifier = Modifier,
    galat: String? = null,
    satuBaris: Boolean = true
) {
    OutlinedTextField(
        value = nilai,
        onValueChange = onUbah,
        label = { Text(label) },
        isError = galat != null,
        supportingText = galat?.let { { Text(it) } },
        singleLine = satuBaris,
        modifier = modifier.fillMaxWidth()
    )
}

// Bagian 2 no. 1 dan 2: state disimpan di FormLaporan (pemilik), KolomTeks hanya menampilkan.
@Composable
fun FormLaporan() {
    var judul by rememberSaveable { mutableStateOf("") }
    var lokasi by rememberSaveable { mutableStateOf("") }
    var deskripsi by rememberSaveable { mutableStateOf("") }
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        KolomTeks("Judul", judul, { judul = it })
        KolomTeks("Lokasi", lokasi, { lokasi = it })
        KolomTeks("Deskripsi", deskripsi, { deskripsi = it }, satuBaris = false)
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            OutlinedButton(onClick = { judul = ""; lokasi = ""; deskripsi = "" }) { Text("Kosongkan") }
            Button(onClick = {}, enabled = judul.isNotBlank()) { Text("Kirim") }
        }
    }
}

// Bagian 2 no. 3: kesalahan umum. onUbah tidak menulis balik ke state,
// jadi kolom Judul tidak berubah walau diketik.
@Composable
fun FormLaporanSalah() {
    var judul by rememberSaveable { mutableStateOf("") }
    KolomTeks("Judul (salah)", judul, { println("diabaikan: $it") })
}
