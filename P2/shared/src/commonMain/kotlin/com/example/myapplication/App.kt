package com.example.myapplication

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.dp
import androidx.compose.ui.tooling.preview.Preview
import kotlinx.coroutines.launch

private val daftarDemo: List<Pair<String, suspend ((String) -> Unit) -> Unit>> = listOf(
    "Bagian 1: model laporan" to { log -> demoBagian1(log) },
    "2.1 Bersamaan vs berurutan" to { log -> demoBersamaanBerurutan(log) },
    "2.2 async { }.await() satu baris" to { log -> demoAwaitSatuBaris(log) },
    "2.3 muatDetail (Dispatchers.IO)" to { log -> demoMuatDetail(log) },
    "3.1 collect dua kali" to { log -> demoCollectDuaKali(log) },
    "3.2 map lalu filter" to { log -> demoMapLaluFilter(log) },
    "3.3 SumberLaporanPalsu.pantau" to { log -> demoSumberPalsu(log) },
)

@Composable
@Preview
fun App() {
    MaterialTheme {
        val scope = rememberCoroutineScope()
        val keluaran = remember { mutableStateListOf<String>() }
        var sibuk by remember { mutableStateOf(false) }

        Column(
            modifier = Modifier
                .background(MaterialTheme.colorScheme.primaryContainer)
                .safeContentPadding()
                .fillMaxSize()
                .padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp),
        ) {
            Text("LaporKampus - Modul 2", style = MaterialTheme.typography.titleLarge)
            daftarDemo.forEach { (judul, demo) ->
                Button(
                    enabled = !sibuk,
                    modifier = Modifier.fillMaxWidth(),
                    onClick = {
                        keluaran.clear()
                        keluaran.add("== $judul ==")
                        sibuk = true
                        scope.launch {
                            demo { keluaran.add(it) }
                            sibuk = false
                        }
                    },
                ) { Text(judul) }
            }
            Spacer(Modifier.height(4.dp))
            LazyColumn {
                items(keluaran) { Text(it, fontFamily = FontFamily.Monospace) }
            }
        }
    }
}
