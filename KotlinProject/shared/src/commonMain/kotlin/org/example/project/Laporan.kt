package org.example.project

enum class StatusLaporan { BARU, DIPROSES, SELESAI }

data class Laporan(
    val id: Int,
    val judul: String,
    val lokasi: String,
    val deskripsi: String? = null,
    val status: StatusLaporan = StatusLaporan.BARU
)