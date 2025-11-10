package com.example.practico3.data.repository

import com.example.practico3.data.api.RetrofitInstance
import com.example.practico3.data.api.models.ApiLugar
import com.example.practico3.data.api.models.ApiViaje
import com.example.practico3.data.models.Lugar
import com.example.practico3.data.models.Viaje

class ViajesRepository {
    private val api = RetrofitInstance.api

    private val listaViajes = mutableListOf<Viaje>()

    fun agregarViaje(viaje: Viaje) {
        listaViajes.add(viaje)
    }

    private fun ApiViaje.toViaje(): Viaje = Viaje(
        id = this.id ?: 0,
        usuario = this.username,
        nombreViaje = this.name,
        pais = this.country,
        descripcion = this.description ?: ""
    )

    private fun Viaje.toApiViaje(): ApiViaje = ApiViaje(
        id = if (id != 0) id else null,
        name = nombreViaje,
        username = usuario,
        country = pais,
        description = descripcion
    )

    private fun ApiLugar.toLugar(): Lugar = Lugar(
        id = this.id ?: 0,
        viajeId = this.tripId,
        nombre = this.name,
        ciudad = this.city,
        descripcion = this.description ?: "",
        indicaciones = this.directions ?: "",
        tiempoRecomendado = this.timeToSpend ?: "",
        precio = this.price ?: "",
        imagenRes = android.R.drawable.ic_menu_camera,
    )

    private fun Lugar.toApiLugar(): ApiLugar = ApiLugar(
        id = if (id != 0) id else null,
        name = nombre,
        city = ciudad,
        tripId = viajeId,
        description = descripcion,
        imageUrl = null,
        directions = indicaciones,
        timeToSpend = tiempoRecomendado,
        price = precio
    )

    suspend fun obtenerTodosLosViajes(): List<Viaje> {
        val resp = api.getTodosLosViajes()
        if (!resp.isSuccessful) throw Exception("Error: ${resp.code()}")
        return resp.body()?.map { it.toViaje() } ?: emptyList()
    }

    suspend fun obtenerViajesPorUsuario(usuario: String): List<Viaje> {
        val resp = api.getViajesPorUsuario(usuario)
        if (!resp.isSuccessful) throw Exception("Error: ${resp.code()}")
        return resp.body()?.map { it.toViaje() } ?: emptyList()
    }

    suspend fun crearViaje(viaje: Viaje): Viaje {
        val resp = api.crearViaje(viaje.toApiViaje())

        if (resp.code() != 200 && resp.code() != 201) {
            val errorMsg = resp.errorBody()?.string() ?: resp.message()
            throw Exception("Error HTTP ${resp.code()}: $errorMsg")
        }

        val body = resp.body()
        if (body?.success != true) {
            throw Exception("Error: ${body?.message ?: "sin mensaje"}")
        }

        return body.data?.toViaje() ?: throw Exception("Error: no se devolvió el viaje creado")
    }


    suspend fun obtenerLugaresPorViaje(viajeId: Int): List<Lugar> {
        val resp = api.getLugaresPorViaje(viajeId)
        if (!resp.isSuccessful) throw Exception("Error: ${resp.code()}")
        return resp.body()?.map { it.toLugar() } ?: emptyList()
    }

    suspend fun crearLugar(lugar: Lugar): Lugar {
        val resp = api.crearLugar(lugar.toApiLugar())
        if (!resp.isSuccessful || resp.body()?.success != true) throw Exception("Error: ${resp.body()?.message ?: resp.code()}")
        return resp.body()?.data?.toLugar() ?: throw Exception("No data")
    }
}
