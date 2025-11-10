package com.example.practico3.ui.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.practico3.data.models.Lugar
import com.example.practico3.data.repository.ViajesRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class AgregarLugarViewModel(
    private val repo: ViajesRepository = ViajesRepository()
) : ViewModel() {

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error

    private val _lugarCreado = MutableStateFlow<Lugar?>(null)
    val lugarCreado: StateFlow<Lugar?> = _lugarCreado

    fun setError(msg: String?) {
        _error.value = msg
    }

    fun agregarLugar(
        viajeId: Int,
        nombre: String,
        ciudad: String,
        descripcion: String = "",
        indicaciones: String = "",
        tiempoRecomendado: String = "",
        precio: String = ""
    ) {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null
            try {
                val nuevo = Lugar(
                    id = (0..999999).random(),
                    viajeId = viajeId,
                    nombre = nombre,
                    ciudad = ciudad,
                    descripcion = descripcion,
                    indicaciones = indicaciones,
                    tiempoRecomendado = tiempoRecomendado,
                    precio = precio,
                    imagenRes = android.R.drawable.ic_menu_camera
                )
                val creado = repo.crearLugar(nuevo)
                _lugarCreado.value = creado
            } catch (e: Exception) {
                _error.value = e.message ?: "Error al crear lugar"
            } finally {
                _isLoading.value = false
            }
        }
    }
}
