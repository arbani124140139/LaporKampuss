package org.example.project

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

object PenyimpananLaporan {
    fun isi(baru: List<Laporan>) { _daftar.value = baru }
    private val contoh = listOf(
        Laporan(1, "AC mati", "GKU 2 R305"),
        Laporan(2, "Proyektor rusak", "Lab Komputer 1"),
        Laporan(3, "Keran bocor", "Toilet GKU 1"),
        Laporan(7, "Lampu mati", "GKU 1")
    )

    private val _daftar = MutableStateFlow(contoh)
    val daftar: StateFlow<List<Laporan>> = _daftar.asStateFlow()

    fun tambah(judul: String, lokasi: String) = _daftar.update { lama ->
        val idBaru = (lama.maxOfOrNull { it.id } ?: 0) + 1
        lama + Laporan(idBaru, judul, lokasi)
    }

    fun ubahStatus(id: Int) = _daftar.update { lama ->
        lama.map {
            if (it.id != id) it
            else it.copy(
                status = StatusLaporan.entries[(it.status.ordinal + 1) % StatusLaporan.entries.size]
            )
        }
    }
}