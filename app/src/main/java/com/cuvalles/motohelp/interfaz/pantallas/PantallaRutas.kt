package com.cuvalles.motohelp.interfaz.pantallas

import android.content.Intent
import android.net.Uri
import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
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
import androidx.compose.material.icons.filled.Explore
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Flag
import androidx.compose.material.icons.filled.Map
import androidx.compose.material.icons.filled.Place
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Speed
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
import com.cuvalles.motohelp.interfaz.tema.VerdeExito
import com.cuvalles.motohelp.modelo.ModeloRuta

@Composable
fun PantallaRutas(
    controlador: ControladorMotoHelp,
    alAbrirDetalleRuta: (String) -> Unit
) {
    val contexto = LocalContext.current
    val favoritas by controlador.idsRutasFavoritas.collectAsState()
    var textoBusqueda by remember { mutableStateOf("") }
    var filtroSeleccionado by remember { mutableStateOf("Todas") }

    val opcionesFiltro = listOf("Todas", "Favoritas", "Fácil", "Intermedia", "Avanzada")

    val rutasFiltradas = controlador.rutas.filter { ruta ->
        val coincideTexto = textoBusqueda.isBlank() ||
                ruta.nombre.contains(textoBusqueda, ignoreCase = true) ||
                ruta.destino.contains(textoBusqueda, ignoreCase = true) ||
                ruta.puntoSalida.contains(textoBusqueda, ignoreCase = true)

        val coincideFiltro = when (filtroSeleccionado) {
            "Todas" -> true
            "Favoritas" -> favoritas.contains(ruta.id)
            else -> ruta.dificultad == filtroSeleccionado
        }

        coincideTexto && coincideFiltro
    }

    Scaffold(
        topBar = {
            BarraSuperiorMotoHelp(titulo = "Rutas Motociclistas")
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
                    marcador = "Buscar ruta, mirador o destino..."
                )
                Spacer(modifier = Modifier.height(8.dp))
                FilaFiltrosMotoHelp(
                    opciones = opcionesFiltro,
                    opcionSeleccionada = filtroSeleccionado,
                    alSeleccionar = { filtroSeleccionado = it }
                )
            }

            if (rutasFiltradas.isEmpty()) {
                item {
                    TarjetaMotoHelp {
                        Text(
                            text = "No se encontraron rutas con ese filtro.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = GrisTextoSecundario
                        )
                    }
                }
            } else {
                items(rutasFiltradas) { ruta ->
                    val esFavorita = favoritas.contains(ruta.id)
                    TarjetaRutaItem(
                        ruta = ruta,
                        esFavorita = esFavorita,
                        alAlternarFavorita = {
                            controlador.alternarFavorito("ruta", ruta.id, esFavorita)
                            val mensaje = if (esFavorita) "Ruta quitada de favoritas" else "Ruta guardada en favoritas"
                            Toast.makeText(contexto, mensaje, Toast.LENGTH_SHORT).show()
                        },
                        alHacerClic = { alAbrirDetalleRuta(ruta.id) }
                    )
                }
            }
        }
    }
}

@Composable
private fun TarjetaRutaItem(
    ruta: ModeloRuta,
    esFavorita: Boolean,
    alAlternarFavorita: () -> Unit,
    alHacerClic: () -> Unit
) {
    val colorDificultad = when (ruta.dificultad) {
        "Fácil" -> VerdeExito
        "Intermedia" -> AmarilloAlerta
        else -> RojoEmergencia
    }

    TarjetaMotoHelp(alHacerClic = alHacerClic) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconoCircularNaranja(icono = Icons.Default.Explore)
            Spacer(modifier = Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = ruta.nombre,
                    style = MaterialTheme.typography.titleMedium,
                    color = BlancoTexto
                )
                Spacer(modifier = Modifier.height(4.dp))
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(6.dp))
                        .background(NaranjaContenedor)
                        .padding(horizontal = 8.dp, vertical = 2.dp)
                ) {
                    Text(
                        text = "Nivel ${ruta.dificultad}",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        color = colorDificultad
                    )
                }
            }
            IconButton(onClick = alAlternarFavorita) {
                Icon(
                    imageVector = if (esFavorita) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                    contentDescription = "Favorita",
                    tint = if (esFavorita) RojoEmergencia else GrisTextoSecundario
                )
            }
        }

        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = ruta.descripcion,
            style = MaterialTheme.typography.bodyMedium,
            color = GrisTextoSecundario,
            maxLines = 2
        )

        Spacer(modifier = Modifier.height(10.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Default.Speed,
                    contentDescription = null,
                    tint = NaranjaPrincipal,
                    modifier = Modifier.size(16.dp)
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                    text = ruta.distanciaKm,
                    style = MaterialTheme.typography.labelLarge,
                    color = BlancoTexto
                )
            }
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Default.AccessTime,
                    contentDescription = null,
                    tint = NaranjaPrincipal,
                    modifier = Modifier.size(16.dp)
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                    text = ruta.duracionEstimada,
                    style = MaterialTheme.typography.labelLarge,
                    color = BlancoTexto
                )
            }
        }
    }
}

