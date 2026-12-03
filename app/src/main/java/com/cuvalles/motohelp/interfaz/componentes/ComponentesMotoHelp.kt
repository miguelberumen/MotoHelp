package com.cuvalles.motohelp.interfaz.componentes

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.cuvalles.motohelp.interfaz.tema.BlancoTexto
import com.cuvalles.motohelp.interfaz.tema.GrisBorde
import com.cuvalles.motohelp.interfaz.tema.GrisSuperficie
import com.cuvalles.motohelp.interfaz.tema.GrisTarjeta
import com.cuvalles.motohelp.interfaz.tema.GrisTextoSecundario
import com.cuvalles.motohelp.interfaz.tema.NaranjaContenedor
import com.cuvalles.motohelp.interfaz.tema.NaranjaPrincipal
import com.cuvalles.motohelp.interfaz.tema.NaranjaSuave

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BarraSuperiorMotoHelp(
    titulo: String,
    mostrarRegresar: Boolean = false,
    alRegresar: () -> Unit = {},
    accionDerecha: @Composable () -> Unit = {}
) {
    TopAppBar(
        title = {
            Text(
                text = titulo,
                style = MaterialTheme.typography.titleLarge,
                color = BlancoTexto
            )
        },
        navigationIcon = {
            if (mostrarRegresar) {
                IconButton(onClick = alRegresar) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "Regresar",
                        tint = BlancoTexto
                    )
                }
            }
        },
        actions = { accionDerecha() },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = GrisSuperficie,
            titleContentColor = BlancoTexto
        )
    )
}

@Composable
fun TarjetaMotoHelp(
    modifier: Modifier = Modifier,
    colorFondo: Color = GrisTarjeta,
    colorBorde: Color = GrisBorde,
    alHacerClic: (() -> Unit)? = null,
    contenido: @Composable ColumnScope.() -> Unit
) {
    val modificadorFinal = if (alHacerClic != null) {
        modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .clickable { alHacerClic() }
    } else {
        modifier.fillMaxWidth()
    }

    Card(
        modifier = modificadorFinal,
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = colorFondo),
        border = BorderStroke(1.dp, colorBorde)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            content = contenido
        )
    }
}

@Composable
fun BotonNaranja(
    texto: String,
    alHacerClic: () -> Unit,
    modifier: Modifier = Modifier,
    icono: ImageVector? = null,
    colorFondo: Color = NaranjaPrincipal,
    habilitado: Boolean = true
) {
    Button(
        onClick = alHacerClic,
        modifier = modifier.height(50.dp),
        enabled = habilitado,
        shape = RoundedCornerShape(14.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = colorFondo,
            contentColor = BlancoTexto
        )
    ) {
        if (icono != null) {
            Icon(
                imageVector = icono,
                contentDescription = null,
                modifier = Modifier.size(20.dp)
            )
            Spacer(modifier = Modifier.width(8.dp))
        }
        Text(
            text = texto,
            style = MaterialTheme.typography.labelLarge
        )
    }
}

@Composable
fun BotonSecundario(
    texto: String,
    alHacerClic: () -> Unit,
    modifier: Modifier = Modifier,
    icono: ImageVector? = null
) {
    OutlinedButton(
        onClick = alHacerClic,
        modifier = modifier.height(48.dp),
        shape = RoundedCornerShape(14.dp),
        border = BorderStroke(1.dp, NaranjaPrincipal),
        colors = ButtonDefaults.outlinedButtonColors(
            contentColor = NaranjaSuave
        )
    ) {
        if (icono != null) {
            Icon(
                imageVector = icono,
                contentDescription = null,
                modifier = Modifier.size(18.dp)
            )
            Spacer(modifier = Modifier.width(8.dp))
        }
        Text(
            text = texto,
            style = MaterialTheme.typography.labelLarge,
            color = NaranjaSuave
        )
    }
}

@Composable
fun BarraBusquedaMotoHelp(
    textoBusqueda: String,
    alCambiarTexto: (String) -> Unit,
    marcador: String,
    modifier: Modifier = Modifier
) {
    OutlinedTextField(
        value = textoBusqueda,
        onValueChange = alCambiarTexto,
        modifier = modifier.fillMaxWidth(),
        placeholder = {
            Text(text = marcador, color = GrisTextoSecundario)
        },
        leadingIcon = {
            Icon(
                imageVector = Icons.Default.Search,
                contentDescription = "Buscar",
                tint = NaranjaPrincipal
            )
        },
        singleLine = true,
        shape = RoundedCornerShape(14.dp),
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = NaranjaPrincipal,
            unfocusedBorderColor = GrisBorde,
            focusedContainerColor = GrisTarjeta,
            unfocusedContainerColor = GrisTarjeta,
            focusedTextColor = BlancoTexto,
            unfocusedTextColor = BlancoTexto,
            cursorColor = NaranjaPrincipal
        )
    )
}

@Composable
fun FilaFiltrosMotoHelp(
    opciones: List<String>,
    opcionSeleccionada: String,
    alSeleccionar: (String) -> Unit
) {
    LazyRow(
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        contentPadding = PaddingValues(vertical = 4.dp)
    ) {
        items(opciones) { opcion ->
            val seleccionada = opcion == opcionSeleccionada
            FilterChip(
                selected = seleccionada,
                onClick = { alSeleccionar(opcion) },
                label = {
                    Text(
                        text = opcion,
                        fontWeight = if (seleccionada) FontWeight.Bold else FontWeight.Normal
                    )
                },
                shape = RoundedCornerShape(12.dp),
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
}

@Composable
fun EncabezadoSeccion(
    titulo: String,
    subtitulo: String? = null
) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Text(
            text = titulo,
            style = MaterialTheme.typography.titleLarge,
            color = BlancoTexto
        )
        if (subtitulo != null) {
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = subtitulo,
                style = MaterialTheme.typography.bodyMedium,
                color = GrisTextoSecundario
            )
        }
    }
}

@Composable
fun IconoCircularNaranja(
    icono: ImageVector,
    colorFondo: Color = NaranjaContenedor,
    colorIcono: Color = NaranjaPrincipal
) {
    Box(
        modifier = Modifier
            .size(44.dp)
            .clip(CircleShape)
            .background(colorFondo),
        contentAlignment = Alignment.Center
    ) {
        Icon(
            imageVector = icono,
            contentDescription = null,
            tint = colorIcono,
            modifier = Modifier.size(22.dp)
        )
    }
}