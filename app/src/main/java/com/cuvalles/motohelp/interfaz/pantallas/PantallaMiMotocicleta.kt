package com.cuvalles.motohelp.interfaz.pantallas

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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.DirectionsBike
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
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
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.cuvalles.motohelp.controladores.ControladorMotoHelp
import com.cuvalles.motohelp.datos.local.EntidadMantenimiento
import com.cuvalles.motohelp.datos.local.EntidadMotocicleta
import com.cuvalles.motohelp.interfaz.componentes.BarraSuperiorMotoHelp
import com.cuvalles.motohelp.interfaz.componentes.BotonNaranja
import com.cuvalles.motohelp.interfaz.componentes.BotonSecundario
import com.cuvalles.motohelp.interfaz.componentes.EncabezadoSeccion
import com.cuvalles.motohelp.interfaz.componentes.IconoCircularNaranja
import com.cuvalles.motohelp.interfaz.componentes.TarjetaMotoHelp
import com.cuvalles.motohelp.interfaz.tema.BlancoTexto
import com.cuvalles.motohelp.interfaz.tema.GrisBorde
import com.cuvalles.motohelp.interfaz.tema.GrisTarjeta
import com.cuvalles.motohelp.interfaz.tema.GrisTextoSecundario
import com.cuvalles.motohelp.interfaz.tema.NaranjaContenedor
import com.cuvalles.motohelp.interfaz.tema.NaranjaPrincipal
import com.cuvalles.motohelp.interfaz.tema.NaranjaSuave
import com.cuvalles.motohelp.interfaz.tema.RojoEmergencia
import java.util.Locale

@Composable
fun PantallaMiMotocicleta(
    controlador: ControladorMotoHelp,
    alRegresar: () -> Unit
) {
    val contexto = LocalContext.current
    val motocicleta by controlador.motocicleta.collectAsState()
    val mantenimientos by controlador.listaMantenimientos.collectAsState()

    var mostrarDialogoEditarMoto by remember { mutableStateOf(false) }
    var mostrarDialogoNuevoServicio by remember { mutableStateOf(false) }

    val gastoTotal = mantenimientos.sumOf { it.costo }

    Scaffold(
        topBar = {
            BarraSuperiorMotoHelp(
                titulo = "Mi Motocicleta",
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
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                TarjetaMotoHelp {
                    val moto = motocicleta
                    if (moto != null) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            IconoCircularNaranja(icono = Icons.Default.DirectionsBike)
                            Spacer(modifier = Modifier.width(12.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "${moto.marca} ${moto.modelo}",
                                    style = MaterialTheme.typography.headlineMedium,
                                    color = BlancoTexto
                                )
                                Text(
                                    text = "Modelo ${moto.anio} • ${moto.cilindrada} cc",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = NaranjaSuave
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(14.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column {
                                Text(
                                    text = "Kilometraje actual",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = GrisTextoSecundario
                                )
                                Text(
                                    text = "${moto.kilometrajeActual} km",
                                    style = MaterialTheme.typography.titleLarge,
                                    color = BlancoTexto
                                )
                            }
                            Column(horizontalAlignment = Alignment.End) {
                                Text(
                                    text = "Recordatorio servicio",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = GrisTextoSecundario
                                )
                                Text(
                                    text = "${moto.kilometrajeProximoServicio} km",
                                    style = MaterialTheme.typography.titleLarge,
                                    color = NaranjaPrincipal
                                )
                            }
                        }

                        if (moto.notas.isNotBlank()) {
                            Spacer(modifier = Modifier.height(10.dp))
                            Text(
                                text = moto.notas,
                                style = MaterialTheme.typography.bodyMedium,
                                color = GrisTextoSecundario
                            )
                        }

                        Spacer(modifier = Modifier.height(14.dp))
                        BotonSecundario(
                            texto = "Editar moto y recordatorio",
                            icono = Icons.Default.Edit,
                            modifier = Modifier.fillMaxWidth(),
                            alHacerClic = { mostrarDialogoEditarMoto = true }
                        )
                    } else {
                        Text(
                            text = "No tienes una motocicleta registrada.",
                            style = MaterialTheme.typography.bodyLarge,
                            color = BlancoTexto
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                        BotonNaranja(
                            texto = "Registrar motocicleta",
                            icono = Icons.Default.Add,
                            modifier = Modifier.fillMaxWidth(),
                            alHacerClic = { mostrarDialogoEditarMoto = true }
                        )
                    }
                }
            }

            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    TarjetaMotoHelp(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "Servicios registrados",
                            style = MaterialTheme.typography.labelMedium,
                            color = GrisTextoSecundario
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "${mantenimientos.size}",
                            style = MaterialTheme.typography.headlineMedium,
                            color = BlancoTexto
                        )
                    }
                    TarjetaMotoHelp(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "Gasto acumulado",
                            style = MaterialTheme.typography.labelMedium,
                            color = GrisTextoSecundario
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = String.format(Locale.US, "$%.0f MXN", gastoTotal),
                            style = MaterialTheme.typography.headlineMedium,
                            color = NaranjaPrincipal
                        )
                    }
                }
            }

            item {
                BotonNaranja(
                    texto = "REGISTRAR NUEVO MANTENIMIENTO",
                    icono = Icons.Default.Add,
                    modifier = Modifier.fillMaxWidth(),
                    alHacerClic = { mostrarDialogoNuevoServicio = true }
                )
            }

            item {
                EncabezadoSeccion(
                    titulo = "Historial de mantenimientos",
                    subtitulo = "Servicios y gastos realizados en tu moto"
                )
            }

            if (mantenimientos.isEmpty()) {
                item {
                    TarjetaMotoHelp {
                        Text(
                            text = "Aún no hay servicios registrados en la bitácora.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = GrisTextoSecundario
                        )
                    }
                }
            } else {
                items(mantenimientos, key = { it.id }) { mantenimiento ->
                    TarjetaMantenimientoItem(
                        mantenimiento = mantenimiento,
                        alEliminar = {
                            controlador.eliminarMantenimiento(mantenimiento)
                            Toast.makeText(contexto, "Registro eliminado", Toast.LENGTH_SHORT).show()
                        }
                    )
                }
            }
        }
    }

    if (mostrarDialogoEditarMoto) {
        DialogoEditarMotocicleta(
            motocicletaActual = motocicleta,
            alCerrar = { mostrarDialogoEditarMoto = false },
            alGuardar = { marca, modelo, anio, cilindrada, kmActual, kmProximo, notas ->
                controlador.guardarMotocicleta(
                    marca = marca,
                    modelo = modelo,
                    anio = anio,
                    cilindrada = cilindrada,
                    kilometrajeActual = kmActual,
                    kilometrajeProximoServicio = kmProximo,
                    notas = notas
                )
                mostrarDialogoEditarMoto = false
                Toast.makeText(contexto, "Datos de motocicleta guardados", Toast.LENGTH_SHORT).show()
            }
        )
    }

    if (mostrarDialogoNuevoServicio) {
        DialogoNuevoMantenimiento(
            kilometrajeSugerido = motocicleta?.kilometrajeActual ?: 0,
            alCerrar = { mostrarDialogoNuevoServicio = false },
            alGuardar = { tipo, descripcion, km, costo ->
                controlador.agregarMantenimiento(
                    tipoServicio = tipo,
                    descripcion = descripcion,
                    kilometraje = km,
                    costo = costo
                )
                mostrarDialogoNuevoServicio = false
                Toast.makeText(contexto, "Mantenimiento agregado a la bitácora", Toast.LENGTH_SHORT).show()
            }
        )
    }
}

