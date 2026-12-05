package com.example.myapplication

import com.example.myapplication.data.SumberLaporanPalsu
import com.example.myapplication.data.ambilLaporan
import com.example.myapplication.data.ambilRiwayat
import com.example.myapplication.data.muatDetail
import com.example.myapplication.data.pantauStatus
import com.example.myapplication.model.Laporan
import com.example.myapplication.model.StatusLaporan
import com.example.myapplication.model.adaFoto
import com.example.myapplication.model.label
import com.example.myapplication.model.ringkas
import kotlinx.coroutines.async
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onEach
import kotlin.time.TimeSource

// Semua demo ditulis di commonMain supaya bisa dijalankan dari Android dan iOS (lewat App),
// juga dari unit test JVM. measureTimeMillis hanya ada di JVM, jadi di sini memakai TimeSource.
private suspend inline fun ukurSuspend(crossinline blok: suspend () -> Unit): Long {
    val mulai = TimeSource.Monotonic.markNow()
    blok()
    return mulai.elapsedNow().inWholeMilliseconds
}

fun demoBagian1(log: (String) -> Unit) {
    val a = Laporan(7, "Proyektor mati", "GKU 1 R201", null)
    val b = a.copy(status = StatusLaporan.Diproses("Pak Joko"))
    val c = a.copy(id = 8, fotoUrl = "https://contoh.id/foto8.jpg",
        status = StatusLaporan.Ditolak("Bukan wewenang sarpras"))
    log(a.ringkas())
    log("a == b: ${a == b}")
    log("a: ${a.status.label()}")
    log("b: ${b.status.label()}")
    log("c: ${c.status.label()}")
    log("a.adaFoto(): ${a.adaFoto()}  c.adaFoto(): ${c.adaFoto()}")
}

// Bagian 2 no. 1: ukur bersamaan vs berurutan.
suspend fun demoBersamaanBerurutan(log: (String) -> Unit) = coroutineScope {
    val bersamaan = ukurSuspend {
        val a = async { ambilLaporan(7) }
        val b = async { ambilRiwayat(7) }
        a.await(); b.await()
    }
    val berurutan = ukurSuspend {
        ambilLaporan(7)
        ambilRiwayat(7)
    }
    log("Bersamaan: $bersamaan ms")
    log("Berurutan: $berurutan ms")
}

// Bagian 2 no. 2: async { }.await() dalam satu baris.
suspend fun demoAwaitSatuBaris(log: (String) -> Unit) = coroutineScope {
    val waktu = ukurSuspend {
        val a = async { ambilLaporan(7) }.await()
        val b = async { ambilRiwayat(7) }.await()
        log("${a.judul} / $b")
    }
    log("async { }.await() satu baris: $waktu ms")
}

// Bagian 2 no. 3: muatDetail lewat Dispatchers.IO.
suspend fun demoMuatDetail(log: (String) -> Unit) {
    val waktu = ukurSuspend { log("muatDetail(7): ${muatDetail(7).ringkas()}") }
    log("muatDetail selesai dalam $waktu ms")
}

// Bagian 3 no. 1: collect dua kali berturut-turut.
suspend fun demoCollectDuaKali(log: (String) -> Unit) {
    val aliran = pantauStatus(7)
    val w1 = ukurSuspend { aliran.collect { log("[collect 1] ${it.label()}") } }
    log("collect pertama: $w1 ms")
    val w2 = ukurSuspend { aliran.collect { log("[collect 2] ${it.label()}") } }
    log("collect kedua: $w2 ms")
    log("total: ${w1 + w2} ms")
}

// Bagian 3 no. 2: filter ditaruh SETELAH map. Setelah map nilainya sudah String,
// jadi `it !is StatusLaporan.Baru` tidak bisa dipakai lagi. Perbaikannya: filter
// membandingkan String hasil label(), bukan tipe StatusLaporan.
suspend fun demoMapLaluFilter(log: (String) -> Unit) {
    val labelBaru = StatusLaporan.Baru.label()
    pantauStatus(7)
        .map { it.label() }
        .filter { it != labelBaru }
        .onEach { log("Log: $it") }
        .collect { log("Notifikasi: $it") }
}

// Bagian 3 no. 3: SumberLaporanPalsu.pantau memancarkan tiga status.
suspend fun demoSumberPalsu(log: (String) -> Unit) {
    SumberLaporanPalsu().pantau(7).collect { log("${it.ringkas()} -> ${it.status.label()}") }
}
