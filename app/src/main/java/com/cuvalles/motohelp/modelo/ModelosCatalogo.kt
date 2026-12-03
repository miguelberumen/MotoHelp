package com.cuvalles.motohelp.modelo

data class ModeloTaller(
    val id: String,
    val nombre: String,
    val descripcion: String,
    val direccion: String,
    val telefono: String,
    val horario: String,
    val especialidad: String,
    val servicios: List<String>,
    val calificacion: Double,
    val latitud: Double,
    val longitud: Double
)

data class ModeloRuta(
    val id: String,
    val nombre: String,
    val descripcion: String,
    val distanciaKm: String,
    val duracionEstimada: String,
    val dificultad: String,
    val puntoSalida: String,
    val destino: String,
    val puntosInteres: List<String>,
    val latitudDestino: Double,
    val longitudDestino: Double
)

data class ModeloRefaccion(
    val id: String,
    val nombre: String,
    val descripcion: String,
    val precio: Double,
    val categoria: String,
    val marca: String,
    val vendedor: String,
    val telefonoVendedor: String,
    val disponible: Boolean
)