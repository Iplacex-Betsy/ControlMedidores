package com.example.controlmedidores.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.controlmedidores.data.Medicion
import com.example.controlmedidores.repository.MedicionRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class MedicionViewModel(
    private val repository: MedicionRepository
) : ViewModel() {

    val mediciones = repository.mediciones
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )


    fun agregarMedicion(
        tipoServicio: String,
        numeroMedidor: String,
        fecha: String,
        lectura: Double
    ) {

        val nuevaMedicion = Medicion(
            tipoServicio = tipoServicio,
            numeroMedidor = numeroMedidor,
            fecha = fecha,
            lectura = lectura
        )

        viewModelScope.launch {
            repository.insertar(nuevaMedicion)
        }
    }
}
