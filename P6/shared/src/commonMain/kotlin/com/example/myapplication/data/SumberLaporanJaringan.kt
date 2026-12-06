package com.example.myapplication.data

import com.example.myapplication.data.remote.ApiLaporan
import com.example.myapplication.data.remote.LaporanDto
import com.example.myapplication.data.remote.artiStatus
import com.example.myapplication.model.Laporan
import io.ktor.client.plugins.HttpRequestTimeoutException
import io.ktor.client.plugins.ResponseException
import kotlinx.coroutines.CancellationException
import kotlinx.serialization.SerializationException

const val PESAN_TERKIRIM = "Laporan terkirim"

// P6 Bagian 3 no. 1: ubah exception teknis menjadi kalimat untuk pengguna.
fun pesanUntuk(e: Throwable): String = when (e) {
    is ResponseException -> "${e.response.status.value}: ${artiStatus(e.response.status.value)}"
    is HttpRequestTimeoutException -> "Server terlalu lama menjawab"
    is SerializationException -> "Data dari server tidak sesuai"
    else -> "Tidak ada koneksi internet"
}

// DTO (bentuk server) -> model aplikasi (bentuk layar).
fun LaporanDto.keLaporan(): Laporan = Laporan(
    id = id,
    judul = judul.replaceFirstChar { it.uppercase() },
    lokasi = "Gedung ${idPelapor}",
    fotoUrl = null
)

class SumberLaporanJaringan(
    private val api: ApiLaporan = ApiLaporan(),
    private val penyimpanan: PenyimpananLaporan = PenyimpananLaporan
) {
    suspend fun muat(): Result<List<Laporan>> = try {
        val daftar = api.semua().map { it.keLaporan() }
        penyimpanan.ganti(daftar)   // supaya layar Detail (P5) memakai data yang sama
        Result.success(daftar)
    } catch (e: CancellationException) {
        throw e
    } catch (e: Exception) {
        Result.failure(e)
    }

    suspend fun kirim(judul: String, lokasi: String, isi: String): String = try {
        val hasil = api.kirim(LaporanDto(judul = judul, isi = "$lokasi — $isi"))
        penyimpanan.tambah(judul, lokasi)
        if (hasil.id > 0) PESAN_TERKIRIM else "Server tidak mengembalikan id"
    } catch (e: CancellationException) {
        throw e
    } catch (e: Exception) {
        pesanUntuk(e)
    }
}
