package com.pueblosmagicoshidalgo.guia.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [Pueblo::class], version = 1, exportSchema = true)
abstract class PueblosDatabase : RoomDatabase() {
    abstract fun puebloDao(): PuebloDao

    companion object {
        @Volatile
        private var instancia: PueblosDatabase? = null

        fun obtener(context: Context): PueblosDatabase =
            instancia ?: synchronized(this) {
                Room.databaseBuilder(context, PueblosDatabase::class.java, "pueblos_database")
                    .fallbackToDestructiveMigration(dropAllTables = true)
                    .build()
                    .also { instancia = it }
            }
    }
}
