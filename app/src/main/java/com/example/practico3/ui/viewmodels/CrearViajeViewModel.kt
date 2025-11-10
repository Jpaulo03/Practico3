package com.example.practico3.ui.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.practico3.data.models.Viaje
import com.example.practico3.data.repository.ViajesRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class CrearViajeViewModel(
    private val repo: ViajesRepository = ViajesRepository()
) : ViewModel() {

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error.asStateFlow()

    private val _viajeCreadoId = MutableStateFlow<Int?>(null)
    val viajeCreadoId: StateFlow<Int?> = _viajeCreadoId.asStateFlow()

    fun crearViaje(usuario: String, nombre: String, pais: String, descripcion: String = "") {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null
            _viajeCreadoId.value = null
            try {
                val nuevo = Viaje(
                    id = 0,
                    usuario = usuario,
                    nombreViaje = nombre,
                    pais = pais,
                    descripcion = descripcion
                )
                val creado = repo.crearViaje(nuevo)
                _viajeCreadoId.value = creado.id
            } catch (e: Exception) {
                _error.value = e.message ?: "Error al crear viaje"
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun resetCrearEstado() {
        _viajeCreadoId.value = null
        _error.value = null
    }
}