@Composable
private fun TarjetaMantenimientoItem(
    mantenimiento: EntidadMantenimiento,
    alEliminar: () -> Unit
) {
    TarjetaMotoHelp {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconoCircularNaranja(icono = Icons.Default.Build)
            Spacer(modifier = Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = mantenimiento.tipoServicio,
                    style = MaterialTheme.typography.titleMedium,
                    color = BlancoTexto
                )
                Text(
                    text = "${mantenimiento.fecha} • ${mantenimiento.kilometraje} km",
                    style = MaterialTheme.typography.bodyMedium,
                    color = NaranjaSuave
                )
            }
            IconButton(onClick = alEliminar) {
                Icon(
                    imageVector = Icons.Default.Delete,
                    contentDescription = "Eliminar",
                    tint = RojoEmergencia,
                    modifier = Modifier.size(20.dp)
                )
            }
        }
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = mantenimiento.descripcion,
            style = MaterialTheme.typography.bodyMedium,
            color = GrisTextoSecundario
        )
        Spacer(modifier = Modifier.height(8.dp))
        Box(
            modifier = Modifier
                .clip(RoundedCornerShape(8.dp))
                .background(NaranjaContenedor)
                .padding(horizontal = 10.dp, vertical = 4.dp)
        ) {
            Text(
                text = String.format(Locale.US, "Costo: $%.2f MXN", mantenimiento.costo),
                style = MaterialTheme.typography.labelLarge,
                color = NaranjaPrincipal
            )
        }
    }
}

