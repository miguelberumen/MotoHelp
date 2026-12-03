package com.cuvalles.motohelp.interfaz.pantallas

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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.DirectionsBike
import androidx.compose.material.icons.filled.Explore
import androidx.compose.material.icons.filled.NotificationsActive
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.ShoppingBag
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.cuvalles.motohelp.controladores.ControladorMotoHelp
import com.cuvalles.motohelp.interfaz.componentes.BotonNaranja
import com.cuvalles.motohelp.interfaz.componentes.EncabezadoSeccion
import com.cuvalles.motohelp.interfaz.componentes.IconoCircularNaranja
import com.cuvalles.motohelp.interfaz.componentes.TarjetaMotoHelp
import com.cuvalles.motohelp.interfaz.tema.AmarilloAlerta
import com.cuvalles.motohelp.interfaz.tema.BlancoTexto
import com.cuvalles.motohelp.interfaz.tema.GrisBorde
import com.cuvalles.motohelp.interfaz.tema.GrisTextoSecundario
import com.cuvalles.motohelp.interfaz.tema.NaranjaContenedor
import com.cuvalles.motohelp.interfaz.tema.NaranjaPrincipal
import com.cuvalles.motohelp.interfaz.tema.NaranjaSuave
import com.cuvalles.motohelp.interfaz.tema.RojoContenedor
import com.cuvalles.motohelp.interfaz.tema.RojoEmergencia
import com.cuvalles.motohelp.interfaz.tema.VerdeExito

