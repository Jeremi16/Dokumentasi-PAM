package com.example.myapplication

import kotlinx.coroutines.runBlocking
import kotlin.system.measureTimeMillis
import kotlin.test.Test

// Dijalankan di JVM dengan waktu nyata (runBlocking, bukan runTest),
// supaya angka milidetik yang tercetak sama dengan yang diukur di modul.
class DemoTest {
    private fun cetak(s: String) = println(s)

    @Test fun bagian1() = demoBagian1(::cetak)

    @Test fun bagian2_1() = runBlocking { demoBersamaanBerurutan(::cetak) }

    @Test fun bagian2_2() = runBlocking { demoAwaitSatuBaris(::cetak) }

    @Test fun bagian2_3() = runBlocking { demoMuatDetail(::cetak) }

    @Test fun bagian3_1() = runBlocking { demoCollectDuaKali(::cetak) }

    @Test fun bagian3_2() = runBlocking { demoMapLaluFilter(::cetak) }

    @Test fun bagian3_3() = runBlocking {
        val w = measureTimeMillis { demoSumberPalsu(::cetak) }
        println("pantau selesai dalam $w ms")
    }
}
