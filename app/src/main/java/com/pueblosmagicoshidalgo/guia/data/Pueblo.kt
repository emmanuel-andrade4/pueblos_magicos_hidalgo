package com.pueblosmagicoshidalgo.guia.data

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Un Pueblo Mágico de Hidalgo. Es una tabla de Room (Unidad 6 del curso).
 *
 * Las listas (atracciones, fuentes) se guardan como texto separado por saltos de línea
 * para no necesitar TypeConverters ni tablas extra: el app es pequeño a propósito.
 */
@Entity(tableName = "pueblos")
data class Pueblo(
    @PrimaryKey val id: Int,
    val nombre: String,
    /** Año de nombramiento como Pueblo Mágico, tal como lo dice la fuente; null si no se verificó. */
    @ColumnInfo(name = "anio_nombramiento") val anioNombramiento: String?,
    val historia: String,
    /** Una atracción por línea. */
    val atracciones: String,
    /** Haciendas, pulquerías o tradición del pulque. null si no hay fuente confiable. */
    @ColumnInfo(name = "haciendas_pulque") val haciendasPulque: String?,
    /** Una URL por línea. */
    val fuentes: String,
    /** Índice de la paleta de la ilustración propia (no es una foto). */
    @ColumnInfo(name = "color_ilustracion") val colorIlustracion: Int,
    @ColumnInfo(name = "es_favorito") val esFavorito: Boolean = false,
) {
    val listaAtracciones: List<String> get() = atracciones.lineas()
    val listaFuentes: List<String> get() = fuentes.lineas()
}

private fun String.lineas(): List<String> = lines().map { it.trim() }.filter { it.isNotEmpty() }
