package com.example.myapplication

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.myapplication.data.PenyimpananLaporan
import com.example.myapplication.form.FormLaporanScreen
import com.example.myapplication.ui.LayarUtama

// Bagian 3 no. 4: form di atas, daftar di bawah, keduanya lewat PenyimpananLaporan.
@Composable
@Preview
fun App() {
    MaterialTheme {
        val daftar by PenyimpananLaporan.daftar.collectAsStateWithLifecycle()
        Column(Modifier.safeContentPadding().fillMaxSize()) {
            FormLaporanScreen()
            LayarUtama(daftar)
        }
    }
}
