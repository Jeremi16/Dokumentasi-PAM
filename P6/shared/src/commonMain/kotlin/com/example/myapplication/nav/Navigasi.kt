package com.example.myapplication.nav

import androidx.navigation.NavController
import androidx.navigation.NavGraph.Companion.findStartDestination

// P5 Bagian 2 no. 3: pindah tab tanpa menumpuk back stack.
fun NavController.pindahTab(rute: Rute) {
    navigate(rute) {
        popUpTo(graph.findStartDestination().id) { saveState = true }
        launchSingleTop = true
        restoreState = true
    }
}