@Composable
private fun DialogoEditarMotocicleta(
    motocicletaActual: EntidadMotocicleta?,
    alCerrar: () -> Unit,
    alGuardar: (String, String, Int, Int, Int, Int, String) -> Unit
) {
    var marca by remember { mutableStateOf(motocicletaActual?.marca ?: "") }
    var modelo by remember { mutableStateOf(motocicletaActual?.modelo ?: "") }
    var anio by remember { mutableStateOf((motocicletaActual?.anio ?: 2024).toString()) }
    var cilindrada by remember { mutableStateOf((motocicletaActual?.cilindrada ?: 150).toString()) }
    var kmActual by remember { mutableStateOf((motocicletaActual?.kilometrajeActual ?: 0).toString()) }
    var kmProximo by remember { mutableStateOf((motocicletaActual?.kilometrajeProximoServicio ?: 3000).toString()) }
    var notas by remember { mutableStateOf(motocicletaActual?.notas ?: "") }

    AlertDialog(
        onDismissRequest = alCerrar,
        containerColor = GrisTarjeta,
        title = {
            Text(
                text = "Datos de tu Motocicleta",
                style = MaterialTheme.typography.titleLarge,
                color = BlancoTexto
            )
        },
        text = {
            Column(
                modifier = Modifier.verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                CampoTextoDialogo(valor = marca, alCambiar = { marca = it }, etiqueta = "Marca (ej. Honda)")
                CampoTextoDialogo(valor = modelo, alCambiar = { modelo = it }, etiqueta = "Modelo (ej. XR 190L)")
                CampoTextoDialogo(valor = anio, alCambiar = { anio = it }, etiqueta = "Año", soloNumeros = true)
                CampoTextoDialogo(valor = cilindrada, alCambiar = { cilindrada = it }, etiqueta = "Cilindrada (cc)", soloNumeros = true)
                CampoTextoDialogo(valor = kmActual, alCambiar = { kmActual = it }, etiqueta = "Kilometraje actual", soloNumeros = true)
                CampoTextoDialogo(valor = kmProximo, alCambiar = { kmProximo = it }, etiqueta = "Próximo servicio (km)", soloNumeros = true)
                CampoTextoDialogo(valor = notas, alCambiar = { notas = it }, etiqueta = "Notas técnicas")
            }
        },
        confirmButton = {
            TextButton(
                onClick = {
                    if (marca.isNotBlank() && modelo.isNotBlank()) {
                        alGuardar(
                            marca.trim(),
                            modelo.trim(),
                            anio.toIntOrNull() ?: 2024,
                            cilindrada.toIntOrNull() ?: 150,
                            kmActual.toIntOrNull() ?: 0,
                            kmProximo.toIntOrNull() ?: 3000,
                            notas.trim()
                        )
                    }
                }
            ) {
                Text(text = "Guardar", color = NaranjaPrincipal, fontWeight = FontWeight.Bold)
            }
        },
        dismissButton = {
            TextButton(onClick = alCerrar) {
                Text(text = "Cancelar", color = GrisTextoSecundario)
            }
        }
    )
}

@Composable
private fun DialogoNuevoMantenimiento(
    kilometrajeSugerido: Int,
    alCerrar: () -> Unit,
    alGuardar: (String, String, Int, Double) -> Unit
) {
    var tipoServicio by remember { mutableStateOf("") }
    var descripcion by remember { mutableStateOf("") }
    var kilometraje by remember { mutableStateOf(kilometrajeSugerido.toString()) }
    var costo by remember { mutableStateOf("") }

    AlertDialog(
        onDismissRequest = alCerrar,
        containerColor = GrisTarjeta,
        title = {
            Text(
                text = "Registrar Mantenimiento",
                style = MaterialTheme.typography.titleLarge,
                color = BlancoTexto
            )
        },
        text = {
            Column(
                modifier = Modifier.verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                CampoTextoDialogo(
                    valor = tipoServicio,
                    alCambiar = { tipoServicio = it },
                    etiqueta = "Tipo de servicio (ej. Cambio de aceite)"
                )
                CampoTextoDialogo(
                    valor = descripcion,
                    alCambiar = { descripcion = it },
                    etiqueta = "Descripción o refacciones usadas"
                )
                CampoTextoDialogo(
                    valor = kilometraje,
                    alCambiar = { kilometraje = it },
                    etiqueta = "Kilometraje al realizar servicio",
                    soloNumeros = true
                )
                CampoTextoDialogo(
                    valor = costo,
                    alCambiar = { costo = it },
                    etiqueta = "Costo total ($ MXN)",
                    soloNumeros = true
                )
            }
        },
        confirmButton = {
            TextButton(
                onClick = {
                    if (tipoServicio.isNotBlank()) {
                        alGuardar(
                            tipoServicio.trim(),
                            descripcion.ifBlank { "Servicio preventivo" },
                            kilometraje.toIntOrNull() ?: kilometrajeSugerido,
                            costo.toDoubleOrNull() ?: 0.0
                        )
                    }
                }
            ) {
                Text(text = "Registrar", color = NaranjaPrincipal, fontWeight = FontWeight.Bold)
            }
        },
        dismissButton = {
            TextButton(onClick = alCerrar) {
                Text(text = "Cancelar", color = GrisTextoSecundario)
            }
        }
    )
}

@Composable
private fun CampoTextoDialogo(
    valor: String,
    alCambiar: (String) -> Unit,
    etiqueta: String,
    soloNumeros: Boolean = false
) {
    OutlinedTextField(
        value = valor,
        onValueChange = alCambiar,
        modifier = Modifier.fillMaxWidth(),
        label = { Text(etiqueta) },
        singleLine = true,
        keyboardOptions = if (soloNumeros) {
            KeyboardOptions(keyboardType = KeyboardType.Number)
        } else {
            KeyboardOptions.Default
        },
        shape = RoundedCornerShape(10.dp),
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = NaranjaPrincipal,
            unfocusedBorderColor = GrisBorde,
            focusedTextColor = BlancoTexto,
            unfocusedTextColor = BlancoTexto,
            cursorColor = NaranjaPrincipal
        )
    )
}