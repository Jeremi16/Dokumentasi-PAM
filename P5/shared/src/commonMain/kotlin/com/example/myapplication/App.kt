package com.example.myapplication

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.example.myapplication.data.PenyimpananLaporan
import com.example.myapplication.detail.LayarDetail
import com.example.myapplication.form.FormLaporanScreen
import com.example.myapplication.nav.Rute
import com.example.myapplication.nav.pindahTab
import com.example.myapplication.ui.LayarUtama

// P5 Bagian 1 no. 2: when lama diganti NavHost.
// Bagian 2 no. 2-3: menu bawah tiga tab (Daftar, Statistik, Profil).
@Composable
@Preview
fun App() {
    MaterialTheme {
        val nav = rememberNavController()
        val entri by nav.currentBackStackEntryAsState()
        val tujuan = entri?.destination
        val tabs = listOf(Rute.Daftar to "Daftar", Rute.Statistik to "Statistik", Rute.Profil to "Profil")

        Scaffold(
            bottomBar = {
                NavigationBar {
                    tabs.forEach { (rute, label) ->
                        NavigationBarItem(
                            selected = tujuan?.hasRoute(rute::class) == true,
                            // Bagian 2 no. 2 versi polos: onClick = { nav.navigate(rute) }
                            onClick = { nav.pindahTab(rute) },
                            icon = { Text(label.take(1)) },
                            label = { Text(label) }
                        )
                    }
                }
            }
        ) { padding ->
            NavHost(nav, startDestination = Rute.Daftar, modifier = Modifier.padding(padding)) {
                composable<Rute.Daftar> {
                    val daftar by PenyimpananLaporan.daftar.collectAsStateWithLifecycle()
                    Box(Modifier.fillMaxSize()) {
                        LayarUtama(daftar) { nav.navigate(Rute.Detail(it.id)) }
                        ExtendedFloatingActionButton(
                            onClick = { nav.navigate(Rute.Form) },
                            modifier = Modifier.align(Alignment.BottomEnd).padding(16.dp)
                        ) { Text("Lapor") }
                    }
                }
                composable<Rute.Detail> { e ->
                    val id = e.toRoute<Rute.Detail>().id
                    LayarDetail(id, kembali = { nav.popBackStack() })
                }
                composable<Rute.Form> {
                    FormLaporanScreen(selesai = { nav.popBackStack() })
                }
                composable<Rute.Statistik> {
                    val daftar by PenyimpananLaporan.daftar.collectAsStateWithLifecycle()
                    Column(Modifier.padding(16.dp)) {
                        Text("Statistik", style = MaterialTheme.typography.headlineSmall)
                        Text("Total laporan: ${daftar.size}")
                    }
                }
                composable<Rute.Profil> {
                    // Bagian 2 no. 4: angka ini bertahan kalau restoreState = true.
                    var ketukan by rememberSaveable { mutableIntStateOf(0) }
                    Column(Modifier.padding(16.dp)) {
                        Text("Jeremi Pison Efrat Sianturi • 124140195 • RA")
                        Text("Ketukan: $ketukan")
                        androidx.compose.material3.Button(onClick = { ketukan++ }) { Text("Tambah") }
                    }
                }
            }
        }
    }
}
