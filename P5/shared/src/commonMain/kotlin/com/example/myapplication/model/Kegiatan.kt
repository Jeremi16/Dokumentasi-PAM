package com.example.myapplication.model

// Bagian 1 no. 4: entitas utama tema kelompok (Tema 16, Presensi Kegiatan Himpunan).
// Kolom nullable hanya yang memang boleh kosong:
//   deskripsi        -> boleh kosong, panitia kadang hanya mengisi nama kegiatan
//   kuotaPeserta     -> boleh kosong, artinya kegiatan terbuka tanpa batas peserta
//   posterUrl        -> boleh kosong, tidak semua kegiatan punya poster
// Kolom lain (id, nama, lokasi, tanggal, penyelenggara, status) wajib ada,
// karena kegiatan tanpa nama/lokasi/tanggal tidak bisa dipresensi.
data class Kegiatan(
    val id: Int,
    val nama: String,
    val lokasi: String,
    val tanggal: String,
    val penyelenggara: String,
    val deskripsi: String?,      // boleh kosong
    val kuotaPeserta: Int?,      // boleh kosong
    val posterUrl: String?,      // boleh kosong
    val status: StatusKegiatan = StatusKegiatan.Dijadwalkan
)

sealed class StatusKegiatan {
    data object Dijadwalkan : StatusKegiatan()
    data class Berlangsung(val jumlahHadir: Int) : StatusKegiatan()
    data class Selesai(val totalHadir: Int) : StatusKegiatan()
}
