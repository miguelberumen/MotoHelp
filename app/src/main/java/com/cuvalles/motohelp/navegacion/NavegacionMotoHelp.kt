package com.cuvalles.motohelp.navegacion

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.Explore
import androidx.compose.material.icons.filled.Forum
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.cuvalles.motohelp.controladores.ControladorMotoHelp
import com.cuvalles.motohelp.interfaz.pantallas.PantallaComunidad
import com.cuvalles.motohelp.interfaz.pantallas.PantallaDetalleRefaccion
import com.cuvalles.motohelp.interfaz.pantallas.PantallaDetalleRuta
import com.cuvalles.motohelp.interfaz.pantallas.PantallaDetalleTaller
import com.cuvalles.motohelp.interfaz.pantallas.PantallaEmergencias
import com.cuvalles.motohelp.interfaz.pantallas.PantallaInicio
import com.cuvalles.motohelp.interfaz.pantallas.PantallaMiMotocicleta
import com.cuvalles.motohelp.interfaz.pantallas.PantallaPerfil
import com.cuvalles.motohelp.interfaz.pantallas.PantallaRefacciones
import com.cuvalles.motohelp.interfaz.pantallas.PantallaRutas
import com.cuvalles.motohelp.interfaz.pantallas.PantallaTalleres
import com.cuvalles.motohelp.interfaz.tema.BlancoTexto
import com.cuvalles.motohelp.interfaz.tema.GrisSuperficie
import com.cuvalles.motohelp.interfaz.tema.GrisTextoSecundario
import com.cuvalles.motohelp.interfaz.tema.NaranjaContenedor
import com.cuvalles.motohelp.interfaz.tema.NaranjaPrincipal

private data class ElementoBarraInferior(
    val titulo: String,
    val ruta: String,
    val icono: ImageVector
)

@Composable
fun NavegacionMotoHelp(
    controlador: ControladorMotoHelp = viewModel()
) {
    val navController = rememberNavController()
    val entradaActual by navController.currentBackStackEntryAsState()
    val rutaActual = entradaActual?.destination?.route

    val elementosInferiores = listOf(
        ElementoBarraInferior("Inicio", RutasNavegacion.INICIO, Icons.Default.Home),
        ElementoBarraInferior("Talleres", RutasNavegacion.TALLERES, Icons.Default.Build),
        ElementoBarraInferior("Rutas", RutasNavegacion.RUTAS, Icons.Default.Explore),
        ElementoBarraInferior("Comunidad", RutasNavegacion.COMUNIDAD, Icons.Default.Forum),
        ElementoBarraInferior("Perfil", RutasNavegacion.PERFIL, Icons.Default.Person)
    )

    val mostrarBarraInferior = elementosInferiores.any { it.ruta == rutaActual }

    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        bottomBar = {
            if (mostrarBarraInferior) {
                NavigationBar(
                    containerColor = GrisSuperficie,
                    tonalElevation = 8.dp
                ) {
                    elementosInferiores.forEach { elemento ->
                        val seleccionado = rutaActual == elemento.ruta
                        NavigationBarItem(
                            selected = seleccionado,
                            onClick = {
                                navController.navigate(elemento.ruta) {
                                    popUpTo(navController.graph.findStartDestination().id) {
                                        saveState = true
                                    }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            },
                            icon = {
                                Icon(
                                    imageVector = elemento.icono,
                                    contentDescription = elemento.titulo
                                )
                            },
                            label = {
                                Text(text = elemento.titulo)
                            },
                            colors = NavigationBarItemDefaults.colors(
                                selectedIconColor = NaranjaPrincipal,
                                selectedTextColor = BlancoTexto,
                                indicatorColor = NaranjaContenedor,
                                unselectedIconColor = GrisTextoSecundario,
                                unselectedTextColor = GrisTextoSecundario
                            )
                        )
                    }
                }
            }
        }
    ) { paddingInterno ->
        NavHost(
            navController = navController,
            startDestination = RutasNavegacion.INICIO,
            modifier = Modifier.padding(paddingInterno)
        ) {
            composable(RutasNavegacion.INICIO) {
                PantallaInicio(
                    controlador = controlador,
                    alIrAEmergencias = { navController.navigate(RutasNavegacion.EMERGENCIAS) },
                    alIrATalleres = { navController.navigate(RutasNavegacion.TALLERES) },
                    alIrARutas = { navController.navigate(RutasNavegacion.RUTAS) },
                    alIrARefacciones = { navController.navigate(RutasNavegacion.REFACCIONES) },
                    alIrAMiMotocicleta = { navController.navigate(RutasNavegacion.MI_MOTOCICLETA) }
                )
            }
            composable(RutasNavegacion.EMERGENCIAS) {
                PantallaEmergencias(
                    controlador = controlador,
                    alRegresar = { navController.popBackStack() }
                )
            }
            composable(RutasNavegacion.TALLERES) {
                PantallaTalleres(
                    controlador = controlador,
                    alAbrirDetalleTaller = { idTaller ->
                        navController.navigate(RutasNavegacion.crearRutaDetalleTaller(idTaller))
                    }
                )
            }
            composable(RutasNavegacion.DETALLE_TALLER) { entrada ->
                val idTaller = entrada.arguments?.getString("idTaller") ?: ""
                PantallaDetalleTaller(
                    idTaller = idTaller,
                    controlador = controlador,
                    alRegresar = { navController.popBackStack() }
                )
            }
            composable(RutasNavegacion.RUTAS) {
                PantallaRutas(
                    controlador = controlador,
                    alAbrirDetalleRuta = { idRuta ->
                        navController.navigate(RutasNavegacion.crearRutaDetalleRuta(idRuta))
                    }
                )
            }
            composable(RutasNavegacion.DETALLE_RUTA) { entrada ->
                val idRuta = entrada.arguments?.getString("idRuta") ?: ""
                PantallaDetalleRuta(
                    idRuta = idRuta,
                    controlador = controlador,
                    alRegresar = { navController.popBackStack() }
                )
            }
            composable(RutasNavegacion.REFACCIONES) {
                PantallaRefacciones(
                    controlador = controlador,
                    alAbrirDetalleRefaccion = { idRefaccion ->
                        navController.navigate(RutasNavegacion.crearRutaDetalleRefaccion(idRefaccion))
                    },
                    alRegresar = { navController.popBackStack() }
                )
            }
            composable(RutasNavegacion.DETALLE_REFACCION) { entrada ->
                val idRefaccion = entrada.arguments?.getString("idRefaccion") ?: ""
                PantallaDetalleRefaccion(
                    idRefaccion = idRefaccion,
                    controlador = controlador,
                    alRegresar = { navController.popBackStack() }
                )
            }
            composable(RutasNavegacion.COMUNIDAD) {
                PantallaComunidad(controlador = controlador)
            }
            composable(RutasNavegacion.MI_MOTOCICLETA) {
                PantallaMiMotocicleta(
                    controlador = controlador,
                    alRegresar = { navController.popBackStack() }
                )
            }
            composable(RutasNavegacion.PERFIL) {
                PantallaPerfil(
                    controlador = controlador,
                    alIrAMiMotocicleta = { navController.navigate(RutasNavegacion.MI_MOTOCICLETA) }
                )
            }
        }
    }
}