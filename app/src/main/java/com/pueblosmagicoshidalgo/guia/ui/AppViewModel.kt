package com.pueblosmagicoshidalgo.guia.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.pueblosmagicoshidalgo.guia.data.ModoTema
import com.pueblosmagicoshidalgo.guia.data.PreferenciasRepository
import com.pueblosmagicoshidalgo.guia.data.PueblosRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

/** Estado global del app: el tema elegido. También pre-carga la base de datos al iniciar. */
class AppViewModel(
    pueblosRepository: PueblosRepository,
    private val preferenciasRepository: PreferenciasRepository,
) : ViewModel() {

    val modoTema: StateFlow<ModoTema> = preferenciasRepository.modoTema
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), ModoTema.SISTEMA)

    init {
        viewModelScope.launch { pueblosRepository.precargarSiHaceFalta() }
    }

    fun cambiarModoTema(modo: ModoTema) {
        viewModelScope.launch { preferenciasRepository.guardarModoTema(modo) }
    }
}
