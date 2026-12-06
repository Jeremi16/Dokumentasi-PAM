package com.example.myapplication.model

// Bagian 1 no. 1 dan 2: status laporan yang pilihannya terbatas.
// Ditolak(alasan) adalah status keempat yang ditambahkan di Bagian 1 no. 2.
sealed class StatusLaporan {
    data object Baru : StatusLaporan()
    data class Diproses(val petugas: String) : StatusLaporan()
    data class Selesai(val catatan: String) : StatusLaporan()
    data class Ditolak(val alasan: String) : StatusLaporan()
}
