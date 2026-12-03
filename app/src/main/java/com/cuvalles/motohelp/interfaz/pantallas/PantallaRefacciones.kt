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
import androidx.compose.material.icons.filled.BatteryChargingFull
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.LocalGasStation
import androidx.compose.material.icons.filled.Message
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material.icons.filled.ShoppingBag
import androidx.compose.material.icons.filled.Store
import androidx.compose.material.icons.filled.TireRepair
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
import androidx.compose.ui.graphics.vector.ImageVector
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
import com.cuvalles.motohelp.interfaz.tema.BlancoTexto
import com.cuvalles.motohelp.interfaz.tema.GrisTextoSecundario
import com.cuvalles.motohelp.interfaz.tema.NaranjaContenedor
import com.cuvalles.motohelp.interfaz.tema.NaranjaPrincipal
import com.cuvalles.motohelp.interfaz.tema.NaranjaSuave
import com.cuvalles.motohelp.interfaz.tema.RojoEmergencia
import com.cuvalles.motohelp.interfaz.tema.VerdeExito
import com.cuvalles.motohelp.modelo.ModeloRefaccion
import java.util.Locale

@Composable
fun PantallaRefacciones(
    controlador: ControladorMotoHelp,
    alAbrirDetalleRefaccion: (String) -> Unit,
    alRegresar: () -> Unit
) {
    val contexto = LocalContext.current
    val favoritas by controlador.idsRefaccionesFavoritas.collectAsState()
    var textoBusqueda by remember { mutableStateOf("") }
    var filtroSeleccionado by remember { mutableStateOf("Todas") }

    val opcionesFiltro = listOf(
        "Todas",
        "Favoritas",
        "Cascos",
        "Aceites",
        "Llantas",
        "Baterías",
        "Frenos",
        "Accesorios",
        "Refacciones de motor"
    )

    val refaccionesFiltradas = controlador.refacciones.filter { refaccion ->
        val coincideTexto = textoBusqueda.isBlank() ||
                refaccion.nombre.contains(textoBusqueda, ignoreCase = true) ||
                refaccion.marca.contains(textoBusqueda, ignoreCase = true) ||
                refaccion.descripcion.contains(textoBusqueda, ignoreCase = true)

        val coincideFiltro = when (filtroSeleccionado) {
            "Todas" -> true
            "Favoritas" -> favoritas.contains(refaccion.id)
            else -> refaccion.categoria == filtroSeleccionado
        }

        coincideTexto && coincideFiltro
    }

    Scaffold(
        topBar = {
            BarraSuperiorMotoHelp(
                titulo = "Refacciones y Equipo",
                mostrarRegresar = true,
                alRegresar = alRegresar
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
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                BarraBusquedaMotoHelp(
                    textoBusqueda = textoBusqueda,
                    alCambiarTexto = { textoBusqueda = it },
                    marcador = "Buscar casco, aceite, llanta, marca..."
                )
                Spacer(modifier = Modifier.height(8.dp))
                FilaFiltrosMotoHelp(
                    opciones = opcionesFiltro,
                    opcionSeleccionada = filtroSeleccionado,
                    alSeleccionar = { filtroSeleccionado = it }
                )
            }

            if (refaccionesFiltradas.isEmpty()) {
                item {
                    TarjetaMotoHelp {
                        Text(
                            text = "No se encontraron refacciones con ese filtro.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = GrisTextoSecundario
                        )
                    }
                }
            } else {
                items(refaccionesFiltradas) { refaccion ->
                    val esFavorita = favoritas.contains(refaccion.id)
                    TarjetaRefaccionItem(
                        refaccion = refaccion,
                        esFavorita = esFavorita,
                        alAlternarFavorita = {
                            controlador.alternarFavorito("refaccion", refaccion.id, esFavorita)
                            val mensaje = if (esFavorita) "Eliminada de favoritos" else "Refacción guardada en favoritos"
                            Toast.makeText(contexto, mensaje, Toast.LENGTH_SHORT).show()
                        },
                        alHacerClic = { alAbrirDetalleRefaccion(refaccion.id) }
                    )
                }
            }
        }
    }
}

@Composable
private fun TarjetaRefaccionItem(
    refaccion: ModeloRefaccion,
    esFavorita: Boolean,
    alAlternarFavorita: () -> Unit,
    alHacerClic: () -> Unit
) {
    TarjetaMotoHelp(alHacerClic = alHacerClic) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconoCircularNaranja(icono = obtenerIconoCategoria(refaccion.categoria))
            Spacer(modifier = Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = refaccion.nombre,
                    style = MaterialTheme.typography.titleMedium,
                    color = BlancoTexto
                )
                Text(
                    text = "${refaccion.marca} • ${refaccion.categoria}",
                    style = MaterialTheme.typography.bodyMedium,
                    color = GrisTextoSecundario
                )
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
            text = refaccion.descripcion,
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
            Text(
                text = String.format(Locale.US, "$%.2f MXN", refaccion.precio),
                style = MaterialTheme.typography.titleLarge,
                color = NaranjaPrincipal
            )
            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(8.dp))
                    .background(NaranjaContenedor)
                    .padding(horizontal = 8.dp, vertical = 4.dp)
            ) {
                Text(
                    text = if (refaccion.disponible) "Disponible" else "Sobre pedido",
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.Bold,
                    color = if (refaccion.disponible) VerdeExito else NaranjaSuave
                )
            }
        }
    }
}

