package com.example.myapplication.nav

import kotlinx.serialization.Serializable

// P5 Bagian 1 no. 2: lima rute LaporKampus. Rute tanpa argumen = object, rute berargumen = data class.
@Serializable
sealed interface Rute {
    @Serializable data object Daftar : Rute
    @Serializable data class Detail(val id: Int) : Rute
    @Serializable data object Form : Rute
    @Serializable data object Statistik : Rute
    @Serializable data object Profil : Rute
}
