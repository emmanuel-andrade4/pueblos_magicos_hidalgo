package com.pueblosmagicoshidalgo.guia.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import com.pueblosmagicoshidalgo.guia.data.ModoTema

private val EsquemaClaro = lightColorScheme(
    primary = RosaPrimario,
    onPrimary = Color.White,
    primaryContainer = RosaClaro,
    onPrimaryContainer = Color(0xFF3E001D),
    secondary = VerdeMaguey,
    onSecondary = Color.White,
    secondaryContainer = VerdeMagueyClaro,
    onSecondaryContainer = Color(0xFF00210C),
    tertiary = Ocre,
    onTertiary = Color.White,
    tertiaryContainer = OcreClaro,
    onTertiaryContainer = Color(0xFF271900),
    background = FondoClaro,
    surface = FondoClaro,
    surfaceVariant = SuperficieVarianteClaro,
)

private val EsquemaOscuro = darkColorScheme(
    primary = RosaPrimarioOscuro,
    onPrimary = Color(0xFF63003A),
    primaryContainer = RosaOscuroContenedor,
    onPrimaryContainer = RosaClaro,
    secondary = VerdeMagueyOscuro,
    onSecondary = Color(0xFF113820),
    secondaryContainer = VerdeContenedorOscuro,
    onSecondaryContainer = VerdeMagueyClaro,
    tertiary = OcreOscuro,
    onTertiary = Color(0xFF422C00),
    tertiaryContainer = OcreContenedorOscuro,
    onTertiaryContainer = OcreClaro,
    background = FondoOscuro,
    surface = FondoOscuro,
    surfaceVariant = SuperficieVarianteOscuro,
)

@Composable
fun PueblosTheme(
    modoTema: ModoTema = ModoTema.SISTEMA,
    content: @Composable () -> Unit,
) {
    val oscuro = when (modoTema) {
        ModoTema.SISTEMA -> isSystemInDarkTheme()
        ModoTema.CLARO -> false
        ModoTema.OSCURO -> true
    }
    MaterialTheme(
        colorScheme = if (oscuro) EsquemaOscuro else EsquemaClaro,
        typography = Tipografia,
        content = content,
    )
}
