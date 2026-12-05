package com.example.myapplication.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.myapplication.model.StatusLaporan
import com.example.myapplication.model.label

// Bagian 2 no. 1: ganti `susunan` untuk membandingkan tiga mode.
enum class Susunan { SpacedBy, SpaceBetween, Center }

@Composable
fun LayarDaftar(susunan: Susunan, modifier: Modifier = Modifier) {
    val arr = when (susunan) {
        Susunan.SpacedBy -> Arrangement.spacedBy(12.dp)
        Susunan.SpaceBetween -> Arrangement.SpaceBetween
        Susunan.Center -> Arrangement.Center
    }
    Column(modifier.fillMaxSize().padding(16.dp), verticalArrangement = arr) {
        listOf("Proyektor mati", "AC bocor", "Kursi patah").forEach {
            Text(it, Modifier.fillMaxWidth().background(Color(0xFFE3F2FD)).padding(12.dp))
        }
    }
}

// Bagian 2 no. 2
@Composable
fun BarisLokasi(lokasi: String, waktu: String) {
    Row(Modifier.fillMaxWidth()) {
        Text(lokasi, Modifier.weight(2f).background(Color(0xFFFFF3E0)),
            maxLines = 1, overflow = TextOverflow.Ellipsis)
        Text(waktu, Modifier.weight(1f).background(Color(0xFFE8F5E9)))
    }
}

// Bagian 2 no. 3
@Composable
fun LabelStatus(status: StatusLaporan, modifier: Modifier = Modifier) {
    val warna = when (status) {
        StatusLaporan.Baru -> Color(0xFF9E9E9E)
        is StatusLaporan.Diproses -> Color(0xFFFFB300)
        is StatusLaporan.Selesai -> Color(0xFF43A047)
        is StatusLaporan.Ditolak -> Color(0xFFE53935)
    }
    Text(status.label(), modifier.background(warna, RoundedCornerShape(8.dp))
        .padding(horizontal = 8.dp, vertical = 4.dp), color = Color.White)
}

@Composable
fun FotoLaporan(status: StatusLaporan, labelDulu: Boolean = false) {
    Box(Modifier.fillMaxWidth().height(140.dp)) {
        if (labelDulu) {
            LabelStatus(status, Modifier.align(Alignment.TopStart).padding(8.dp))
            Box(Modifier.fillMaxSize().background(Color(0xFF90A4AE)))   // tertimpa: label hilang
        } else {
            Box(Modifier.fillMaxSize().background(Color(0xFF90A4AE)))
            LabelStatus(status, Modifier.align(Alignment.TopStart).padding(8.dp))
        }
    }
}

// Bagian 2 no. 4
@Composable
fun BuktiPadding() {
    Text("Teks", Modifier.padding(16.dp).background(Color(0xFFFFCDD2)).padding(8.dp))
}
