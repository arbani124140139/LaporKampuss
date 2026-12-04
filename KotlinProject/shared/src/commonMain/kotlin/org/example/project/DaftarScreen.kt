package org.example.project

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlin.coroutines.cancellation.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed interface DaftarUiState {
    data object Kosong : DaftarUiState
    data object Memuat : DaftarUiState
    data object Berhasil : DaftarUiState
    data class Gagal(val pesan: String) : DaftarUiState
}

class DaftarViewModel(private val sumber: Sumber<Laporan>) : ViewModel() {
    private val _uiState = MutableStateFlow<DaftarUiState>(DaftarUiState.Memuat)
    val uiState = _uiState.asStateFlow()

    init { muat() }

    fun muat() {
        viewModelScope.launch {
            _uiState.value = DaftarUiState.Memuat
            _uiState.value = try {
                val data = sumber.semua()
                PenyimpananLaporan.isi(data)
                if (data.isEmpty()) DaftarUiState.Kosong else DaftarUiState.Berhasil
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                DaftarUiState.Gagal(pesanUntuk(e))
            }
        }
    }
}

@Composable
fun DaftarScreen(vm: DaftarViewModel, bukaDetail: (Int) -> Unit, bukaForm: () -> Unit) {
    val state by vm.uiState.collectAsState()
    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        when (val s = state) {
            DaftarUiState.Memuat -> CircularProgressIndicator()
            DaftarUiState.Kosong -> Text("Belum ada laporan")
            DaftarUiState.Berhasil -> LayarDaftar(bukaDetail, bukaForm)
            is DaftarUiState.Gagal -> Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(s.pesan)
                Button(onClick = { vm.muat() }) { Text("Coba lagi") }
            }
        }
    }
}