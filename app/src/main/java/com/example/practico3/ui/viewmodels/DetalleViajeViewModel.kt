package com.example.practico3.ui.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.practico3.data.models.Lugar
import com.example.practico3.data.repository.ViajesRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class DetalleViajeViewModel(private val repo: ViajesRepository = ViajesRepository()) : ViewModel() {
    private val _lugares = MutableStateFlow<List<Lugar>>(emptyList())
    val lugares: StateFlow<List<Lugar>> = _lugares.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error.asStateFlow()

    fun cargarLugaresDelViaje(viajeId: Int) {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                val lugares = repo.obtenerLugaresPorViaje(viajeId)
                _lugares.value = lugares
                _error.value = null
            } catch (e: Exception) {
                _error.value = e.message ?: "Error al cargar lugares"
            } finally {
                _isLoading.value = false
            }
        }
    }
}
