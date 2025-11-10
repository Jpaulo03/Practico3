package com.example.practico3.ui.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.practico3.data.models.Viaje
import com.example.practico3.data.repository.ViajesRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class ListaViajesViewModel(private val repo: ViajesRepository = ViajesRepository()) : ViewModel() {
    private val _viajes = MutableStateFlow<List<Viaje>>(emptyList())
    val viajes: StateFlow<List<Viaje>> = _viajes.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error.asStateFlow()

    fun cargarTodosLosViajes() {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                val lista = repo.obtenerTodosLosViajes()
                _viajes.value = lista
                _error.value = null
            } catch (e: Exception) {
                _error.value = e.message ?: "Error al cargar viajes"
            } finally {
                _isLoading.value = false
            }
        }
    }
}
