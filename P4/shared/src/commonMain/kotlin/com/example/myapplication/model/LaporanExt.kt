package com.example.myapplication.model

// Bagian 1 no. 1: extension function label() dan ringkas().
// Cabang Ditolak ditambahkan setelah compiler menolak when yang belum lengkap (Bagian 1 no. 2).
fun StatusLaporan.label(): String = when (this) {
    StatusLaporan.Baru -> "Menunggu petugas"
    is StatusLaporan.Diproses -> "Ditangani $petugas"
    is StatusLaporan.Selesai -> "Selesai: $catatan"
    is StatusLaporan.Ditolak -> "Ditolak: $alasan"
}

fun Laporan.ringkas(): String = "#$id $judul, $lokasi"

// Contoh when lain di modul (Langkah 2) yang juga harus diberi cabang Ditolak.
fun warna(s: StatusLaporan): String = when (s) {
    StatusLaporan.Baru -> "abu-abu"
    is StatusLaporan.Diproses -> "kuning"
    is StatusLaporan.Selesai -> "hijau"
    is StatusLaporan.Ditolak -> "merah"
}

// Bagian 1 no. 3: cek foto tanpa !!.
// fotoUrl?.isNotBlank() bernilai null kalau foto kosong, lalu ?: mengubahnya jadi false.
fun Laporan.adaFoto(): Boolean = fotoUrl?.isNotBlank() ?: false
