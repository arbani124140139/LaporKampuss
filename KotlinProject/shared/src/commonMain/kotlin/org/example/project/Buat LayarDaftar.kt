package org.example.project

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier

@Composable
fun LayarDaftar(bukaDetail: (Int) -> Unit, bukaForm: () -> Unit) {
    val daftar by PenyimpananLaporan.daftar.collectAsState()
    Scaffold(
        floatingActionButton = {
            FloatingActionButton(onClick = bukaForm) {
                Text("+")
            }
        }
    ) { padding ->
        Box(Modifier.padding(padding)) {
            DaftarLaporan(daftar, onPilih = { bukaDetail(it.id) })
        }
    }
}