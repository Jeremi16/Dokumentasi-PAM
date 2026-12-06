package com.example.myapplication.data.remote

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

// P6 Bagian 2 no. 1: DTO mengikuti bentuk JSON dari https://jsonplaceholder.typicode.com/posts
// {"userId": 1, "id": 1, "title": "...", "body": "..."}
@Serializable
data class LaporanDto(
    val id: Int = 0,
    @SerialName("userId") val idPelapor: Int = 1,
    @SerialName("title") val judul: String,
    @SerialName("body") val isi: String
)
