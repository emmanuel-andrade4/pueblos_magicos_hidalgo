package com.pueblosmagicoshidalgo.guia.ui.navigation

/** Rutas de Navigation Compose (Unidad 4). */
object Destinos {
    const val LISTA = "lista"
    const val ARG_ID = "puebloId"
    const val DETALLE = "detalle/{$ARG_ID}"
    const val ACERCA = "acerca"
    fun detalle(id: Int) = "detalle/$id"
}
