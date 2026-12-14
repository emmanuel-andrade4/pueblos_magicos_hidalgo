package com.pueblosmagicoshidalgo.guia

import com.pueblosmagicoshidalgo.guia.data.Pueblo
import com.pueblosmagicoshidalgo.guia.ui.lista.filtrarPueblos
import com.pueblosmagicoshidalgo.guia.ui.lista.sinAcentos
import org.junit.Assert.assertEquals
import org.junit.Test

class FiltroBusquedaTest {
    private fun p(id: Int, nombre: String, fav: Boolean = false) = Pueblo(
        id = id, nombre = nombre, anioNombramiento = null, historia = "", atracciones = "",
        haciendasPulque = null, fuentes = "https://ejemplo.org", colorIlustracion = 0, esFavorito = fav,
    )

    private val pueblos = listOf(p(1, "Zimapán"), p(2, "Huasca de Ocampo", fav = true), p(3, "Metztitlán"))

    @Test
    fun quitaAcentosYMayusculas() {
        assertEquals("zimapan", "  ZimaPÁN ".sinAcentos())
    }

    @Test
    fun busquedaSinAcentoEncuentraNombreConAcento() {
        assertEquals(listOf("Zimapán"), filtrarPueblos(pueblos, "zimapan", false).map { it.nombre })
    }

    @Test
    fun busquedaVaciaDevuelveTodos() {
        assertEquals(3, filtrarPueblos(pueblos, "", false).size)
    }

    @Test
    fun soloFavoritosFiltra() {
        assertEquals(listOf(2), filtrarPueblos(pueblos, "", true).map { it.id })
    }

    @Test
    fun sinCoincidenciasDevuelveListaVacia() {
        assertEquals(0, filtrarPueblos(pueblos, "Cancún", false).size)
    }
}
