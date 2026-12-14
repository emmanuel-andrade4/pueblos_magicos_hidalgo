package com.pueblosmagicoshidalgo.guia.ui.detalle

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.pueblosmagicoshidalgo.guia.R

@Composable
fun DetalleScreen(
    uiState: DetalleUiState,
    onFavoritoClick: (com.pueblosmagicoshidalgo.guia.data.Pueblo) -> Unit,
    modifier: Modifier = Modifier,
) {
    when (uiState) {
        DetalleUiState.Cargando -> Box(modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            CircularProgressIndicator()
        }
        DetalleUiState.NoEncontrado -> Text(stringResource(R.string.no_encontrado), modifier.padding(24.dp))
        is DetalleUiState.Listo -> DetalleContenido(
            pueblo = uiState.pueblo,
            onFavoritoClick = { onFavoritoClick(uiState.pueblo) },
            modifier = modifier,
        )
    }
}
