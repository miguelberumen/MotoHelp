package com.cuvalles.motohelp.interfaz.pantallas

import android.content.Intent
import android.net.Uri
import android.view.View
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ExitToApp
import androidx.compose.material.icons.automirrored.filled.Login
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.DirectionsBike
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Icon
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
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.fragment.app.FragmentActivity
import androidx.fragment.app.FragmentContainerView
import androidx.fragment.app.commit
import com.cuvalles.motohelp.controladores.ControladorMotoHelp
import com.cuvalles.motohelp.datos.local.EntidadPerfilUsuario
import com.cuvalles.motohelp.interfaz.componentes.BarraSuperiorMotoHelp
import com.cuvalles.motohelp.interfaz.componentes.BotonNaranja
import com.cuvalles.motohelp.interfaz.componentes.BotonSecundario
import com.cuvalles.motohelp.interfaz.componentes.EncabezadoSeccion
import com.cuvalles.motohelp.interfaz.componentes.FragmentoConsejosViales
import com.cuvalles.motohelp.interfaz.componentes.IconoCircularNaranja
import com.cuvalles.motohelp.interfaz.componentes.TarjetaMotoHelp
import com.cuvalles.motohelp.interfaz.tema.BlancoTexto
import com.cuvalles.motohelp.interfaz.tema.GrisBorde
import com.cuvalles.motohelp.interfaz.tema.GrisTarjeta
import com.cuvalles.motohelp.interfaz.tema.GrisTextoSecundario
import com.cuvalles.motohelp.interfaz.tema.NaranjaContenedor
import com.cuvalles.motohelp.interfaz.tema.NaranjaPrincipal
import com.cuvalles.motohelp.interfaz.tema.NaranjaSuave
import com.cuvalles.motohelp.interfaz.tema.RojoContenedor
import com.cuvalles.motohelp.interfaz.tema.RojoEmergencia

