package com.pueblosmagicoshidalgo.guia.data

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.emptyPreferences
import androidx.datastore.preferences.core.stringPreferencesKey
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import java.io.IOException

enum class ModoTema { SISTEMA, CLARO, OSCURO }

/** Preferencias guardadas con DataStore (Unidad 6). */
class PreferenciasRepository(private val dataStore: DataStore<Preferences>) {

    private companion object {
        val MODO_TEMA = stringPreferencesKey("modo_tema")
        val SOLO_FAVORITOS = booleanPreferencesKey("solo_favoritos")
    }

    private val preferencias: Flow<Preferences> = dataStore.data.catch {
        if (it is IOException) emit(emptyPreferences()) else throw it
    }

    val modoTema: Flow<ModoTema> = preferencias.map { pref ->
        pref[MODO_TEMA]?.let { valor -> ModoTema.entries.firstOrNull { it.name == valor } } ?: ModoTema.SISTEMA
    }

    val soloFavoritos: Flow<Boolean> = preferencias.map { it[SOLO_FAVORITOS] ?: false }

    suspend fun guardarModoTema(modo: ModoTema) {
        dataStore.edit { it[MODO_TEMA] = modo.name }
    }

    suspend fun guardarSoloFavoritos(valor: Boolean) {
        dataStore.edit { it[SOLO_FAVORITOS] = valor }
    }
}
