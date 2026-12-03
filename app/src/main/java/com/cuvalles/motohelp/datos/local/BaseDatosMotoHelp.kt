package com.cuvalles.motohelp.datos.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [
        EntidadMotocicleta::class,
        EntidadMantenimiento::class,
        EntidadEmergencia::class,
        EntidadPublicacion::class,
        EntidadComentario::class,
        EntidadPerfilUsuario::class,
        EntidadFavorito::class
    ],
    version = 1,
    exportSchema = false
)
abstract class BaseDatosMotoHelp : RoomDatabase() {

    abstract fun motoHelpDao(): MotoHelpDao

    companion object {
        @Volatile
        private var INSTANCIA: BaseDatosMotoHelp? = null

        fun obtenerBaseDatos(contexto: Context): BaseDatosMotoHelp {
            return INSTANCIA ?: synchronized(this) {
                val instancia = Room.databaseBuilder(
                    contexto.applicationContext,
                    BaseDatosMotoHelp::class.java,
                    "motohelp_db"
                ).build()
                INSTANCIA = instancia
                instancia
            }
        }
    }
}