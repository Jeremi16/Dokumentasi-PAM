package com.example.myapplication.data.remote

import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.plugins.HttpTimeout
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.defaultRequest
import io.ktor.client.request.get
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.contentType
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json

// P6 Bagian 1 no. 4: arti kode status, termasuk cabang 3xx.
fun artiStatus(kode: Int): String = when (kode) {
    in 200..299 -> "Berhasil"
    in 300..399 -> "Dialihkan ke alamat lain"
    404 -> "Tidak ditemukan"
    in 400..499 -> "Permintaan salah dari aplikasi"
    in 500..599 -> "Server sedang bermasalah"
    else -> "Kode tidak dikenal"
}

// P6 Bagian 2 no. 3: satu HttpClient untuk seluruh aplikasi. Engine dipilih otomatis per platform.
fun buatClient(): HttpClient = HttpClient {
    expectSuccess = true   // 4xx/5xx dilempar sebagai exception
    install(ContentNegotiation) {
        json(Json {
            ignoreUnknownKeys = true   // Bagian 2 no. 4: coba ubah menjadi false
            isLenient = true
        })
    }
    install(HttpTimeout) { requestTimeoutMillis = 10_000 }
    defaultRequest { url("https://jsonplaceholder.typicode.com/") }
}

class ApiLaporan(private val client: HttpClient = buatClient()) {
    suspend fun semua(): List<LaporanDto> = client.get("posts").body()
    suspend fun satu(id: Int): LaporanDto = client.get("posts/$id").body()
    suspend fun kirim(baru: LaporanDto): LaporanDto = client.post("posts") {
        contentType(ContentType.Application.Json)
        setBody(baru)
    }.body()
}
