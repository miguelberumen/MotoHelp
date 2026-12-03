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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ChatBubbleOutline
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberModalBottomSheetState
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
import com.cuvalles.motohelp.datos.local.EntidadPublicacion
import com.cuvalles.motohelp.interfaz.componentes.BarraSuperiorMotoHelp
import com.cuvalles.motohelp.interfaz.componentes.FilaFiltrosMotoHelp
import com.cuvalles.motohelp.interfaz.componentes.TarjetaMotoHelp
import com.cuvalles.motohelp.interfaz.tema.BlancoTexto
import com.cuvalles.motohelp.interfaz.tema.GrisBorde
import com.cuvalles.motohelp.interfaz.tema.GrisTarjeta
import com.cuvalles.motohelp.interfaz.tema.GrisTextoSecundario
import com.cuvalles.motohelp.interfaz.tema.NaranjaContenedor
import com.cuvalles.motohelp.interfaz.tema.NaranjaPrincipal
import com.cuvalles.motohelp.interfaz.tema.NaranjaSuave
import com.cuvalles.motohelp.interfaz.tema.RojoEmergencia

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaComunidad(
    controlador: ControladorMotoHelp
) {
    val contexto = LocalContext.current
    val listaPublicaciones by controlador.listaPublicaciones.collectAsState()

    val categorias = listOf(
        "Todas",
        "Rutas y Salidas",
        "Consejos Mecánicos",
        "Talleres Recomendados",
        "Seguridad Vial"
    )
    var categoriaSeleccionada by remember { mutableStateOf("Todas") }
    var mostrarDialogoPublicar by remember { mutableStateOf(false) }
    var publicacionParaComentar by remember { mutableStateOf<EntidadPublicacion?>(null) }

    val publicacionesFiltradas = listaPublicaciones.filter { pub ->
        categoriaSeleccionada == "Todas" || pub.categoria == categoriaSeleccionada
    }

    Scaffold(
        topBar = {
            BarraSuperiorMotoHelp(titulo = "Comunidad Motociclista")
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = { mostrarDialogoPublicar = true },
                containerColor = NaranjaPrincipal,
                contentColor = BlancoTexto
            ) {
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = "Nueva publicación"
                )
            }
        },
        containerColor = MaterialTheme.colorScheme.background
    ) { paddingInterno ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingInterno)
                .background(MaterialTheme.colorScheme.background),
            contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 12.dp, bottom = 84.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                FilaFiltrosMotoHelp(
                    opciones = categorias,
                    opcionSeleccionada = categoriaSeleccionada,
                    alSeleccionar = { categoriaSeleccionada = it }
                )
            }

            if (publicacionesFiltradas.isEmpty()) {
                item {
                    TarjetaMotoHelp {
                        Text(
                            text = "No hay publicaciones en esta categoría todavía. ¡Sé el primero en compartir!",
                            style = MaterialTheme.typography.bodyMedium,
                            color = GrisTextoSecundario
                        )
                    }
                }
            } else {
                items(publicacionesFiltradas, key = { it.id }) { publicacion ->
                    TarjetaPublicacionItem(
                        publicacion = publicacion,
                        alDarMeGusta = { controlador.alternarMeGusta(publicacion) },
                        alAbrirComentarios = { publicacionParaComentar = publicacion }
                    )
                }
            }
        }
    }

    if (mostrarDialogoPublicar) {
        DialogoNuevaPublicacion(
            alCerrar = { mostrarDialogoPublicar = false },
            alPublicar = { categoria, contenido ->
                controlador.crearPublicacion(categoria, contenido)
                mostrarDialogoPublicar = false
                Toast.makeText(contexto, "Publicación compartida en la comunidad", Toast.LENGTH_SHORT).show()
            }
        )
    }

    val pubActiva = publicacionParaComentar
    if (pubActiva != null) {
        HojaComentarios(
            publicacion = pubActiva,
            controlador = controlador,
            alCerrar = { publicacionParaComentar = null }
        )
    }
}

@Composable
private fun TarjetaPublicacionItem(
    publicacion: EntidadPublicacion,
    alDarMeGusta: () -> Unit,
    alAbrirComentarios: () -> Unit
) {
    TarjetaMotoHelp {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(42.dp)
                    .clip(CircleShape)
                    .background(NaranjaContenedor),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = publicacion.autor.take(1).uppercase(),
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = NaranjaPrincipal
                )
            }
            Spacer(modifier = Modifier.width(10.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = publicacion.autor,
                    style = MaterialTheme.typography.titleMedium,
                    color = BlancoTexto
                )
                Text(
                    text = "${publicacion.motocicletaAutor} • ${publicacion.fecha}",
                    style = MaterialTheme.typography.bodyMedium,
                    color = GrisTextoSecundario
                )
            }
        }

        Spacer(modifier = Modifier.height(10.dp))
        Box(
            modifier = Modifier
                .clip(RoundedCornerShape(8.dp))
                .background(NaranjaContenedor)
                .padding(horizontal = 8.dp, vertical = 4.dp)
        ) {
            Text(
                text = publicacion.categoria,
                style = MaterialTheme.typography.labelMedium,
                fontWeight = FontWeight.SemiBold,
                color = NaranjaSuave
            )
        }

        Spacer(modifier = Modifier.height(10.dp))
        Text(
            text = publicacion.contenido,
            style = MaterialTheme.typography.bodyLarge,
            color = BlancoTexto
        )

        Spacer(modifier = Modifier.height(12.dp))
        HorizontalDivider(color = GrisBorde)
        Spacer(modifier = Modifier.height(4.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            TextButton(onClick = alDarMeGusta) {
                Icon(
                    imageVector = if (publicacion.dioMeGusta) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                    contentDescription = "Me gusta",
                    tint = if (publicacion.dioMeGusta) RojoEmergencia else GrisTextoSecundario,
                    modifier = Modifier.size(20.dp)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = "${publicacion.meGusta} Me gusta",
                    color = if (publicacion.dioMeGusta) BlancoTexto else GrisTextoSecundario
                )
            }

            TextButton(onClick = alAbrirComentarios) {
                Icon(
                    imageVector = Icons.Default.ChatBubbleOutline,
                    contentDescription = "Comentarios",
                    tint = NaranjaPrincipal,
                    modifier = Modifier.size(20.dp)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = "Comentarios",
                    color = GrisTextoSecundario
                )
            }
        }
    }
}

