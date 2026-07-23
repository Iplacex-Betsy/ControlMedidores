package com.example.controlmedidores.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface MedicionDao {

    // Obtiene todas las mediciones guardadas desde Room
    // utilizando Flow para actualizar la interfaz automáticamente
    @Query("SELECT * FROM mediciones ORDER BY id DESC")
    fun obtenerMediciones(): Flow<List<Medicion>>


    // Inserta una nueva medición en la base de datos
    // suspend permite ejecutar la operación con corrutinas
    @Insert
    suspend fun insertarMedicion(
        medicion: Medicion
    )
}