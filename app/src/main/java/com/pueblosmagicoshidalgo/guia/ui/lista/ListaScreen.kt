package com.pueblosmagicoshidalgo.guia.ui.lista

import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.VerticalDivider
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.pueblosmagicoshidalgo.guia.R
import com.pueblosmagicoshidalgo.guia.data.Pueblo
import com.pueblosmagicoshidalgo.guia.ui.componentes.IlustracionPueblo
import com.pueblosmagicoshidalgo.guia.ui.detalle.DetalleContenido

/**
 * Lista de pueblos. En pantallas anchas (tablet, plegable abierto, horizontal)
 * se muestra lista + detalle lado a lado; en teléfono, solo la lista.
 */
@Composable
fun ListaContenido(
    uiState: ListaUiState,
    windowWidthSizeClass: WindowWidthSizeClass,
    onBusquedaCambia: (String) -> Unit,
    onSoloFavoritosCambia: (Boolean) -> Unit,
    onPuebloClick: (Pueblo) -> Unit,
    onFavoritoClick: (Pueblo) -> Unit,
    modifier: Modifier = Modifier,
    contentPadding: PaddingValues = PaddingValues(0.dp),
) {
    val expandido = windowWidthSizeClass == WindowWidthSizeClass.Expanded
    if (expandido) {
        Row(modifier.fillMaxSize().padding(contentPadding)) {
            ListaConBusqueda(
                uiState, onBusquedaCambia, onSoloFavoritosCambia, onPuebloClick, onFavoritoClick,
                seleccionadoId = uiState.seleccionado?.id,
                modifier = Modifier.weight(1f),
            )
            VerticalDivider()
            Box(Modifier.weight(1.4f)) {
                uiState.seleccionado?.let { p ->
                    DetalleContenido(pueblo = p, onFavoritoClick = { onFavoritoClick(p) })
                }
            }
        }
    } else {
        ListaConBusqueda(
            uiState, onBusquedaCambia, onSoloFavoritosCambia, onPuebloClick, onFavoritoClick,
            seleccionadoId = null,
            modifier = modifier.padding(contentPadding),
        )
    }
}

@Composable
private fun ListaConBusqueda(
    uiState: ListaUiState,
    onBusquedaCambia: (String) -> Unit,
    onSoloFavoritosCambia: (Boolean) -> Unit,
    onPuebloClick: (Pueblo) -> Unit,
    onFavoritoClick: (Pueblo) -> Unit,
    seleccionadoId: Int?,
    modifier: Modifier = Modifier,
) {
    Column(modifier.fillMaxSize()) {
        OutlinedTextField(
            value = uiState.busqueda,
            onValueChange = onBusquedaCambia,
            label = { Text(stringResource(R.string.buscar)) },
            leadingIcon = { Icon(Icons.Filled.Search, contentDescription = null) },
            trailingIcon = {
                if (uiState.busqueda.isNotEmpty()) {
                    IconButton(onClick = { onBusquedaCambia("") }) {
                        Icon(Icons.Filled.Clear, contentDescription = stringResource(R.string.borrar_busqueda))
                    }
                }
            },
            singleLine = true,
            keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 8.dp)
                .testTag("campo_busqueda"),
        )
        FilterChip(
            selected = uiState.soloFavoritos,
            onClick = { onSoloFavoritosCambia(!uiState.soloFavoritos) },
            label = { Text(stringResource(R.string.solo_favoritos)) },
            leadingIcon = {
                Icon(
                    if (uiState.soloFavoritos) Icons.Filled.Favorite else Icons.Filled.FavoriteBorder,
                    contentDescription = null,
                    modifier = Modifier.size(18.dp),
                )
            },
            modifier = Modifier.padding(horizontal = 16.dp),
        )
        if (!uiState.cargando && uiState.pueblos.isEmpty()) {
            Text(
                text = stringResource(
                    if (uiState.soloFavoritos && uiState.busqueda.isBlank()) R.string.sin_favoritos else R.string.sin_resultados,
                ),
                style = MaterialTheme.typography.bodyLarge,
                modifier = Modifier.padding(24.dp),
            )
        }
        LazyColumn(
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.testTag("lista_pueblos"),
        ) {
            items(uiState.pueblos, key = { it.id }) { pueblo ->
                PuebloTarjeta(
                    pueblo = pueblo,
                    seleccionado = pueblo.id == seleccionadoId,
                    onClick = { onPuebloClick(pueblo) },
                    onFavoritoClick = { onFavoritoClick(pueblo) },
                )
            }
        }
    }
}

@Composable
fun PuebloTarjeta(
    pueblo: Pueblo,
    seleccionado: Boolean,
    onClick: () -> Unit,
    onFavoritoClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Card(
        modifier = modifier.fillMaxWidth().clickable(onClick = onClick),
        colors = CardDefaults.cardColors(
            containerColor = if (seleccionado) MaterialTheme.colorScheme.primaryContainer
            else MaterialTheme.colorScheme.surfaceVariant,
        ),
    ) {
        Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(12.dp)) {
            IlustracionPueblo(
                indicePaleta = pueblo.colorIlustracion,
                descripcion = stringResource(R.string.ilustracion_de, pueblo.nombre),
                modifier = Modifier.size(72.dp).clip(RoundedCornerShape(12.dp)),
            )
            Spacer(Modifier.size(16.dp))
            Column(Modifier.weight(1f)) {
                Text(pueblo.nombre, style = MaterialTheme.typography.titleLarge)
                Spacer(Modifier.height(4.dp))
                Text(
                    text = pueblo.anioNombramiento?.let { stringResource(R.string.pueblo_magico_desde, it) }
                        ?: stringResource(R.string.pueblo_magico),
                    style = MaterialTheme.typography.bodyMedium,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
            }
            IconButton(onClick = onFavoritoClick) {
                Icon(
                    imageVector = if (pueblo.esFavorito) Icons.Filled.Favorite else Icons.Filled.FavoriteBorder,
                    contentDescription = stringResource(
                        if (pueblo.esFavorito) R.string.quitar_favorito else R.string.agregar_favorito,
                    ),
                    tint = MaterialTheme.colorScheme.primary,
                )
            }
        }
    }
}
