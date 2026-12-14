package com.pueblosmagicoshidalgo.guia

import com.pueblosmagicoshidalgo.guia.data.DatosPueblos
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

/** Revisa que los datos pre-cargados cumplan las reglas del proyecto. */
class DatosPueblosTest {
    private val pueblos = DatosPueblos.pueblos

    @Test
    fun sonLosNuevePueblosMagicosDeHidalgo() {
        val esperados = setOf(
            "Huasca de Ocampo", "Real del Monte", "Mineral del Chico", "Huichapan", "Tecozautla",
            "Zimapán", "Zempoala", "Acaxochitlán", "Metztitlán",
        )
        assertEquals(esperados, pueblos.map { it.nombre }.toSet())
    }

    @Test
    fun idsUnicos() {
        assertEquals(pueblos.size, pueblos.map { it.id }.toSet().size)
    }

    @Test
    fun cadaPuebloTieneHistoriaAtraccionesYFuentes() {
        pueblos.forEach { p ->
            assertTrue("${p.nombre}: historia vacía", p.historia.isNotBlank())
            assertTrue("${p.nombre}: sin atracciones", p.listaAtracciones.isNotEmpty())
            assertTrue("${p.nombre}: sin fuentes", p.listaFuentes.isNotEmpty())
            p.listaFuentes.forEach { assertTrue("${p.nombre}: fuente no es https: $it", it.startsWith("https://")) }
        }
    }

    @Test
    fun ningunoEmpiezaComoFavorito() {
        assertTrue(pueblos.none { it.esFavorito })
    }
}
