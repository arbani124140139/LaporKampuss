package org.example.project

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.saveable.rememberSaveable
@Composable
fun FormLaporan() {
    var judul by rememberSaveable { mutableStateOf("") }
    Column {
        TextField(
            value = judul,
            onValueChange = { judul = it },
            label = { Text("Judul") }
        )
        Text("${judul.length} dari 40 karakter")
    }
}
@Composable
fun Gaya1() {
    var judul by remember { mutableStateOf("") }
    TextField(value = judul, onValueChange = { judul = it })
}

@Composable
fun Gaya2() {
    val judul = remember { mutableStateOf("") }
    TextField(value = judul.value, onValueChange = { judul.value = it })
}

@Composable
fun Gaya3() {
    val (judul, setJudul) = remember { mutableStateOf("") }
    TextField(value = judul, onValueChange = { setJudul(it) })
}