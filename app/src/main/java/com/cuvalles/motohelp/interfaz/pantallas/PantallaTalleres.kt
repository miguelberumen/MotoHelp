package com.cuvalles.motohelp.interfaz.pantallas

import android.content.Intent
import android.net.Uri
import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccessTime
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Map
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.cuvalles.motohelp.controladores.ControladorMotoHelp
import com.cuvalles.motohelp.interfaz.componentes.BarraBusquedaMotoHelp
import com.cuvalles.motohelp.interfaz.componentes.BarraSuperiorMotoHelp
import com.cuvalles.motohelp.interfaz.componentes.BotonNaranja
import com.cuvalles.motohelp.interfaz.componentes.BotonSecundario
import com.cuvalles.motohelp.interfaz.componentes.EncabezadoSeccion
import com.cuvalles.motohelp.interfaz.componentes.FilaFiltrosMotoHelp
import com.cuvalles.motohelp.interfaz.componentes.IconoCircularNaranja
import com.cuvalles.motohelp.interfaz.componentes.TarjetaMotoHelp
import com.cuvalles.motohelp.interfaz.tema.AmarilloAlerta
import com.cuvalles.motohelp.interfaz.tema.BlancoTexto
import com.cuvalles.motohelp.interfaz.tema.GrisTextoSecundario
import com.cuvalles.motohelp.interfaz.tema.NaranjaContenedor
import com.cuvalles.motohelp.interfaz.tema.NaranjaPrincipal
import com.cuvalles.motohelp.interfaz.tema.NaranjaSuave
import com.cuvalles.motohelp.interfaz.tema.RojoEmergencia
import com.cuvalles.motohelp.modelo.ModeloTaller

@Composable
fun PantallaTalleres(
    controlador: ControladorMotoHelp,
    alAbrirDetalleTaller: (String) -> Unit
) {
    val contexto = LocalContext.current
    val favoritos by controlador.idsTalleresFavoritos.collectAsState()
    var textoBusqueda by remember { mutableStateOf("") }
    var filtroSeleccionado by remember { mutableStateOf("Todos") }

    val opcionesFiltro = listOf(
        "Todos",
        "Favoritos",
        "Mecánica General",
        "Sistema Eléctrico",
        "Llantas y Frenos",
        "Suspensiones"
    )

    val talleresFiltrados = controlador.talleres.filter { taller ->
        val coincideTexto = textoBusqueda.isBlank() ||
                taller.nombre.contains(textoBusqueda, ignoreCase = true) ||
                taller.direccion.contains(textoBusqueda, ignoreCase = true) ||
                taller.servicios.any { it.contains(textoBusqueda, ignoreCase = true) }

        val coincideFiltro = when (filtroSeleccionado) {
            "Todos" -> true
            "Favoritos" -> favoritos.contains(taller.id)
            else -> taller.especialidad == filtroSeleccionado
        }

        coincideTexto && coincideFiltro
    }

    Scaffold(
        topBar = {
            BarraSuperiorMotoHelp(titulo = "Talleres Especializados")
        },
        containerColor = MaterialTheme.colorScheme.background
    ) { paddingInterno ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingInterno)
                .background(MaterialTheme.colorScheme.background),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                BarraBusquedaMotoHelp(
                    textoBusqueda = textoBusqueda,
                    alCambiarTexto = { textoBusqueda = it },
                    marcador = "Buscar taller, servicio o colonia..."
                )
                Spacer(modifier = Modifier.height(8.dp))
                FilaFiltrosMotoHelp(
                    opciones = opcionesFiltro,
                    opcionSeleccionada = filtroSeleccionado,
                    alSeleccionar = { filtroSeleccionado = it }
                )
            }

            if (talleresFiltrados.isEmpty()) {
                item {
                    TarjetaMotoHelp {
                        Text(
                            text = "No se encontraron talleres con ese criterio de búsqueda.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = GrisTextoSecundario
                        )
                    }
                }
            } else {
                items(talleresFiltrados) { taller ->
                    val esFavorito = favoritos.contains(taller.id)
                    TarjetaTallerItem(
                        taller = taller,
                        esFavorito = esFavorito,
                        alAlternarFavorito = {
                            controlador.alternarFavorito("taller", taller.id, esFavorito)
                            val mensaje = if (esFavorito) "Eliminado de favoritos" else "Taller guardado en favoritos"
                            Toast.makeText(contexto, mensaje, Toast.LENGTH_SHORT).show()
                        },
                        alHacerClic = { alAbrirDetalleTaller(taller.id) }
                    )
                }
            }
        }
    }
}

