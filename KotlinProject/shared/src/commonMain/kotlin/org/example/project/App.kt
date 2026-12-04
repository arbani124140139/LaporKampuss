package org.example.project

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import org.jetbrains.compose.resources.painterResource
import androidx.navigation.compose.NavHost
import kotlinx.serialization.Serializable
import kotlinproject.shared.generated.resources.Res
import kotlinproject.shared.generated.resources.compose_multiplatform
import androidx.compose.foundation.layout.safeContentPadding
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute

@Composable
fun App() {
    MaterialTheme {
        val nav = rememberNavController()
        NavHost(
            navController = nav,
            startDestination = RuteBeranda,
            modifier = Modifier.safeContentPadding()
        ) {
            composable<RuteBeranda> {
                LayarDaftar(
                    bukaDetail = { id -> nav.navigate(RuteDetail(id)) },
                    bukaForm = { nav.navigate(RuteForm) }
                )
            }
            composable<RuteDetail> { entry ->
                val rute: RuteDetail = entry.toRoute()
                LayarDetail(id = rute.id, kembali = { nav.popBackStack() })
            }
            composable<RuteForm> {
                FormLaporanScreen(selesai = { nav.popBackStack() })
            }
            composable<RuteAsisten> { Text("Asisten AI, diisi di Modul 9") }
            composable<RuteProfil> { Text("Profil") }
        }
    }
}