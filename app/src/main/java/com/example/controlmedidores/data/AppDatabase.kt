package com.example.controlmedidores.data

import androidx.room.Database
import androidx.room.RoomDatabase

// Base de datos Room que utiliza SQLite internamente
@Database(
    entities = [Medicion::class],
    version = 1
)
abstract class AppDatabase : RoomDatabase() {

    // Acceso a las operaciones de la tabla mediciones
    abstract fun medicionDao(): MedicionDao
}