@Composable
private fun DialogoNuevaPublicacion(
    alCerrar: () -> Unit,
    alPublicar: (String, String) -> Unit
) {
    val categoriasDisponibles = listOf(
        "Rutas y Salidas",
        "Consejos Mecánicos",
        "Talleres Recomendados",
        "Seguridad Vial"
    )
    var categoriaElegida by remember { mutableStateOf(categoriasDisponibles.first()) }
    var textoPublicacion by remember { mutableStateOf("") }

    AlertDialog(
        onDismissRequest = alCerrar,
        containerColor = GrisTarjeta,
        title = {
            Text(
                text = "Nueva publicación",
                style = MaterialTheme.typography.titleLarge,
                color = BlancoTexto
            )
        },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text(
                    text = "Selecciona una categoría:",
                    style = MaterialTheme.typography.bodyMedium,
                    color = GrisTextoSecundario
                )
                FilaFiltrosMotoHelp(
                    opciones = categoriasDisponibles,
                    opcionSeleccionada = categoriaElegida,
                    alSeleccionar = { categoriaElegida = it }
                )
                OutlinedTextField(
                    value = textoPublicacion,
                    onValueChange = { textoPublicacion = it },
                    modifier = Modifier.fillMaxWidth(),
                    placeholder = { Text("Comparte una ruta, consejo o recomendación...") },
                    minLines = 3,
                    shape = RoundedCornerShape(12.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = NaranjaPrincipal,
                        unfocusedBorderColor = GrisBorde,
                        focusedTextColor = BlancoTexto,
                        unfocusedTextColor = BlancoTexto,
                        cursorColor = NaranjaPrincipal
                    )
                )
            }
        },
        confirmButton = {
            TextButton(
                onClick = {
                    if (textoPublicacion.isNotBlank()) {
                        alPublicar(categoriaElegida, textoPublicacion.trim())
                    }
                }
            ) {
                Text(
                    text = "Publicar",
                    color = NaranjaPrincipal,
                    fontWeight = FontWeight.Bold
                )
            }
        },
        dismissButton = {
            TextButton(onClick = alCerrar) {
                Text(text = "Cancelar", color = GrisTextoSecundario)
            }
        }
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun HojaComentarios(
    publicacion: EntidadPublicacion,
    controlador: ControladorMotoHelp,
    alCerrar: () -> Unit
) {
    val contexto = LocalContext.current
    val estadoHoja = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    val comentarios by controlador.obtenerComentarios(publicacion.id).collectAsState(initial = emptyList())
    var nuevoComentario by remember { mutableStateOf("") }

    ModalBottomSheet(
        onDismissRequest = alCerrar,
        sheetState = estadoHoja,
        containerColor = GrisTarjeta
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 8.dp)
        ) {
            Text(
                text = "Comentarios (${comentarios.size})",
                style = MaterialTheme.typography.titleLarge,
                color = BlancoTexto
            )
            Spacer(modifier = Modifier.height(12.dp))

            if (comentarios.isEmpty()) {
                Text(
                    text = "Aún no hay comentarios. ¡Escribe el primero!",
                    style = MaterialTheme.typography.bodyMedium,
                    color = GrisTextoSecundario,
                    modifier = Modifier.padding(vertical = 16.dp)
                )
            } else {
                LazyColumn(
                    modifier = Modifier.height(240.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(comentarios) { comentario ->
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(12.dp))
                                .background(MaterialTheme.colorScheme.background)
                                .padding(12.dp)
                        ) {
                            Column {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Text(
                                        text = comentario.autor,
                                        style = MaterialTheme.typography.labelLarge,
                                        color = NaranjaSuave
                                    )
                                    Text(
                                        text = comentario.fecha,
                                        style = MaterialTheme.typography.labelMedium,
                                        color = GrisTextoSecundario
                                    )
                                }
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = comentario.texto,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = BlancoTexto
                                )
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                OutlinedTextField(
                    value = nuevoComentario,
                    onValueChange = { nuevoComentario = it },
                    modifier = Modifier.weight(1f),
                    placeholder = { Text("Escribe un comentario...") },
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
                Spacer(modifier = Modifier.width(8.dp))
                IconButton(
                    onClick = {
                        if (nuevoComentario.isNotBlank()) {
                            controlador.agregarComentario(publicacion.id, nuevoComentario.trim())
                            nuevoComentario = ""
                            Toast.makeText(contexto, "Comentario agregado", Toast.LENGTH_SHORT).show()
                        }
                    }
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.Send,
                        contentDescription = "Enviar",
                        tint = NaranjaPrincipal
                    )
                }
            }
            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}