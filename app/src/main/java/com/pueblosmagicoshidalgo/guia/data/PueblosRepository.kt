package com.pueblosmagicoshidalgo.guia.data

import kotlinx.coroutines.flow.Flow

/** El ViewModel solo conoce esta interfaz (patrón Repository, sin internet). */
interface PueblosRepository {
    fun obtenerTodos(): Flow<List<Pueblo>>
    fun obtenerPorId(id: Int): Flow<Pueblo?>
    suspend fun cambiarFavorito(id: Int, favorito: Boolean)
    /** Carga los 9 pueblos en la base de datos local (pre-carga, sin servidor). */
    suspend fun precargarSiHaceFalta()
}

class OfflinePueblosRepository(private val dao: PuebloDao) : PueblosRepository {
    override fun obtenerTodos() = dao.obtenerTodos()
    override fun obtenerPorId(id: Int) = dao.obtenerPorId(id)
    override suspend fun cambiarFavorito(id: Int, favorito: Boolean) = dao.actualizarFavorito(id, favorito)
    override suspend fun precargarSiHaceFalta() {
        // IGNORE en conflicto: nunca borra los favoritos que ya marcó el usuario.
        dao.insertarTodos(DatosPueblos.pueblos)
    }
}
