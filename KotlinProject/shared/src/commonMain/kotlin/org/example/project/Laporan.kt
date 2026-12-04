package org.example.project

data class Laporan(
    val id: Int,
    val judul: String,
    val lokasi: String,
    val deskripsi: String? = null
)