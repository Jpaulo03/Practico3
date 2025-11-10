package com.example.practico3.data.models

data class Lugar(
    val id: Int,
    val viajeId: Int,
    val nombre: String,
    val ciudad: String,
    val descripcion: String,
    val indicaciones: String,
    val tiempoRecomendado: String,
    val precio: String,
    val imagenRes: Int
)
