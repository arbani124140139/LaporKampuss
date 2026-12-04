package org.example.project

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

object PenyimpananLaporan {
    private val contoh = listOf(
        Laporan(1, "AC mati", "GKU 2 R305"),
        Laporan(2, "Proyektor rusak", "Lab Komputer 1"),
        Laporan(3, "Keran bocor", "Toilet GKU 1")
    )

    private val _daftar = MutableStateFlow(contoh)
    val daftar: StateFlow<List<Laporan>> = _daftar.asStateFlow()

    fun tambah(judul: String, lokasi: String) = _daftar.update { lama ->
        lama + Laporan(lama.size + 1, judul, lokasi, null)
    }
}