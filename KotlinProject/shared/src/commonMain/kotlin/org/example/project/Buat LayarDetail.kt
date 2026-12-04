package org.example.project

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun LayarDetail(state: DetailUiState, kembali: () -> Unit, ubahStatus: () -> Unit) {
    Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        TextButton(onClick = kembali) { Text("Kembali") }
        when (state) {
            DetailUiState.Memuat -> CircularProgressIndicator()
            DetailUiState.TidakDitemukan -> Text("Laporan tidak ditemukan")
            is DetailUiState.Ada -> {
                Text(state.laporan.judul)
                Text(state.laporan.lokasi)
                Text("Status: ${state.laporan.status}")
                Button(onClick = ubahStatus) { Text("Ubah status") }

            }
        }
    }
}