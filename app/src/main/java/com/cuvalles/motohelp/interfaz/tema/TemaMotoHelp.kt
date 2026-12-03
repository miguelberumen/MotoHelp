package com.cuvalles.motohelp.interfaz.tema

import android.app.Activity
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

private val EsquemaColoresOscuro = darkColorScheme(
    primary = NaranjaPrincipal,
    onPrimary = BlancoTexto,
    primaryContainer = NaranjaContenedor,
    onPrimaryContainer = NaranjaSuave,
    secondary = NaranjaSuave,
    onSecondary = NegroFondo,
    background = NegroFondo,
    onBackground = BlancoTexto,
    surface = GrisSuperficie,
    onSurface = BlancoTexto,
    surfaceVariant = GrisTarjeta,
    onSurfaceVariant = GrisTextoSecundario,
    outline = GrisBorde,
    error = RojoEmergencia,
    onError = BlancoTexto,
    errorContainer = RojoContenedor
)

@Composable
fun TemaMotoHelp(
    contenido: @Composable () -> Unit
) {
    val vista = LocalView.current
    if (!vista.isInEditMode) {
        SideEffect {
            val ventana = (vista.context as Activity).window
            ventana.statusBarColor = NegroFondo.toArgb()
            ventana.navigationBarColor = GrisSuperficie.toArgb()
            WindowCompat.getInsetsController(ventana, vista).isAppearanceLightStatusBars = false
            WindowCompat.getInsetsController(ventana, vista).isAppearanceLightNavigationBars = false
        }
    }

    MaterialTheme(
        colorScheme = EsquemaColoresOscuro,
        typography = TipografiaMotoHelp,
        content = contenido
    )
}