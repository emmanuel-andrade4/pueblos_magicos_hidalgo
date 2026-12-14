package com.pueblosmagicoshidalgo.guia.ui

import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.createSavedStateHandle
import androidx.lifecycle.viewmodel.CreationExtras
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.pueblosmagicoshidalgo.guia.PueblosApplication
import com.pueblosmagicoshidalgo.guia.ui.detalle.DetalleViewModel
import com.pueblosmagicoshidalgo.guia.ui.lista.ListaViewModel

/** Fábrica de ViewModels, igual que en los codelabs de las Unidades 5 y 6. */
object AppViewModelProvider {
    val Factory = viewModelFactory {
        initializer {
            val c = pueblosApplication().container
            AppViewModel(c.pueblosRepository, c.preferenciasRepository)
        }
        initializer {
            val c = pueblosApplication().container
            ListaViewModel(c.pueblosRepository, c.preferenciasRepository)
        }
        initializer {
            DetalleViewModel(createSavedStateHandle(), pueblosApplication().container.pueblosRepository)
        }
    }
}

fun CreationExtras.pueblosApplication(): PueblosApplication =
    this[APPLICATION_KEY] as PueblosApplication
