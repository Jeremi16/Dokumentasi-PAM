package com.example.myapplication.model

// Bagian 1 no. 1: satu laporan kerusakan di LaporKampus.
// Hanya fotoUrl yang nullable, karena pelapor tidak selalu sempat memotret.
// id, judul, dan lokasi wajib ada, jadi tidak diberi tanda tanya.
data class Laporan(
    val id: Int,
    val judul: String,
    val lokasi: String,
    val fotoUrl: String?,
    val status: StatusLaporan = StatusLaporan.Baru,
    // Pertemuan 3: jam lapor (untuk BarisLokasi) dan urutan masuk (untuk sortedByDescending).
    val waktu: String = "08.00",
    val dibuat: Long = id.toLong()
)