@Composable
fun PantallaPerfil(
    controlador: ControladorMotoHelp,
    alIrAMiMotocicleta: () -> Unit
) {
    val contexto = LocalContext.current
    val perfil by controlador.perfilUsuario.collectAsState()
    val motocicleta by controlador.motocicleta.collectAsState()
    var mostrarDialogoEditar by remember { mutableStateOf(false) }

    val datosPerfil = perfil

    if (datosPerfil != null && !datosPerfil.sesionIniciada) {
        PantallaInicioSesionLocal(
            correoGuardado = datosPerfil.correo,
            alIniciarSesion = {
                controlador.cambiarEstadoSesion(true)
                Toast.makeText(contexto, "Sesión iniciada en MotoHelp", Toast.LENGTH_SHORT).show()
            }
        )
        return
    }

    Scaffold(
        topBar = {
            BarraSuperiorMotoHelp(titulo = "Mi Perfil")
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
                    val nombre = datosPerfil?.nombre ?: "Miguel Berumen"
                    val correo = datosPerfil?.correo ?: "miguel.rider@motohelp.mx"
                    val ciudad = datosPerfil?.ciudad ?: "Ameca, Jalisco"
                    val telefono = datosPerfil?.telefonoPersonal ?: "3751002233"

                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier
                                .size(60.dp)
                                .clip(CircleShape)
                                .background(NaranjaContenedor),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = nombre.take(1).uppercase(),
                                style = MaterialTheme.typography.headlineMedium,
                                color = NaranjaPrincipal
                            )
                        }
                        Spacer(modifier = Modifier.width(14.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = nombre,
                                style = MaterialTheme.typography.headlineMedium,
                                color = BlancoTexto
                            )
                            Text(
                                text = "Motociclista Verificado",
                                style = MaterialTheme.typography.bodyMedium,
                                color = NaranjaSuave
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(14.dp))
                    FilaDatoPerfil(icono = Icons.Default.Email, texto = correo)
                    Spacer(modifier = Modifier.height(6.dp))
                    FilaDatoPerfil(icono = Icons.Default.Phone, texto = telefono)
                    Spacer(modifier = Modifier.height(6.dp))
                    FilaDatoPerfil(icono = Icons.Default.LocationOn, texto = ciudad)

                    Spacer(modifier = Modifier.height(14.dp))
                    BotonSecundario(
                        texto = "Editar datos personales",
                        icono = Icons.Default.Edit,
                        modifier = Modifier.fillMaxWidth(),
                        alHacerClic = { mostrarDialogoEditar = true }
                    )
                }
            }

            item {
                TarjetaMotoHelp(
                    colorFondo = RojoContenedor,
                    colorBorde = RojoEmergencia
                ) {
                    val nombreContacto = datosPerfil?.nombreContactoEmergencia ?: "Contacto de emergencia"
                    val telContacto = datosPerfil?.telefonoContactoEmergencia ?: "911"

                    Row(verticalAlignment = Alignment.CenterVertically) {
                        IconoCircularNaranja(
                            icono = Icons.Default.Warning,
                            colorFondo = RojoEmergencia,
                            colorIcono = BlancoTexto
                        )
                        Spacer(modifier = Modifier.width(12.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "Contacto de emergencia",
                                style = MaterialTheme.typography.labelMedium,
                                color = BlancoTexto.copy(alpha = 0.8f)
                            )
                            Text(
                                text = nombreContacto,
                                style = MaterialTheme.typography.titleMedium,
                                color = BlancoTexto
                            )
                            Text(
                                text = "Tel: $telContacto",
                                style = MaterialTheme.typography.bodyMedium,
                                color = BlancoTexto.copy(alpha = 0.9f)
                            )
                        }
                    }
                    Spacer(modifier = Modifier.height(12.dp))
                    BotonNaranja(
                        texto = "LLAMAR A CONTACTO DE EMERGENCIA",
                        icono = Icons.Default.Call,
                        colorFondo = RojoEmergencia,
                        modifier = Modifier.fillMaxWidth(),
                        alHacerClic = {
                            val intentLlamada = Intent(Intent.ACTION_DIAL, Uri.parse("tel:$telContacto"))
                            contexto.startActivity(intentLlamada)
                        }
                    )
                }
            }

            item {
                TarjetaMotoHelp(alHacerClic = alIrAMiMotocicleta) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        IconoCircularNaranja(icono = Icons.Default.DirectionsBike)
                        Spacer(modifier = Modifier.width(12.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "Motocicleta vinculada",
                                style = MaterialTheme.typography.labelMedium,
                                color = GrisTextoSecundario
                            )
                            Text(
                                text = motocicleta?.let { "${it.marca} ${it.modelo} (${it.anio})" }
                                    ?: "Sin registrar",
                                style = MaterialTheme.typography.titleMedium,
                                color = BlancoTexto
                            )
                        }
                    }
                }
            }

            item {
                EncabezadoSeccion(
                    titulo = "Consejos de seguridad vial",
                    subtitulo = "Recomendaciones esenciales antes de salir a ruta"
                )
                Spacer(modifier = Modifier.height(8.dp))
                ContenedorFragmentoConsejos()
            }

            item {
                BotonSecundario(
                    texto = "Cerrar sesión",
                    icono = Icons.AutoMirrored.Filled.ExitToApp,
                    modifier = Modifier.fillMaxWidth(),
                    alHacerClic = {
                        controlador.cambiarEstadoSesion(false)
                        Toast.makeText(contexto, "Sesión cerrada", Toast.LENGTH_SHORT).show()
                    }
                )
            }
        }
    }

    if (mostrarDialogoEditar && datosPerfil != null) {
        DialogoEditarPerfil(
            perfilActual = datosPerfil,
            alCerrar = { mostrarDialogoEditar = false },
            alGuardar = { nombre, correo, ciudad, telPersonal, nombreEmergencia, telEmergencia ->
                controlador.actualizarPerfil(
                    nombre = nombre,
                    correo = correo,
                    ciudad = ciudad,
                    telefonoPersonal = telPersonal,
                    nombreContactoEmergencia = nombreEmergencia,
                    telefonoContactoEmergencia = telEmergencia
                )
                mostrarDialogoEditar = false
                Toast.makeText(contexto, "Perfil actualizado correctamente", Toast.LENGTH_SHORT).show()
            }
        )
    }
}

@Composable
private fun ContenedorFragmentoConsejos() {
    val contexto = LocalContext.current
    val idContenedor = rememberSaveable { View.generateViewId() }

    AndroidView(
        modifier = Modifier.fillMaxWidth(),
        factory = { ctx ->
            FragmentContainerView(ctx).apply {
                id = idContenedor
                val actividad = contexto as? FragmentActivity
                if (actividad != null && actividad.supportFragmentManager.findFragmentById(idContenedor) == null) {
                    actividad.supportFragmentManager.commit {
                        replace(idContenedor, FragmentoConsejosViales())
                    }
                }
            }
        }
    )
}

@Composable
private fun FilaDatoPerfil(
    icono: androidx.compose.ui.graphics.vector.ImageVector,
    texto: String
) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Icon(
            imageVector = icono,
            contentDescription = null,
            tint = NaranjaPrincipal,
            modifier = Modifier.size(18.dp)
        )
        Spacer(modifier = Modifier.width(8.dp))
        Text(
            text = texto,
            style = MaterialTheme.typography.bodyMedium,
            color = BlancoTexto
        )
    }
}

