package com.example.controlmedidores.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "mediciones")
data class Medicion(

    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    // Tipo de servicio: Agua, Luz o Gas
    val tipoServicio: String,

    // Número identificador del medidor
    val numeroMedidor: String,

    // Fecha de la lectura
    val fecha: String,

    // Valor registrado por el medidor
    val lectura: Double
)