package com.cuvalles.motohelp.interfaz.pantallas

import android.Manifest
import android.annotation.SuppressLint
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.location.LocationManager
import android.net.Uri
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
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
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.MyLocation
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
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
import androidx.core.content.ContextCompat
import com.cuvalles.motohelp.controladores.ControladorMotoHelp
import com.cuvalles.motohelp.datos.local.EntidadEmergencia
import com.cuvalles.motohelp.interfaz.componentes.BarraSuperiorMotoHelp
import com.cuvalles.motohelp.interfaz.componentes.BotonNaranja
import com.cuvalles.motohelp.interfaz.componentes.BotonSecundario
import com.cuvalles.motohelp.interfaz.componentes.EncabezadoSeccion
import com.cuvalles.motohelp.interfaz.componentes.TarjetaMotoHelp
import com.cuvalles.motohelp.interfaz.tema.AmarilloAlerta
import com.cuvalles.motohelp.interfaz.tema.BlancoTexto
import com.cuvalles.motohelp.interfaz.tema.GrisBorde
import com.cuvalles.motohelp.interfaz.tema.GrisTarjeta
import com.cuvalles.motohelp.interfaz.tema.GrisTextoSecundario
import com.cuvalles.motohelp.interfaz.tema.NaranjaContenedor
import com.cuvalles.motohelp.interfaz.tema.NaranjaPrincipal
import com.cuvalles.motohelp.interfaz.tema.NaranjaSuave
import com.cuvalles.motohelp.interfaz.tema.RojoEmergencia
import com.cuvalles.motohelp.interfaz.tema.VerdeExito
import java.util.Locale

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun PantallaEmergencias(
    controlador: ControladorMotoHelp,
    alRegresar: () -> Unit
) {
    val contexto = LocalContext.current
    val listaEmergencias by controlador.listaEmergencias.collectAsState()

    val tiposProblema = listOf(
        "Falla mecánica",
        "Llanta ponchada",
        "Batería descargada",
        "Falta de combustible",
        "Accidente",
        "Necesidad de grúa",
        "Otro problema"
    )
    val tiposAyuda = listOf("Mecánico", "Grúa", "Otro auxilio")

    var problemaSeleccionado by remember { mutableStateOf(tiposProblema.first()) }
    var ayudaSeleccionada by remember { mutableStateOf(tiposAyuda.first()) }
    var descripcion by remember { mutableStateOf("") }
    var ubicacionTexto by remember { mutableStateOf("Carretera Guadalajara - Ameca Km 68") }

    val lanzadorPermisoUbicacion = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestMultiplePermissions()
    ) { permisos ->
        val concedido = permisos[Manifest.permission.ACCESS_FINE_LOCATION] == true ||
                permisos[Manifest.permission.ACCESS_COARSE_LOCATION] == true
        if (concedido) {
            ubicacionTexto = obtenerCoordenadasActuales(contexto)
            Toast.makeText(contexto, "Ubicación GPS actualizada", Toast.LENGTH_SHORT).show()
        } else {
            Toast.makeText(contexto, "Permiso denegado, usa ubicación manual", Toast.LENGTH_SHORT).show()
        }
    }

    Scaffold(
        topBar = {
            BarraSuperiorMotoHelp(
                titulo = "Emergencias y Asistencia",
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
                    EncabezadoSeccion(
                        titulo = "Nueva solicitud de auxilio",
                        subtitulo = "Selecciona el incidente para enviar ayuda a tu punto"
                    )

                    Spacer(modifier = Modifier.height(14.dp))
                    Text(
                        text = "Tipo de problema",
                        style = MaterialTheme.typography.labelLarge,
                        color = BlancoTexto
                    )
                    Spacer(modifier = Modifier.height(6.dp))

                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        tiposProblema.forEach { problema ->
                            val seleccionado = problema == problemaSeleccionado
                            FilterChip(
                                selected = seleccionado,
                                onClick = { problemaSeleccionado = problema },
                                label = { Text(problema) },
                                shape = RoundedCornerShape(10.dp),
                                colors = FilterChipDefaults.filterChipColors(
                                    containerColor = GrisTarjeta,
                                    labelColor = GrisTextoSecundario,
                                    selectedContainerColor = RojoEmergencia,
                                    selectedLabelColor = BlancoTexto
                                ),
                                border = FilterChipDefaults.filterChipBorder(
                                    enabled = true,
                                    selected = seleccionado,
                                    borderColor = GrisBorde,
                                    selectedBorderColor = RojoEmergencia
                                )
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(14.dp))
                    Text(
                        text = "¿Qué tipo de ayuda necesitas?",
                        style = MaterialTheme.typography.labelLarge,
                        color = BlancoTexto
                    )
                    Spacer(modifier = Modifier.height(6.dp))

                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        tiposAyuda.forEach { ayuda ->
                            val seleccionada = ayuda == ayudaSeleccionada
                            FilterChip(
                                selected = seleccionada,
                                onClick = { ayudaSeleccionada = ayuda },
                                label = { Text(ayuda) },
                                shape = RoundedCornerShape(10.dp),
                                colors = FilterChipDefaults.filterChipColors(
                                    containerColor = GrisTarjeta,
                                    labelColor = GrisTextoSecundario,
                                    selectedContainerColor = NaranjaPrincipal,
                                    selectedLabelColor = BlancoTexto
                                ),
                                border = FilterChipDefaults.filterChipBorder(
                                    enabled = true,
                                    selected = seleccionada,
                                    borderColor = GrisBorde,
                                    selectedBorderColor = NaranjaPrincipal
                                )
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(14.dp))
                    OutlinedTextField(
                        value = descripcion,
                        onValueChange = { descripcion = it },
                        modifier = Modifier.fillMaxWidth(),
                        label = { Text("Descripción breve del problema") },
                        placeholder = { Text("Ej. Se apagó el motor y no da marcha") },
                        minLines = 2,
                        shape = RoundedCornerShape(12.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = NaranjaPrincipal,
                            unfocusedBorderColor = GrisBorde,
                            focusedTextColor = BlancoTexto,
                            unfocusedTextColor = BlancoTexto,
                            cursorColor = NaranjaPrincipal
                        )
                    )

                    Spacer(modifier = Modifier.height(12.dp))
                    OutlinedTextField(
                        value = ubicacionTexto,
                        onValueChange = { ubicacionTexto = it },
                        modifier = Modifier.fillMaxWidth(),
                        label = { Text("Ubicación o referencia") },
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Default.LocationOn,
                                contentDescription = null,
                                tint = NaranjaPrincipal
                            )
                        },
                        singleLine = true,
                        shape = RoundedCornerShape(12.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = NaranjaPrincipal,
                            unfocusedBorderColor = GrisBorde,
                            focusedTextColor = BlancoTexto,
                            unfocusedTextColor = BlancoTexto,
                            cursorColor = NaranjaPrincipal
                        )
                    )

                    Spacer(modifier = Modifier.height(10.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        BotonSecundario(
                            texto = "Usar GPS",
                            icono = Icons.Default.MyLocation,
                            modifier = Modifier.weight(1f),
                            alHacerClic = {
                                val tienePermiso = ContextCompat.checkSelfPermission(
                                    contexto,
                                    Manifest.permission.ACCESS_FINE_LOCATION
                                ) == PackageManager.PERMISSION_GRANTED
                                if (tienePermiso) {
                                    ubicacionTexto = obtenerCoordenadasActuales(contexto)
                                    Toast.makeText(contexto, "Ubicación GPS obtenida", Toast.LENGTH_SHORT).show()
                                } else {
                                    lanzadorPermisoUbicacion.launch(
                                        arrayOf(
                                            Manifest.permission.ACCESS_FINE_LOCATION,
                                            Manifest.permission.ACCESS_COARSE_LOCATION
                                        )
                                    )
                                }
                            }
                        )
                        BotonSecundario(
                            texto = "Ver Mapa",
                            icono = Icons.Default.LocationOn,
                            modifier = Modifier.weight(1f),
                            alHacerClic = {
                                val uri = Uri.parse("geo:0,0?q=${Uri.encode(ubicacionTexto)}")
                                val intentMapa = Intent(Intent.ACTION_VIEW, uri)
                                contexto.startActivity(intentMapa)
                            }
                        )
                    }

                    Spacer(modifier = Modifier.height(14.dp))
                    BotonNaranja(
                        texto = "ENVIAR SOLICITUD DE AUXILIO",
                        icono = Icons.Default.Warning,
                        colorFondo = RojoEmergencia,
                        modifier = Modifier.fillMaxWidth(),
                        alHacerClic = {
                            val detalleFinal = descripcion.ifBlank { "Sin detalles adicionales" }
                            controlador.registrarEmergencia(
                                tipoProblema = problemaSeleccionado,
                                tipoAyuda = ayudaSeleccionada,
                                descripcion = detalleFinal,
                                ubicacion = ubicacionTexto
                            )
                            descripcion = ""
                            Toast.makeText(
                                contexto,
                                "Solicitud enviada. Simulando respuesta en tiempo real...",
                                Toast.LENGTH_LONG
                            ).show()
                        }
                    )
                }
            }

            item {
                EncabezadoSeccion(
                    titulo = "Historial y seguimiento",
                    subtitulo = "Consulta el estado actual de tus solicitudes"
                )
            }

            if (listaEmergencias.isEmpty()) {
                item {
                    TarjetaMotoHelp {
                        Text(
                            text = "Aún no tienes solicitudes de asistencia registradas.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = GrisTextoSecundario
                        )
                    }
                }
            } else {
                items(listaEmergencias) { emergencia ->
                    TarjetaHistorialEmergencia(
                        emergencia = emergencia,
                        alFinalizar = {
                            controlador.marcarEmergenciaResuelta(emergencia.id)
                            Toast.makeText(contexto, "Asistencia marcada como finalizada", Toast.LENGTH_SHORT).show()
                        }
                    )
                }
            }
        }
    }
}

