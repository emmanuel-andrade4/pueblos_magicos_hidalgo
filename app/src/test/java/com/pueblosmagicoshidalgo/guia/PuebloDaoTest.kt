package com.pueblosmagicoshidalgo.guia

import android.content.Context
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.pueblosmagicoshidalgo.guia.data.DatosPueblos
import com.pueblosmagicoshidalgo.guia.data.OfflinePueblosRepository
import com.pueblosmagicoshidalgo.guia.data.PuebloDao
import com.pueblosmagicoshidalgo.guia.data.PueblosDatabase
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.annotation.Config

/** Prueba Room con una base de datos en memoria (corre en la JVM gracias a Robolectric). */
@RunWith(AndroidJUnit4::class)
@Config(sdk = [35])
class PuebloDaoTest {
    private lateinit var db: PueblosDatabase
    private lateinit var dao: PuebloDao

    @Before
    fun crearDb() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        db = Room.inMemoryDatabaseBuilder(context, PueblosDatabase::class.java).allowMainThreadQueries().build()
        dao = db.puebloDao()
    }

    @After
    fun cerrarDb() = db.close()

    @Test
    fun precargaInsertaLosNuevePueblos() = runTest {
        OfflinePueblosRepository(dao).precargarSiHaceFalta()
        assertEquals(9, dao.obtenerTodos().first().size)
    }

    @Test
    fun favoritoSeGuardaYNoSeBorraAlPrecargarOtraVez() = runTest {
        val repo = OfflinePueblosRepository(dao)
        repo.precargarSiHaceFalta()
        val id = DatosPueblos.pueblos.first().id
        repo.cambiarFavorito(id, true)
        repo.precargarSiHaceFalta()
        assertTrue(dao.obtenerPorId(id).first()!!.esFavorito)
    }
}
