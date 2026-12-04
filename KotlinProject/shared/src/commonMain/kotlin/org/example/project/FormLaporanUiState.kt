package org.example.project

data class FormLaporanUiState(
    val judul: String = "",
    val lokasi: String = "",
    val prioritas: Int = 3,
    val sedangMengirim: Boolean = false,
    val pesan: String? = null
) {
    val judulValid: Boolean
        get() = judul.trim().length >= 3

    val pesanGalat: String?
        get() = if (judul.isNotEmpty() && !judulValid) {
            "Judul minimal 3 huruf"
        } else null

    val bisaKirim: Boolean
        get() = judulValid &&
                lokasi.isNotBlank() && !sedangMengirim
}