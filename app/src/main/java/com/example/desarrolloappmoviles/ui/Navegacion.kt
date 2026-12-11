package com.example.desarrolloappmoviles.ui

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.navArgument
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.desarrolloappmoviles.viewmodel.IncidenciaViewModel
import com.example.desarrolloappmoviles.viewmodel.LoginViewModel
import com.example.desarrolloappmoviles.viewmodel.RegistroViewModel

@Composable
fun Navegacion(
    loginViewModel: LoginViewModel,
    registroViewModel: RegistroViewModel,
    incidenciaViewModel: IncidenciaViewModel,
    modifier: Modifier = Modifier
) {
    if (loginViewModel.restaurandoSesion) {
        Box(modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            CircularProgressIndicator()
        }
        return
    }

    if (loginViewModel.errorSesion.isNotEmpty()) {
        AlertDialog(
            onDismissRequest = { loginViewModel.errorSesion = "" },
            title = { Text("Sesión") },
            text = { Text(loginViewModel.errorSesion) },
            confirmButton = {
                TextButton(onClick = { loginViewModel.errorSesion = "" }) {
                    Text("Aceptar")
                }
            }
        )
    }

    val pantallaInicial = remember {
        if (loginViewModel.loginExitoso) "inicio" else "login"
    }
    val navController = rememberNavController()
    val entrada by navController.currentBackStackEntryAsState()
    val rutaActual = entrada?.destination?.route

    fun volverAlLogin() {
        incidenciaViewModel.limpiarFormulario()
        incidenciaViewModel.correoUsuarioActual = ""
        navController.navigate("login") {
            popUpTo(navController.graph.id) { inclusive = true }
            launchSingleTop = true
        }
    }

    LaunchedEffect(rutaActual, loginViewModel.loginExitoso) {
        if (loginViewModel.loginExitoso) {
            incidenciaViewModel.correoUsuarioActual =
                loginViewModel.correo.trim().lowercase()
        } else if (
            rutaActual != null &&
            rutaActual != "login" &&
            rutaActual != "registro"
        ) {
            volverAlLogin()
        }
    }

    Column(modifier.fillMaxSize()) {
        NavHost(
            navController = navController,
            startDestination = pantallaInicial,
            modifier = Modifier.weight(1f).fillMaxWidth()
        ) {
            composable("login") {
                LoginScreen(
                    viewModel = loginViewModel,
                    abrirRegistro = { navController.navigate("registro") },
                    abrirInicio = {
                        incidenciaViewModel.correoUsuarioActual =
                            loginViewModel.correo.trim().lowercase()
                        loginViewModel.contrasena = ""
                        incidenciaViewModel.cargarIncidencias()
                        navController.navigate("inicio") {
                            popUpTo("login") { inclusive = true }
                        }
                    }
                )
            }

            composable("registro") {
                RegistroScreen(
                    viewModel = registroViewModel,
                    volverLogin = { navController.popBackStack() }
                )
            }

            composable("inicio") {
                InicioScreen(
                    nombreUsuario = loginViewModel.nombreUsuario,
                    abrirNuevaIncidencia = { navController.navigate("nueva") },
                    verIncidencias = { navController.navigate("incidencias") },
                )
            }

            composable("nueva") {
                NuevaIncidenciaScreen(
                    viewModel = incidenciaViewModel,
                    volverInicio = { navController.popBackStack() }
                )
            }

            composable("incidencias") {
                MisIncidenciasScreen(
                    viewModel = incidenciaViewModel,
                    crearReporte = { navController.navigate("nueva") },
                    abrirDetalle = {
                        incidenciaViewModel.errorGestion = ""
                        navController.navigate("detalle/${it.id}")
                    }
                )
            }

            composable(
                "detalle/{id}",
                arguments = listOf(navArgument("id") { type = NavType.LongType })
            ) { pantalla ->
                val idIncidencia = pantalla.arguments?.getLong("id") ?: 0L
                LaunchedEffect(idIncidencia) {
                    incidenciaViewModel.cargarIncidencia(idIncidencia)
                }
                DetalleIncidenciaScreen(
                    incidenciaId = idIncidencia,
                    viewModel = incidenciaViewModel,
                    volver = { navController.popBackStack() }
                )
            }

            composable("perfil") {
                MiPerfilScreen(
                    nombreUsuario = loginViewModel.nombreUsuario,
                    cerrarSesion = { loginViewModel.cerrarSesion() }
                )
            }
        }

        if (rutaActual in setOf("inicio", "incidencias", "perfil")) {
            NavigationBar(containerColor = MaterialTheme.colorScheme.surface) {
                NavigationBarItem(
                    selected = rutaActual == "inicio",
                    onClick = {
                        if (rutaActual != "inicio") {
                            navController.navigate("inicio") {
                                popUpTo("inicio") { saveState = true }
                                launchSingleTop = true
                                restoreState = true
                            }
                        }
                    },
                    icon = {
                        androidx.compose.material3.Icon(
                            Icons.Filled.Home,
                            contentDescription = "Inicio"
                        )
                    },
                    label = { Text("Inicio") }
                )

                NavigationBarItem(
                    selected = rutaActual == "incidencias",
                    onClick = {
                        if (rutaActual != "incidencias") {
                            navController.navigate("incidencias") {
                                popUpTo("inicio") { saveState = true }
                                launchSingleTop = true
                                restoreState = true
                            }
                        }
                    },
                    icon = {
                        androidx.compose.material3.Icon(
                            Icons.AutoMirrored.Filled.List,
                            contentDescription = "Reportes"
                        )
                    },
                    label = { Text("Reportes") }
                )

                NavigationBarItem(
                    selected = rutaActual == "perfil",
                    onClick = {
                        if (rutaActual != "perfil") {
                            navController.navigate("perfil") {
                                popUpTo("inicio") { saveState = true }
                                launchSingleTop = true
                                restoreState = true
                            }
                        }
                    },
                    icon = {
                        androidx.compose.material3.Icon(
                            Icons.Filled.AccountCircle,
                            contentDescription = "Perfil"
                        )
                    },
                    label = { Text("Perfil") }
                )
            }
        }
    }
}