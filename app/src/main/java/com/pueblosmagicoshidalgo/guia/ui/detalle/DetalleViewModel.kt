package com.pueblosmagicoshidalgo.guia.ui.detalle

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.pueblosmagicoshidalgo.guia.data.Pueblo
import com.pueblosmagicoshidalgo.guia.data.PueblosRepository
import com.pueblosmagicoshidalgo.guia.ui.navigation.Destinos
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

sealed interface DetalleUiState {
    data object Cargando : DetalleUiState
    data object NoEncontrado : DetalleUiState
    data class Listo(val pueblo: Pueblo) : DetalleUiState
}

class DetalleViewModel(
    savedStateHandle: SavedStateHandle,
    private val pueblosRepository: PueblosRepository,
) : ViewModel() {

    private val puebloId: Int = checkNotNull(savedStateHandle[Destinos.ARG_ID])

    val uiState: StateFlow<DetalleUiState> = pueblosRepository.obtenerPorId(puebloId)
        .map { p -> if (p == null) DetalleUiState.NoEncontrado else DetalleUiState.Listo(p) }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), DetalleUiState.Cargando)

    fun cambiarFavorito(pueblo: Pueblo) {
        viewModelScope.launch { pueblosRepository.cambiarFavorito(pueblo.id, !pueblo.esFavorito) }
    }
}