@Composable
fun PantallaDetalleRefaccion(
    idRefaccion: String,
    controlador: ControladorMotoHelp,
    alRegresar: () -> Unit
) {
    val contexto = LocalContext.current
    val favoritas by controlador.idsRefaccionesFavoritas.collectAsState()
    val refaccion = controlador.refacciones.find { it.id == idRefaccion }

    if (refaccion == null) {
        Scaffold(
            topBar = {
                BarraSuperiorMotoHelp(
                    titulo = "Detalle de Producto",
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
                Text(text = "Producto no encontrado", color = GrisTextoSecundario)
            }
        }
        return
    }

    val esFavorita = favoritas.contains(refaccion.id)

    Scaffold(
        topBar = {
            BarraSuperiorMotoHelp(
                titulo = "Detalle de Producto",
                mostrarRegresar = true,
                alRegresar = alRegresar,
                accionDerecha = {
                    IconButton(
                        onClick = {
                            controlador.alternarFavorito("refaccion", refaccion.id, esFavorita)
                            val mensaje = if (esFavorita) "Eliminada de favoritos" else "Guardada en favoritos"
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
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        IconoCircularNaranja(icono = obtenerIconoCategoria(refaccion.categoria))
                        Spacer(modifier = Modifier.width(12.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = refaccion.nombre,
                                style = MaterialTheme.typography.headlineMedium,
                                color = BlancoTexto
                            )
                            Text(
                                text = "Marca: ${refaccion.marca} • ${refaccion.categoria}",
                                style = MaterialTheme.typography.bodyMedium,
                                color = NaranjaSuave
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(14.dp))
                    Text(
                        text = String.format(Locale.US, "$%.2f MXN", refaccion.precio),
                        style = MaterialTheme.typography.headlineLarge,
                        color = NaranjaPrincipal
                    )

                    Spacer(modifier = Modifier.height(10.dp))
                    Text(
                        text = refaccion.descripcion,
                        style = MaterialTheme.typography.bodyLarge,
                        color = BlancoTexto
                    )

                    Spacer(modifier = Modifier.height(14.dp))
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Default.CheckCircle,
                            contentDescription = null,
                            tint = VerdeExito,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = if (refaccion.disponible) "En existencia para entrega inmediata" else "Disponible sobre pedido",
                            style = MaterialTheme.typography.bodyMedium,
                            color = VerdeExito
                        )
                    }
                }
            }

            item {
                TarjetaMotoHelp {
                    EncabezadoSeccion(
                        titulo = "Información del vendedor",
                        subtitulo = "Comunícate directamente para apartar o cotizar"
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Default.Store,
                            contentDescription = null,
                            tint = NaranjaPrincipal,
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = refaccion.vendedor,
                            style = MaterialTheme.typography.titleMedium,
                            color = BlancoTexto
                        )
                    }
                    Spacer(modifier = Modifier.height(6.dp))
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Default.Call,
                            contentDescription = null,
                            tint = NaranjaPrincipal,
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "Tel: ${refaccion.telefonoVendedor}",
                            style = MaterialTheme.typography.bodyMedium,
                            color = GrisTextoSecundario
                        )
                    }
                }
            }

            item {
                BotonNaranja(
                    texto = "LLAMAR AL VENDEDOR",
                    icono = Icons.Default.Call,
                    modifier = Modifier.fillMaxWidth(),
                    alHacerClic = {
                        val intentLlamada = Intent(
                            Intent.ACTION_DIAL,
                            Uri.parse("tel:${refaccion.telefonoVendedor}")
                        )
                        contexto.startActivity(intentLlamada)
                    }
                )
                Spacer(modifier = Modifier.height(10.dp))
                BotonSecundario(
                    texto = "Enviar mensaje de consulta",
                    icono = Icons.Default.Message,
                    modifier = Modifier.fillMaxWidth(),
                    alHacerClic = {
                        val mensaje = "Hola ${refaccion.vendedor}, vi en MotoHelp el producto: ${refaccion.nombre} ($${refaccion.precio}). ¿Lo tienes disponible?"
                        val intentSms = Intent(Intent.ACTION_SENDTO).apply {
                            data = Uri.parse("smsto:${refaccion.telefonoVendedor}")
                            putExtra("sms_body", mensaje)
                        }
                        contexto.startActivity(intentSms)
                    }
                )
            }
        }
    }
}

private fun obtenerIconoCategoria(categoria: String): ImageVector {
    return when (categoria) {
        "Cascos" -> Icons.Default.Shield
        "Aceites" -> Icons.Default.LocalGasStation
        "Llantas" -> Icons.Default.TireRepair
        "Baterías" -> Icons.Default.BatteryChargingFull
        "Frenos" -> Icons.Default.Settings
        "Refacciones de motor" -> Icons.Default.Build
        else -> Icons.Default.ShoppingBag
    }
}