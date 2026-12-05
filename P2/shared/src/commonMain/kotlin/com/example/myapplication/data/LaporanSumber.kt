package com.example.myapplication.data

import com.example.myapplication.model.Laporan
import com.example.myapplication.model.StatusLaporan
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.withContext

// Server masih pura-pura: delay meniru waktu tunggu jaringan.
suspend fun ambilLaporan(id: Int): Laporan {
    delay(1000)
    return Laporan(id, "Proyektor mati", "GKU 1 R201", null)
}

// Bagian 2 no. 1: delay(800) diganti menjadi delay(1500).
suspend fun ambilRiwayat(id: Int): List<String> {
    delay(1500)
    return listOf("Dikirim 08.10", "Diterima 08.40")
}

// Bagian 2 no. 3: pindahkan pengambilan ke Dispatchers.IO.
// Di commonMain, Dispatchers.IO butuh import kotlinx.coroutines.IO.
suspend fun muatDetail(id: Int): Laporan =
    withContext(Dispatchers.IO) {
        ambilLaporan(id)
    }

// Langkah 8: Flow status yang berubah dari waktu ke waktu (dipakai Bagian 3).
fun pantauStatus(id: Int): Flow<StatusLaporan> = flow {
    emit(StatusLaporan.Baru)
    delay(1500)
    emit(StatusLaporan.Diproses("Pak Joko"))
    delay(2000)
    emit(StatusLaporan.Selesai("Lampu proyektor diganti"))
}
