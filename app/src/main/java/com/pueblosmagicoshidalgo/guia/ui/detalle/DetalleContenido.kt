package com.pueblosmagicoshidalgo.guia.ui.detalle

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.LinkAnnotation
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextLinkStyles
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.withLink
import androidx.compose.ui.unit.dp
import com.pueblosmagicoshidalgo.guia.R
import com.pueblosmagicoshidalgo.guia.data.Pueblo
import com.pueblosmagicoshidalgo.guia.ui.componentes.IlustracionPueblo

/** Contenido del detalle. Se reutiliza en la pantalla de detalle (teléfono) y en el panel derecho (tablet). */
@Composable
fun DetalleContenido(
    pueblo: Pueblo,
    onFavoritoClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
            .widthIn(max = 720.dp)
            .testTag("detalle_${pueblo.id}"),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        IlustracionPueblo(
            indicePaleta = pueblo.colorIlustracion,
            descripcion = stringResource(R.string.ilustracion_de, pueblo.nombre),
            modifier = Modifier.fillMaxWidth().height(200.dp).clip(RoundedCornerShape(16.dp)),
        )
        Text(
            stringResource(R.string.nota_ilustracion),
            style = MaterialTheme.typography.labelSmall,
        )
        Row(Modifier.fillMaxWidth()) {
            Column(Modifier.weight(1f)) {
                Text(pueblo.nombre, style = MaterialTheme.typography.headlineMedium)
                Text(
                    pueblo.anioNombramiento?.let { stringResource(R.string.pueblo_magico_desde, it) }
                        ?: stringResource(R.string.pueblo_magico),
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.secondary,
                )
            }
        }
        FilledTonalButton(onClick = onFavoritoClick, modifier = Modifier.testTag("boton_favorito")) {
            Icon(if (pueblo.esFavorito) Icons.Filled.Favorite else Icons.Filled.FavoriteBorder, contentDescription = null)
            Spacer(Modifier.padding(4.dp))
            Text(stringResource(if (pueblo.esFavorito) R.string.quitar_favorito else R.string.agregar_favorito))
        }

        Seccion(stringResource(R.string.historia)) {
            Text(pueblo.historia, style = MaterialTheme.typography.bodyLarge)
        }
        Seccion(stringResource(R.string.atracciones)) {
            pueblo.listaAtracciones.forEach { Text("• $it", style = MaterialTheme.typography.bodyLarge) }
        }
        Card(
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.tertiaryContainer),
        ) {
            Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(stringResource(R.string.haciendas_pulque), style = MaterialTheme.typography.titleLarge)
                Text(
                    pueblo.haciendasPulque ?: stringResource(R.string.sin_dato_pulque),
                    style = MaterialTheme.typography.bodyLarge,
                )
                Text(stringResource(R.string.aviso_corto_alcohol), style = MaterialTheme.typography.labelMedium)
            }
        }
        Seccion(stringResource(R.string.fuentes)) {
            pueblo.listaFuentes.forEach { url -> EnlaceFuente(url) }
            Text(stringResource(R.string.licencia_textos), style = MaterialTheme.typography.labelSmall)
        }
    }
}

@Composable
private fun Seccion(titulo: String, contenido: @Composable () -> Unit) {
    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
        Text(titulo, style = MaterialTheme.typography.titleLarge)
        contenido()
    }
}

/** Enlace que abre el navegador del teléfono. El app en sí no usa internet. */
@Composable
private fun EnlaceFuente(url: String) {
    val color = MaterialTheme.colorScheme.primary
    Text(
        buildAnnotatedString {
            withLink(
                LinkAnnotation.Url(
                    url,
                    TextLinkStyles(SpanStyle(color = color, textDecoration = TextDecoration.Underline)),
                ),
            ) { append(url) }
        },
        style = MaterialTheme.typography.bodyMedium,
    )
}
