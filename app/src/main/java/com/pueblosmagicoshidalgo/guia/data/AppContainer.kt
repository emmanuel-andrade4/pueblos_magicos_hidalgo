package com.pueblosmagicoshidalgo.guia.data

import android.content.Context
import androidx.datastore.preferences.preferencesDataStore

private val Context.dataStore by preferencesDataStore(name = "preferencias")

/** Inyección de dependencias manual, igual que en el curso. */
interface AppContainer {
    val pueblosRepository: PueblosRepository
    val preferenciasRepository: PreferenciasRepository
}

class AppDataContainer(private val context: Context) : AppContainer {
    override val pueblosRepository: PueblosRepository by lazy {
        OfflinePueblosRepository(PueblosDatabase.obtener(context).puebloDao())
    }
    override val preferenciasRepository: PreferenciasRepository by lazy {
        PreferenciasRepository(context.dataStore)
    }
}
