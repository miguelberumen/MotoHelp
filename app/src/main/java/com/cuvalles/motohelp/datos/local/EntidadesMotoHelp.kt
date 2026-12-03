package com.cuvalles.motohelp.datos.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "motocicletas")
data class EntidadMotocicleta(
    @PrimaryKey val id: Int = 1,
    val marca: String,
    val modelo: String,
    val anio: Int,
    val cilindrada: Int,
    val kilometrajeActual: Int,
    val kilometrajeProximoServicio: Int,
    val notas: String
)

@Entity(tableName = "mantenimientos")
data class EntidadMantenimiento(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val tipoServicio: String,
    val descripcion: String,
    val fecha: String,
    val kilometraje: Int,
    val costo: Double
)

@Entity(tableName = "emergencias")
data class EntidadEmergencia(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val tipoProblema: String,
    val tipoAyuda: String,
    val descripcion: String,
    val ubicacion: String,
    val fechaHora: String,
    val estado: String
)

@Entity(tableName = "publicaciones")
data class EntidadPublicacion(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val autor: String,
    val motocicletaAutor: String,
    val categoria: String,
    val contenido: String,
    val fecha: String,
    val meGusta: Int,
    val dioMeGusta: Boolean
)

@Entity(tableName = "comentarios")
data class EntidadComentario(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val idPublicacion: Int,
    val autor: String,
    val texto: String,
    val fecha: String
)

@Entity(tableName = "perfil_usuario")
data class EntidadPerfilUsuario(
    @PrimaryKey val id: Int = 1,
    val nombre: String,
    val correo: String,
    val ciudad: String,
    val telefonoPersonal: String,
    val nombreContactoEmergencia: String,
    val telefonoContactoEmergencia: String,
    val sesionIniciada: Boolean
)

@Entity(tableName = "favoritos")
data class EntidadFavorito(
    @PrimaryKey val claveUnica: String,
    val tipo: String,
    val idElemento: String
)