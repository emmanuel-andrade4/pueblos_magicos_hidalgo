package com.pueblosmagicoshidalgo.guia.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface PuebloDao {
    @Query("SELECT * FROM pueblos ORDER BY nombre ASC")
    fun obtenerTodos(): Flow<List<Pueblo>>

    @Query("SELECT * FROM pueblos WHERE id = :id")
    fun obtenerPorId(id: Int): Flow<Pueblo?>

    @Query("UPDATE pueblos SET es_favorito = :favorito WHERE id = :id")
    suspend fun actualizarFavorito(id: Int, favorito: Boolean)

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertarTodos(pueblos: List<Pueblo>)
}