@Composable
private fun PantallaInicioSesionLocal(
    correoGuardado: String,
    alIniciarSesion: () -> Unit
) {
    var correo by remember { mutableStateOf(correoGuardado) }
    var contrasena by remember { mutableStateOf("123456") }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(24.dp),
        contentAlignment = Alignment.Center
    ) {
        TarjetaMotoHelp {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                IconoCircularNaranja(icono = Icons.Default.DirectionsBike)
                Spacer(modifier = Modifier.height(12.dp))
                Text(
                    text = "Bienvenido a MotoHelp",
                    style = MaterialTheme.typography.headlineMedium,
                    color = BlancoTexto
                )
                Text(
                    text = "Inicia sesión para acceder a tu perfil y motocicleta",
                    style = MaterialTheme.typography.bodyMedium,
                    color = GrisTextoSecundario
                )
                Spacer(modifier = Modifier.height(16.dp))
                OutlinedTextField(
                    value = correo,
                    onValueChange = { correo = it },
                    modifier = Modifier.fillMaxWidth(),
                    label = { Text("Correo electrónico") },
                    singleLine = true,
                    shape = RoundedCornerShape(12.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = NaranjaPrincipal,
                        unfocusedBorderColor = GrisBorde,
                        focusedTextColor = BlancoTexto,
                        unfocusedTextColor = BlancoTexto
                    )
                )
                Spacer(modifier = Modifier.height(10.dp))
                OutlinedTextField(
                    value = contrasena,
                    onValueChange = { contrasena = it },
                    modifier = Modifier.fillMaxWidth(),
                    label = { Text("Contraseña") },
                    singleLine = true,
                    shape = RoundedCornerShape(12.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = NaranjaPrincipal,
                        unfocusedBorderColor = GrisBorde,
                        focusedTextColor = BlancoTexto,
                        unfocusedTextColor = BlancoTexto
                    )
                )
                Spacer(modifier = Modifier.height(16.dp))
                BotonNaranja(
                    texto = "INICIAR SESIÓN",
                    icono = Icons.AutoMirrored.Filled.Login,
                    modifier = Modifier.fillMaxWidth(),
                    alHacerClic = alIniciarSesion
                )
            }
        }
    }
}

@Composable
private fun DialogoEditarPerfil(
    perfilActual: EntidadPerfilUsuario,
    alCerrar: () -> Unit,
    alGuardar: (String, String, String, String, String, String) -> Unit
) {
    var nombre by remember { mutableStateOf(perfilActual.nombre) }
    var correo by remember { mutableStateOf(perfilActual.correo) }
    var ciudad by remember { mutableStateOf(perfilActual.ciudad) }
    var telefonoPersonal by remember { mutableStateOf(perfilActual.telefonoPersonal) }
    var nombreEmergencia by remember { mutableStateOf(perfilActual.nombreContactoEmergencia) }
    var telEmergencia by remember { mutableStateOf(perfilActual.telefonoContactoEmergencia) }

    AlertDialog(
        onDismissRequest = alCerrar,
        containerColor = GrisTarjeta,
        title = {
            Text(
                text = "Editar Perfil",
                style = MaterialTheme.typography.titleLarge,
                color = BlancoTexto
            )
        },
        text = {
            Column(
                modifier = Modifier.verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                CampoPerfilDialogo(valor = nombre, alCambiar = { nombre = it }, etiqueta = "Nombre completo")
                CampoPerfilDialogo(valor = correo, alCambiar = { correo = it }, etiqueta = "Correo electrónico")
                CampoPerfilDialogo(valor = ciudad, alCambiar = { ciudad = it }, etiqueta = "Ciudad")
                CampoPerfilDialogo(valor = telefonoPersonal, alCambiar = { telefonoPersonal = it }, etiqueta = "Teléfono personal")
                CampoPerfilDialogo(valor = nombreEmergencia, alCambiar = { nombreEmergencia = it }, etiqueta = "Contacto de emergencia")
                CampoPerfilDialogo(valor = telEmergencia, alCambiar = { telEmergencia = it }, etiqueta = "Teléfono de emergencia")
            }
        },
        confirmButton = {
            TextButton(
                onClick = {
                    if (nombre.isNotBlank()) {
                        alGuardar(
                            nombre.trim(),
                            correo.trim(),
                            ciudad.trim(),
                            telefonoPersonal.trim(),
                            nombreEmergencia.trim(),
                            telEmergencia.trim()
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
private fun CampoPerfilDialogo(
    valor: String,
    alCambiar: (String) -> Unit,
    etiqueta: String
) {
    OutlinedTextField(
        value = valor,
        onValueChange = alCambiar,
        modifier = Modifier.fillMaxWidth(),
        label = { Text(etiqueta) },
        singleLine = true,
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