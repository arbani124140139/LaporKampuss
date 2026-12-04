package org.example.project

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun DaftarLaporan(
    daftar: List<Laporan>,
    onPilih: (Laporan) -> Unit
) {
    LazyColumn {
        items(daftar, key = { it.id }) { laporan ->
            Column(
                Modifier
                    .fillMaxWidth()
                    .clickable { onPilih(laporan) }
                    .padding(16.dp)
            ) {
                Text(laporan.judul)
                Text(laporan.lokasi)
            }
        }
    }
}