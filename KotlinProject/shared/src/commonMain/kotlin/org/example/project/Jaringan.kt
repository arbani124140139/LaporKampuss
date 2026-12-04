package org.example.project

import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.plugins.*
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.request.*
import io.ktor.http.ContentType
import io.ktor.http.contentType
import io.ktor.serialization.kotlinx.json.json
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.Flow
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json

@Serializable
data class LaporanDto(val id: Int, val title: String, val body: String)

@Serializable
data class LaporanBaruDto(val title: String, val body: String)

fun LaporanDto.keLaporan() = Laporan(id = id, judul = title, lokasi = body.lineSequence().first())

interface Sumber<T> {
    suspend fun semua(): List<T>
    suspend fun ambil(id: Int): T
    fun pantau(id: Int): Flow<T>
    suspend fun kirim(baru: T): T
}

class SumberLaporanJaringan : Sumber<Laporan> {
    private val url = "https://jsonplaceholder.typicode.com/posts"
    private val client = HttpClient {
        install(ContentNegotiation) { json(Json { ignoreUnknownKeys = true }) }
        install(HttpTimeout) { requestTimeoutMillis = 10_000 }
        expectSuccess = true
    }

    override suspend fun semua() = client.get(url).body<List<LaporanDto>>().map { it.keLaporan() }
    override suspend fun ambil(id: Int) = client.get("$url/$id").body<LaporanDto>().keLaporan()
    override fun pantau(id: Int) = flow { emit(ambil(id)) }
    override suspend fun kirim(baru: Laporan) = client.post(url) {
        contentType(ContentType.Application.Json)
        setBody(LaporanBaruDto(baru.judul, baru.lokasi))
    }.body<LaporanDto>().keLaporan()
}

fun pesanUntuk(e: Throwable): String = when (e) {
    is HttpRequestTimeoutException -> "Server terlalu lama menjawab. Coba lagi."
    is ClientRequestException ->
        if (e.response.status.value == 404) "Laporan tidak ditemukan."
        else "Permintaan ditolak server."
    is ServerResponseException -> "Server sedang bermasalah. Coba lagi nanti."
    else -> "Tidak bisa terhubung. Periksa internet."
}