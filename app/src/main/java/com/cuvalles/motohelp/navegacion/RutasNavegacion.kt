package com.cuvalles.motohelp.navegacion

object RutasNavegacion {
    const val INICIO = "inicio"
    const val EMERGENCIAS = "emergencias"
    const val TALLERES = "talleres"
    const val DETALLE_TALLER = "detalle_taller/{idTaller}"
    const val RUTAS = "rutas"
    const val DETALLE_RUTA = "detalle_ruta/{idRuta}"
    const val REFACCIONES = "refacciones"
    const val DETALLE_REFACCION = "detalle_refaccion/{idRefaccion}"
    const val COMUNIDAD = "comunidad"
    const val MI_MOTOCICLETA = "mi_motocicleta"
    const val PERFIL = "perfil"

    fun crearRutaDetalleTaller(idTaller: String) = "detalle_taller/$idTaller"
    fun crearRutaDetalleRuta(idRuta: String) = "detalle_ruta/$idRuta"
    fun crearRutaDetalleRefaccion(idRefaccion: String) = "detalle_refaccion/$idRefaccion"
}