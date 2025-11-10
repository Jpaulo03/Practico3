package com.example.practico3.ui.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.practico3.data.models.Viaje
import com.example.practico3.data.repository.ViajesRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class MisViajesViewModel(
    private val repo: ViajesRepository = ViajesRepository()
) : ViewModel() {

    private val _viajesUsuario = MutableStateFlow<List<Viaje>>(emptyList())
    val viajesUsuario: StateFlow<List<Viaje>> = _viajesUsuario.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error.asStateFlow()

    fun cargarViajesUsuario(usuario: String) {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                _viajesUsuario.value = repo.obtenerViajesPorUsuario(usuario)
                _error.value = null
            } catch (e: Exception) {
                _error.value = e.message ?: "Error al cargar viajes"
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun crearViaje(usuario: String, nombre: String, pais: String, descripcion: String = "") {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                val nuevo = Viaje(0, usuario, nombre, pais, descripcion)
                val creado = repo.crearViaje(nuevo)
                _viajesUsuario.value = _viajesUsuario.value.toMutableList().apply { add(creado) }
                _error.value = null
            } catch (e: Exception) {
                _error.value = e.message ?: "Error al crear viaje"
            } finally {
                _isLoading.value = false
            }
        }
    }
}