@Composable
private fun TarjetaHistorialEmergencia(
    emergencia: EntidadEmergencia,
    alFinalizar: () -> Unit
) {
    val colorEstado = when (emergencia.estado) {
        "Solicitud recibida" -> AmarilloAlerta
        "Unidad en camino" -> NaranjaPrincipal
        "Asistencia en sitio" -> NaranjaSuave
        else -> VerdeExito
    }

    TarjetaMotoHelp {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = emergencia.tipoProblema,
                style = MaterialTheme.typography.titleMedium,
                color = BlancoTexto
            )
            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(8.dp))
                    .background(NaranjaContenedor)
                    .padding(horizontal = 8.dp, vertical = 4.dp)
            ) {
                Text(
                    text = emergencia.estado,
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.Bold,
                    color = colorEstado
                )
            }
        }

        Spacer(modifier = Modifier.height(6.dp))
        Text(
            text = "Servicio: ${emergencia.tipoAyuda} • ${emergencia.fechaHora}",
            style = MaterialTheme.typography.bodyMedium,
            color = NaranjaSuave
        )
        Text(
            text = emergencia.descripcion,
            style = MaterialTheme.typography.bodyLarge,
            color = BlancoTexto
        )
        Spacer(modifier = Modifier.height(4.dp))
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
                imageVector = Icons.Default.LocationOn,
                contentDescription = null,
                tint = GrisTextoSecundario,
                modifier = Modifier.size(16.dp)
            )
            Spacer(modifier = Modifier.width(4.dp))
            Text(
                text = emergencia.ubicacion,
                style = MaterialTheme.typography.bodyMedium,
                color = GrisTextoSecundario
            )
        }

        if (emergencia.estado != "Finalizada") {
            Spacer(modifier = Modifier.height(12.dp))
            BotonNaranja(
                texto = "Marcar como resuelta",
                icono = Icons.Default.CheckCircle,
                colorFondo = VerdeExito,
                modifier = Modifier.fillMaxWidth(),
                alHacerClic = alFinalizar
            )
        }
    }
}

@SuppressLint("MissingPermission")
private fun obtenerCoordenadasActuales(contexto: Context): String {
    val gestorUbicacion = contexto.getSystemService(Context.LOCATION_SERVICE) as LocationManager
    val ubicacionGps = gestorUbicacion.getLastKnownLocation(LocationManager.GPS_PROVIDER)
    val ubicacionRed = gestorUbicacion.getLastKnownLocation(LocationManager.NETWORK_PROVIDER)
    val mejorUbicacion = ubicacionGps ?: ubicacionRed
    return if (mejorUbicacion != null) {
        String.format(
            Locale.US,
            "GPS: %.5f, %.5f",
            mejorUbicacion.latitude,
            mejorUbicacion.longitude
        )
    } else {
        "GPS: 20.54690, -104.04510 (Ameca, Jal.)"
    }
}