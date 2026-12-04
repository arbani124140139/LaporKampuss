package org.example.project

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import androidx.navigation.NavController
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.compose.material3.Button
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.runtime.collectAsState
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.navArgument
@Composable
fun App() {
    MaterialTheme {
        val nav = rememberNavController()
        val entry by nav.currentBackStackEntryAsState()
        val tabs = listOf(
            "Beranda" to RuteBeranda,
            "Asisten" to RuteAsisten,
            "Profil" to RuteProfil
        )

        Scaffold(bottomBar = {
            NavigationBar {
                tabs.forEach { (label, rute) ->
                    NavigationBarItem(
                        selected = entry?.destination?.hasRoute(rute::class) == true,
                        onClick = { pindahTab(nav, rute) },
                        icon = { Text("•") },
                        label = { Text(label) }
                    )
                }
            }
        }) { padding ->
            NavHost(
                navController = nav,
                startDestination = RuteBeranda,
                modifier = Modifier.padding(padding)
            ) {
                composable<RuteBeranda> {
                    LayarDaftar(
                        bukaDetail = { id -> nav.navigate(RuteDetail(id)) },
                        bukaForm = { nav.navigate(RuteForm) }
                    )
                }
                composable<RuteDetail> { backStackEntry ->
                    val id = backStackEntry.toRoute<RuteDetail>().id
                    val vm = viewModel { DetailViewModel(id) }
                    val state by vm.uiState.collectAsState()
                    LayarDetail(
                        state,
                        kembali = { nav.popBackStack() },
                        ubahStatus = { PenyimpananLaporan.ubahStatus(id) }
                    )
                }

                composable<RuteForm> {
                    FormLaporanScreen(selesai = { nav.popBackStack() })
                }
                composable<RuteAsisten> { Text("Asisten AI, diisi di Modul 9") }
                composable<RuteProfil> {
                    var angka by rememberSaveable { mutableStateOf(0) }
                    Button(onClick = { angka++ }) { Text("Profil: $angka") }
                }
                composable(
                    "detail/{itemId}",
                    arguments = listOf(navArgument("itemId") { type = NavType.IntType })
                ) {
                    Text("Detail rute string")
                }
            }
        }
    }
}

fun pindahTab(nav: NavController, rute: Any) {
    nav.navigate(rute) {
        popUpTo(nav.graph.findStartDestination().id) {
            saveState = true
        }
        launchSingleTop = true
        restoreState = true
    }
}