@Composable
private fun TarjetaTallerItem(
    taller: ModeloTaller,
    esFavorito: Boolean,
    alAlternarFavorito: () -> Unit,
    alHacerClic: () -> Unit
) {
    TarjetaMotoHelp(alHacerClic = alHacerClic) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconoCircularNaranja(icono = Icons.Default.Build)
            Spacer(modifier = Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = taller.nombre,
                    style = MaterialTheme.typography.titleMedium,
                    color = BlancoTexto
                )
                Text(
                    text = taller.especialidad,
                    style = MaterialTheme.typography.bodyMedium,
                    color = NaranjaSuave
                )
            }
            IconButton(onClick = alAlternarFavorito) {
                Icon(
                    imageVector = if (esFavorito) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                    contentDescription = "Favorito",
                    tint = if (esFavorito) RojoEmergencia else GrisTextoSecundario
                )
            }
        }

        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = taller.descripcion,
            style = MaterialTheme.typography.bodyMedium,
            color = GrisTextoSecundario,
            maxLines = 2
        )

        Spacer(modifier = Modifier.height(10.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Default.Star,
                    contentDescription = null,
                    tint = AmarilloAlerta,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                    text = "${taller.calificacion}",
                    style = MaterialTheme.typography.labelLarge,
                    color = BlancoTexto
                )
            }
            Text(
                text = taller.horario,
                style = MaterialTheme.typography.labelMedium,
                color = GrisTextoSecundario
            )
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun PantallaDetalleTaller(
    idTaller: String,
    controlador: ControladorMotoHelp,
    alRegresar: () -> Unit
) {
    val contexto = LocalContext.current
    val favoritos by controlador.idsTalleresFavoritos.collectAsState()
    val taller = controlador.talleres.find { it.id == idTaller }

    if (taller == null) {
        Scaffold(
            topBar = {
                BarraSuperiorMotoHelp(
                    titulo = "Detalle del Taller",
                    mostrarRegresar = true,
                    alRegresar = alRegresar
                )
            }
        ) { padding ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding),
                contentAlignment = Alignment.Center
            ) {
                Text(text = "Taller no encontrado", color = GrisTextoSecundario)
            }
        }
        return
    }

    val esFavorito = favoritos.contains(taller.id)

    Scaffold(
        topBar = {
            BarraSuperiorMotoHelp(
                titulo = "Detalle del Taller",
                mostrarRegresar = true,
                alRegresar = alRegresar,
                accionDerecha = {
                    IconButton(
                        onClick = {
                            controlador.alternarFavorito("taller", taller.id, esFavorito)
                            val mensaje = if (esFavorito) "Eliminado de favoritos" else "Guardado en favoritos"
                            Toast.makeText(contexto, mensaje, Toast.LENGTH_SHORT).show()
                        }
                    ) {
                        Icon(
                            imageVector = if (esFavorito) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                            contentDescription = "Favorito",
                            tint = if (esFavorito) RojoEmergencia else BlancoTexto
                        )
                    }
                }
            )
        },
        containerColor = MaterialTheme.colorScheme.background
    ) { paddingInterno ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingInterno)
                .background(MaterialTheme.colorScheme.background),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                TarjetaMotoHelp {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        IconoCircularNaranja(icono = Icons.Default.Build)
                        Spacer(modifier = Modifier.width(12.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = taller.nombre,
                                style = MaterialTheme.typography.headlineMedium,
                                color = BlancoTexto
                            )
                            Text(
                                text = "${taller.especialidad} • ★ ${taller.calificacion}",
                                style = MaterialTheme.typography.titleMedium,
                                color = NaranjaPrincipal
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = taller.descripcion,
                        style = MaterialTheme.typography.bodyLarge,
                        color = BlancoTexto
                    )

                    Spacer(modifier = Modifier.height(14.dp))
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Default.LocationOn,
                            contentDescription = null,
                            tint = NaranjaPrincipal,
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = taller.direccion,
                            style = MaterialTheme.typography.bodyMedium,
                            color = BlancoTexto
                        )
                    }

                    Spacer(modifier = Modifier.height(8.dp))
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Default.AccessTime,
                            contentDescription = null,
                            tint = NaranjaPrincipal,
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = taller.horario,
                            style = MaterialTheme.typography.bodyMedium,
                            color = BlancoTexto
                        )
                    }

                    Spacer(modifier = Modifier.height(8.dp))
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Default.Call,
                            contentDescription = null,
                            tint = NaranjaPrincipal,
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "Tel: ${taller.telefono}",
                            style = MaterialTheme.typography.bodyMedium,
                            color = BlancoTexto
                        )
                    }
                }
            }

            item {
                TarjetaMotoHelp {
                    EncabezadoSeccion(
                        titulo = "Servicios disponibles",
                        subtitulo = "Atención especializada para tu motocicleta"
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        taller.servicios.forEach { servicio ->
                            Box(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(10.dp))
                                    .background(NaranjaContenedor)
                                    .padding(horizontal = 12.dp, vertical = 6.dp)
                            ) {
                                Text(
                                    text = servicio,
                                    style = MaterialTheme.typography.labelMedium,
                                    fontWeight = FontWeight.SemiBold,
                                    color = NaranjaSuave
                                )
                            }
                        }
                    }
                }
            }

            item {
                BotonNaranja(
                    texto = "LLAMAR AL TALLER",
                    icono = Icons.Default.Call,
                    modifier = Modifier.fillMaxWidth(),
                    alHacerClic = {
                        val intentLlamada = Intent(Intent.ACTION_DIAL, Uri.parse("tel:${taller.telefono}"))
                        contexto.startActivity(intentLlamada)
                    }
                )
                Spacer(modifier = Modifier.height(10.dp))
                BotonSecundario(
                    texto = "Abrir ubicación en Google Maps",
                    icono = Icons.Default.Map,
                    modifier = Modifier.fillMaxWidth(),
                    alHacerClic = {
                        val uriMapa = Uri.parse(
                            "geo:${taller.latitud},${taller.longitud}?q=${taller.latitud},${taller.longitud}(${Uri.encode(taller.nombre)})"
                        )
                        val intentMapa = Intent(Intent.ACTION_VIEW, uriMapa)
                        contexto.startActivity(intentMapa)
                    }
                )
            }
        }
    }
}