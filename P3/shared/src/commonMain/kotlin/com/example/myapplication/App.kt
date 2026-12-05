package com.example.myapplication

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.myapplication.ui.LayarUtama
import com.example.myapplication.ui.SapaanPelapor
import com.example.myapplication.ui.TombolAksi
import com.example.myapplication.ui.contohLaporan

@Composable
@Preview
fun App() {
    MaterialTheme {
        var pesan by remember { mutableStateOf("") }
        Column(Modifier.safeContentPadding().fillMaxSize()) {
            Column(Modifier.padding(12.dp)) {
                SapaanPelapor("Jeremi", contohLaporan.size)
                TombolAksi({ pesan = "Kirim" }, { pesan = "Draf" }, { pesan = "Batal" })
                if (pesan.isNotEmpty()) Text("Ditekan: $pesan")
            }
            LayarUtama(contohLaporan) { pesan = "Buka #${it.id}" }
        }
    }
}
