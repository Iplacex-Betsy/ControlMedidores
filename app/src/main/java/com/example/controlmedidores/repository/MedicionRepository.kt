package com.example.controlmedidores.repository

import com.example.controlmedidores.data.Medicion
import com.example.controlmedidores.data.MedicionDao
import kotlinx.coroutines.flow.Flow

class MedicionRepository(
    private val dao: MedicionDao
) {

    // Obtiene las mediciones almacenadas en Room.
    // Flow permite actualizar automáticamente la interfaz
    // cuando cambian los datos.
    val mediciones: Flow<List<Medicion>> =
        dao.obtenerMediciones()


    // Inserta una nueva medición utilizando el DAO.
    // La operación se ejecuta mediante corrutinas.
    suspend fun insertar(
        medicion: Medicion
    ) {
        dao.insertarMedicion(medicion)
    }
}