@Composable
fun PantallaInicio(
    controlador: ControladorMotoHelp,
    alIrAEmergencias: () -> Unit,
    alIrATalleres: () -> Unit,
    alIrARutas: () -> Unit,
    alIrARefacciones: () -> Unit,
    alIrAMiMotocicleta: () -> Unit
) {
    val perfil by controlador.perfilUsuario.collectAsState()
    val motocicleta by controlador.motocicleta.collectAsState()
    val emergencias by controlador.listaEmergencias.collectAsState()

    val nombreUsuario = perfil?.nombre?.substringBefore(" ") ?: "Piloto"
    val emergenciaActiva = emergencias.firstOrNull { it.estado != "Finalizada" }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = "Hola, $nombreUsuario",
                        style = MaterialTheme.typography.headlineMedium,
                        color = BlancoTexto
                    )
                    Text(
                        text = "MotoHelp • Asistencia y ruta segura",
                        style = MaterialTheme.typography.bodyMedium,
                        color = GrisTextoSecundario
                    )
                }
                Box(
                    modifier = Modifier
                        .size(46.dp)
                        .clip(CircleShape)
                        .background(NaranjaContenedor),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.DirectionsBike,
                        contentDescription = "MotoHelp",
                        tint = NaranjaPrincipal,
                        modifier = Modifier.size(26.dp)
                    )
                }
            }
        }

        if (emergenciaActiva != null) {
            item {
                TarjetaMotoHelp(
                    colorFondo = NaranjaContenedor,
                    colorBorde = NaranjaPrincipal,
                    alHacerClic = alIrAEmergencias
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        IconoCircularNaranja(
                            icono = Icons.Default.NotificationsActive,
                            colorFondo = NaranjaPrincipal,
                            colorIcono = BlancoTexto
                        )
                        Spacer(modifier = Modifier.width(12.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "Asistencia en curso: ${emergenciaActiva.estado}",
                                style = MaterialTheme.typography.titleMedium,
                                color = BlancoTexto
                            )
                            Text(
                                text = "${emergenciaActiva.tipoProblema} • Toca para ver seguimiento",
                                style = MaterialTheme.typography.bodyMedium,
                                color = NaranjaSuave
                            )
                        }
                    }
                }
            }
        }

        item {
            TarjetaMotoHelp(
                colorFondo = RojoContenedor,
                colorBorde = RojoEmergencia
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconoCircularNaranja(
                        icono = Icons.Default.Warning,
                        colorFondo = RojoEmergencia,
                        colorIcono = BlancoTexto
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "¿Problemas en el camino?",
                            style = MaterialTheme.typography.titleLarge,
                            color = BlancoTexto
                        )
                        Text(
                            text = "Solicita mecánico, grúa o auxilio vial inmediato.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = BlancoTexto.copy(alpha = 0.85f)
                        )
                    }
                }
                Spacer(modifier = Modifier.height(14.dp))
                BotonNaranja(
                    texto = "SOLICITAR ASISTENCIA VIAL",
                    alHacerClic = alIrAEmergencias,
                    modifier = Modifier.fillMaxWidth(),
                    icono = Icons.Default.Warning,
                    colorFondo = RojoEmergencia
                )
            }
        }

        item {
            EncabezadoSeccion(
                titulo = "Mi Motocicleta",
                subtitulo = "Estado actual y próximo mantenimiento"
            )
            Spacer(modifier = Modifier.height(8.dp))
            TarjetaMotoHelp(alHacerClic = alIrAMiMotocicleta) {
                if (motocicleta != null) {
                    val moto = motocicleta!!
                    val kmRestantes = (moto.kilometrajeProximoServicio - moto.kilometrajeActual).coerceAtLeast(0)
                    val progreso = (moto.kilometrajeActual.toFloat() / moto.kilometrajeProximoServicio.coerceAtLeast(1)).coerceIn(0f, 1f)
                    val colorEstado = when {
                        kmRestantes <= 300 -> RojoEmergencia
                        kmRestantes <= 800 -> AmarilloAlerta
                        else -> VerdeExito
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Text(
                                text = "${moto.marca} ${moto.modelo}",
                                style = MaterialTheme.typography.titleLarge,
                                color = BlancoTexto
                            )
                            Text(
                                text = "Año ${moto.anio} • ${moto.cilindrada} cc",
                                style = MaterialTheme.typography.bodyMedium,
                                color = GrisTextoSecundario
                            )
                        }
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(10.dp))
                                .background(NaranjaContenedor)
                                .padding(horizontal = 10.dp, vertical = 6.dp)
                        ) {
                            Text(
                                text = "${moto.kilometrajeActual} km",
                                style = MaterialTheme.typography.labelLarge,
                                color = NaranjaSuave
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(14.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = "Próximo servicio: ${moto.kilometrajeProximoServicio} km",
                            style = MaterialTheme.typography.bodyMedium,
                            color = GrisTextoSecundario
                        )
                        Text(
                            text = "Faltan $kmRestantes km",
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.Bold,
                            color = colorEstado
                        )
                    }

                    Spacer(modifier = Modifier.height(6.dp))

                    LinearProgressIndicator(
                        progress = { progreso },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(8.dp)
                            .clip(CircleShape),
                        color = NaranjaPrincipal,
                        trackColor = GrisBorde
                    )
                } else {
                    Text(
                        text = "Registra tu motocicleta para controlar servicios y kilometraje.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = GrisTextoSecundario
                    )
                }
            }
        }

        item {
            EncabezadoSeccion(
                titulo = "Accesos Rápidos",
                subtitulo = "Herramientas para tu rodada"
            )
            Spacer(modifier = Modifier.height(8.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                TarjetaAccesoRapido(
                    titulo = "Refacciones",
                    subtitulo = "Catálogo y equipo",
                    icono = Icons.Default.ShoppingBag,
                    alHacerClic = alIrARefacciones,
                    modifier = Modifier.weight(1f)
                )
                TarjetaAccesoRapido(
                    titulo = "Mi Moto",
                    subtitulo = "Bitácora y gastos",
                    icono = Icons.Default.Settings,
                    alHacerClic = alIrAMiMotocicleta,
                    modifier = Modifier.weight(1f)
                )
            }
            Spacer(modifier = Modifier.height(12.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                TarjetaAccesoRapido(
                    titulo = "Talleres",
                    subtitulo = "Mecánicos cerca",
                    icono = Icons.Default.Build,
                    alHacerClic = alIrATalleres,
                    modifier = Modifier.weight(1f)
                )
                TarjetaAccesoRapido(
                    titulo = "Rutas",
                    subtitulo = "Destinos biker",
                    icono = Icons.Default.Explore,
                    alHacerClic = alIrARutas,
                    modifier = Modifier.weight(1f)
                )
            }
        }
    }
}

@Composable
private fun TarjetaAccesoRapido(
    titulo: String,
    subtitulo: String,
    icono: ImageVector,
    alHacerClic: () -> Unit,
    modifier: Modifier = Modifier
) {
    TarjetaMotoHelp(
        modifier = modifier,
        alHacerClic = alHacerClic
    ) {
        IconoCircularNaranja(icono = icono)
        Spacer(modifier = Modifier.height(12.dp))
        Text(
            text = titulo,
            style = MaterialTheme.typography.titleMedium,
            color = BlancoTexto
        )
        Text(
            text = subtitulo,
            style = MaterialTheme.typography.bodyMedium,
            color = GrisTextoSecundario
        )
    }
}