@Composable
fun PantallaDetalleRuta(
    idRuta: String,
    controlador: ControladorMotoHelp,
    alRegresar: () -> Unit
) {
    val contexto = LocalContext.current
    val favoritas by controlador.idsRutasFavoritas.collectAsState()
    val ruta = controlador.rutas.find { it.id == idRuta }

    if (ruta == null) {
        Scaffold(
            topBar = {
                BarraSuperiorMotoHelp(
                    titulo = "Detalle de Ruta",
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
                Text(text = "Ruta no encontrada", color = GrisTextoSecundario)
            }
        }
        return
    }

    val esFavorita = favoritas.contains(ruta.id)

    Scaffold(
        topBar = {
            BarraSuperiorMotoHelp(
                titulo = "Detalle de Ruta",
                mostrarRegresar = true,
                alRegresar = alRegresar,
                accionDerecha = {
                    IconButton(
                        onClick = {
                            controlador.alternarFavorito("ruta", ruta.id, esFavorita)
                            val mensaje = if (esFavorita) "Quitada de favoritas" else "Ruta guardada en favoritas"
                            Toast.makeText(contexto, mensaje, Toast.LENGTH_SHORT).show()
                        }
                    ) {
                        Icon(
                            imageVector = if (esFavorita) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                            contentDescription = "Favorita",
                            tint = if (esFavorita) RojoEmergencia else BlancoTexto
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
                    Text(
                        text = ruta.nombre,
                        style = MaterialTheme.typography.headlineMedium,
                        color = BlancoTexto
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = "Dificultad: ${ruta.dificultad} • ${ruta.distanciaKm} • ${ruta.duracionEstimada}",
                        style = MaterialTheme.typography.titleMedium,
                        color = NaranjaPrincipal
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    Text(
                        text = ruta.descripcion,
                        style = MaterialTheme.typography.bodyLarge,
                        color = BlancoTexto
                    )

                    Spacer(modifier = Modifier.height(14.dp))
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Default.Place,
                            contentDescription = null,
                            tint = NaranjaPrincipal,
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "Salida: ${ruta.puntoSalida}",
                            style = MaterialTheme.typography.bodyMedium,
                            color = BlancoTexto
                        )
                    }

                    Spacer(modifier = Modifier.height(8.dp))
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Default.Flag,
                            contentDescription = null,
                            tint = NaranjaPrincipal,
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "Destino: ${ruta.destino}",
                            style = MaterialTheme.typography.bodyMedium,
                            color = BlancoTexto
                        )
                    }
                }
            }

            item {
                TarjetaMotoHelp {
                    EncabezadoSeccion(
                        titulo = "Puntos de interés y paradas",
                        subtitulo = "Lugares recomendados durante el trayecto"
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    ruta.puntosInteres.forEach { punto ->
                        Row(
                            modifier = Modifier.padding(vertical = 4.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(8.dp)
                                    .clip(RoundedCornerShape(4.dp))
                                    .background(NaranjaPrincipal)
                            )
                            Spacer(modifier = Modifier.width(10.dp))
                            Text(
                                text = punto,
                                style = MaterialTheme.typography.bodyLarge,
                                color = BlancoTexto
                            )
                        }
                    }
                }
            }

            item {
                BotonNaranja(
                    texto = "INICIAR RECORRIDO EN GOOGLE MAPS",
                    icono = Icons.Default.Map,
                    modifier = Modifier.fillMaxWidth(),
                    alHacerClic = {
                        val uriNavegacion = Uri.parse(
                            "google.navigation:q=${ruta.latitudDestino},${ruta.longitudDestino}&mode=d"
                        )
                        val intentMaps = Intent(Intent.ACTION_VIEW, uriNavegacion)
                        if (intentMaps.resolveActivity(contexto.packageManager) != null) {
                            contexto.startActivity(intentMaps)
                        } else {
                            val uriAlternativa = Uri.parse(
                                "geo:${ruta.latitudDestino},${ruta.longitudDestino}?q=${Uri.encode(ruta.destino)}"
                            )
                            contexto.startActivity(Intent(Intent.ACTION_VIEW, uriAlternativa))
                        }
                    }
                )
                Spacer(modifier = Modifier.height(10.dp))
                BotonSecundario(
                    texto = "Compartir ruta con amigos",
                    icono = Icons.Default.Share,
                    modifier = Modifier.fillMaxWidth(),
                    alHacerClic = {
                        val textoCompartir = """
                            ¡Vamos a rodar con MotoHelp!
                            Ruta: ${ruta.nombre}
                            Salida: ${ruta.puntoSalida}
                            Destino: ${ruta.destino}
                            Distancia: ${ruta.distanciaKm} (${ruta.duracionEstimada})
                            Dificultad: ${ruta.dificultad}
                        """.trimIndent()
                        val intentCompartir = Intent(Intent.ACTION_SEND).apply {
                            type = "text/plain"
                            putExtra(Intent.EXTRA_SUBJECT, "Ruta MotoHelp: ${ruta.nombre}")
                            putExtra(Intent.EXTRA_TEXT, textoCompartir)
                        }
                        contexto.startActivity(Intent.createChooser(intentCompartir, "Compartir ruta vía"))
                    }
                )
            }
        }
    }
}