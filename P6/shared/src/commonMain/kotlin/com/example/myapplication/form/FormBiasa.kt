package com.example.myapplication.form

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue

// Bagian 1 no. 1: versi variabel biasa. Mengetik "AC" mencetak "A" lalu "C",
// tetapi kolom tetap kosong karena `judul` tidak memicu recomposition.
@Composable
fun FormLaporanBiasa() {
    var judul = ""
    OutlinedTextField(
        value = judul,
        onValueChange = { println(it); judul = it },
        label = { Text("Judul") }
    )
}

// Bagian 1 no. 2: mutableStateOf tanpa remember. Setiap recomposition membuat
// state baru berisi "", jadi huruf yang diketik langsung hilang lagi.
@Composable
fun FormLaporanTanpaRemember() {
    var judul by mutableStateOf("")
    OutlinedTextField(judul, { println(it); judul = it }, label = { Text("Judul") })
}

// Bagian 1 no. 2 dan 3: remember (hilang saat rotasi) dan rememberSaveable (tetap).
@Composable
fun FormLaporanRemember() {
    var judulRemember by remember { mutableStateOf("") }
    var judulSaveable by rememberSaveable { mutableStateOf("") }
    Column {
        OutlinedTextField(judulRemember, { judulRemember = it }, label = { Text("remember") })
        OutlinedTextField(judulSaveable, { judulSaveable = it }, label = { Text("rememberSaveable") })
    }
}

// Bagian 1 no. 4: state yang sama dengan tiga gaya penulisan.
@Composable
fun TigaGayaState() {
    // Gaya 1: objek MutableState, baca/tulis lewat .value
    val judul1 = remember { mutableStateOf("") }
    // Gaya 2: delegasi `by`, dibaca seperti variabel biasa
    var judul2 by remember { mutableStateOf("") }
    // Gaya 3: destrukturisasi menjadi nilai dan fungsi setter
    val (judul3, setJudul3) = remember { mutableStateOf("") }
    Column {
        OutlinedTextField(judul1.value, { judul1.value = it }, label = { Text(".value") })
        OutlinedTextField(judul2, { judul2 = it }, label = { Text("by") })
        OutlinedTextField(judul3, setJudul3, label = { Text("(nilai, setter)") })
    }
}
