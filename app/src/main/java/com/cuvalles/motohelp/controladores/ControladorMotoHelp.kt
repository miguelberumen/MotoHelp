package com.cuvalles.motohelp.controladores

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.cuvalles.motohelp.datos.local.BaseDatosMotoHelp
import com.cuvalles.motohelp.datos.local.EntidadComentario
import com.cuvalles.motohelp.datos.local.EntidadEmergencia
import com.cuvalles.motohelp.datos.local.EntidadFavorito
import com.cuvalles.motohelp.datos.local.EntidadMantenimiento
import com.cuvalles.motohelp.datos.local.EntidadMotocicleta
import com.cuvalles.motohelp.datos.local.EntidadPerfilUsuario
import com.cuvalles.motohelp.datos.local.EntidadPublicacion
import com.cuvalles.motohelp.datos.repositorio.DatosIniciales
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class ControladorMotoHelp(aplicacion: Application) : AndroidViewModel(aplicacion) {

    private val dao = BaseDatosMotoHelp.obtenerBaseDatos(aplicacion).motoHelpDao()

    val perfilUsuario: StateFlow<EntidadPerfilUsuario?> = dao.obtenerPerfil()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), null)

    val motocicleta: StateFlow<EntidadMotocicleta?> = dao.obtenerMotocicleta()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), null)

    val listaMantenimientos: StateFlow<List<EntidadMantenimiento>> = dao.obtenerMantenimientos()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val listaEmergencias: StateFlow<List<EntidadEmergencia>> = dao.obtenerEmergencias()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val listaPublicaciones: StateFlow<List<EntidadPublicacion>> = dao.obtenerPublicaciones()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val idsTalleresFavoritos: StateFlow<Set<String>> = dao.obtenerFavoritosPorTipo("taller")
        .map { lista -> lista.map { it.idElemento }.toSet() }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptySet())

    val idsRutasFavoritas: StateFlow<Set<String>> = dao.obtenerFavoritosPorTipo("ruta")
        .map { lista -> lista.map { it.idElemento }.toSet() }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptySet())

    val idsRefaccionesFavoritas: StateFlow<Set<String>> = dao.obtenerFavoritosPorTipo("refaccion")
        .map { lista -> lista.map { it.idElemento }.toSet() }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptySet())

    val talleres = DatosIniciales.listaTalleres
    val rutas = DatosIniciales.listaRutas
    val refacciones = DatosIniciales.listaRefacciones

    init {
        inicializarDatosSiEstaVacio()
    }

    private fun inicializarDatosSiEstaVacio() {
        viewModelScope.launch {
            if (dao.obtenerPerfil().first() == null) {
                dao.guardarPerfil(DatosIniciales.perfilPorDefecto)
            }
            if (dao.obtenerMotocicleta().first() == null) {
                dao.guardarMotocicleta(DatosIniciales.motocicletaPorDefecto)
                DatosIniciales.mantenimientosIniciales.forEach {
                    dao.insertarMantenimiento(it)
                }
            }
            if (dao.obtenerPublicaciones().first().isEmpty()) {
                DatosIniciales.publicacionesIniciales.forEach {
                    dao.insertarPublicacion(it)
                }
                DatosIniciales.comentariosIniciales.forEach {
                    dao.insertarComentario(it)
                }
            }
        }
    }

    fun registrarEmergencia(
        tipoProblema: String,
        tipoAyuda: String,
        descripcion: String,
        ubicacion: String
    ) {
        viewModelScope.launch {
            val fechaActual = SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault()).format(Date())
            val nuevaEmergencia = EntidadEmergencia(
                tipoProblema = tipoProblema,
                tipoAyuda = tipoAyuda,
                descripcion = descripcion,
                ubicacion = ubicacion,
                fechaHora = fechaActual,
                estado = "Solicitud recibida"
            )
            val idGenerado = dao.insertarEmergencia(nuevaEmergencia).toInt()
            delay(4000)
            dao.actualizarEstadoEmergencia(idGenerado, "Unidad en camino")
            delay(5000)
            dao.actualizarEstadoEmergencia(idGenerado, "Asistencia en sitio")
        }
    }

    fun marcarEmergenciaResuelta(idEmergencia: Int) {
        viewModelScope.launch {
            dao.actualizarEstadoEmergencia(idEmergencia, "Finalizada")
        }
    }

    fun alternarFavorito(tipo: String, idElemento: String, esFavoritoActual: Boolean) {
        viewModelScope.launch {
            val favorito = EntidadFavorito(
                claveUnica = "${tipo}_$idElemento",
                tipo = tipo,
                idElemento = idElemento
            )
            if (esFavoritoActual) {
                dao.eliminarFavorito(favorito)
            } else {
                dao.agregarFavorito(favorito)
            }
        }
    }

    fun guardarMotocicleta(
        marca: String,
        modelo: String,
        anio: Int,
        cilindrada: Int,
        kilometrajeActual: Int,
        kilometrajeProximoServicio: Int,
        notas: String
    ) {
        viewModelScope.launch {
            dao.guardarMotocicleta(
                EntidadMotocicleta(
                    id = 1,
                    marca = marca,
                    modelo = modelo,
                    anio = anio,
                    cilindrada = cilindrada,
                    kilometrajeActual = kilometrajeActual,
                    kilometrajeProximoServicio = kilometrajeProximoServicio,
                    notas = notas
                )
            )
        }
    }

    fun agregarMantenimiento(
        tipoServicio: String,
        descripcion: String,
        kilometraje: Int,
        costo: Double
    ) {
        viewModelScope.launch {
            val fechaActual = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault()).format(Date())
            dao.insertarMantenimiento(
                EntidadMantenimiento(
                    tipoServicio = tipoServicio,
                    descripcion = descripcion,
                    fecha = fechaActual,
                    kilometraje = kilometraje,
                    costo = costo
                )
            )
            val motoActual = motocicleta.value
            if (motoActual != null && kilometraje > motoActual.kilometrajeActual) {
                dao.guardarMotocicleta(motoActual.copy(kilometrajeActual = kilometraje))
            }
        }
    }

    fun eliminarMantenimiento(mantenimiento: EntidadMantenimiento) {
        viewModelScope.launch {
            dao.eliminarMantenimiento(mantenimiento)
        }
    }

    fun crearPublicacion(categoria: String, contenido: String) {
        viewModelScope.launch {
            val nombreAutor = perfilUsuario.value?.nombre ?: "Motociclista"
            val motoAutor = motocicleta.value?.let { "${it.marca} ${it.modelo}" } ?: "Motocicleta"
            dao.insertarPublicacion(
                EntidadPublicacion(
                    autor = nombreAutor,
                    motocicletaAutor = motoAutor,
                    categoria = categoria,
                    contenido = contenido,
                    fecha = "Ahora mismo",
                    meGusta = 0,
                    dioMeGusta = false
                )
            )
        }
    }

    fun alternarMeGusta(publicacion: EntidadPublicacion) {
        viewModelScope.launch {
            val nuevoEstado = !publicacion.dioMeGusta
            val nuevosLikes = if (nuevoEstado) publicacion.meGusta + 1 else (publicacion.meGusta - 1).coerceAtLeast(0)
            dao.actualizarPublicacion(
                publicacion.copy(
                    dioMeGusta = nuevoEstado,
                    meGusta = nuevosLikes
                )
            )
        }
    }

    fun obtenerComentarios(idPublicacion: Int): Flow<List<EntidadComentario>> {
        return dao.obtenerComentariosPorPublicacion(idPublicacion)
    }

    fun agregarComentario(idPublicacion: Int, texto: String) {
        viewModelScope.launch {
            val nombreAutor = perfilUsuario.value?.nombre ?: "Motociclista"
            dao.insertarComentario(
                EntidadComentario(
                    idPublicacion = idPublicacion,
                    autor = nombreAutor,
                    texto = texto,
                    fecha = "Ahora"
                )
            )
        }
    }

    fun actualizarPerfil(
        nombre: String,
        correo: String,
        ciudad: String,
        telefonoPersonal: String,
        nombreContactoEmergencia: String,
        telefonoContactoEmergencia: String
    ) {
        viewModelScope.launch {
            val estadoSesion = perfilUsuario.value?.sesionIniciada ?: true
            dao.guardarPerfil(
                EntidadPerfilUsuario(
                    id = 1,
                    nombre = nombre,
                    correo = correo,
                    ciudad = ciudad,
                    telefonoPersonal = telefonoPersonal,
                    nombreContactoEmergencia = nombreContactoEmergencia,
                    telefonoContactoEmergencia = telefonoContactoEmergencia,
                    sesionIniciada = estadoSesion
                )
            )
        }
    }

    fun cambiarEstadoSesion(iniciada: Boolean) {
        viewModelScope.launch {
            val actual = perfilUsuario.value ?: DatosIniciales.perfilPorDefecto
            dao.guardarPerfil(actual.copy(sesionIniciada = iniciada))
        }
    }
}