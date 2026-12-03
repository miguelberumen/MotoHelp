package com.cuvalles.motohelp.datos.local

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface MotoHelpDao {

    @Query("SELECT * FROM motocicletas WHERE id = 1")
    fun obtenerMotocicleta(): Flow<EntidadMotocicleta?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun guardarMotocicleta(motocicleta: EntidadMotocicleta)

    @Query("SELECT * FROM mantenimientos ORDER BY id DESC")
    fun obtenerMantenimientos(): Flow<List<EntidadMantenimiento>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertarMantenimiento(mantenimiento: EntidadMantenimiento)

    @Delete
    suspend fun eliminarMantenimiento(mantenimiento: EntidadMantenimiento)

    @Query("SELECT * FROM emergencias ORDER BY id DESC")
    fun obtenerEmergencias(): Flow<List<EntidadEmergencia>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertarEmergencia(emergencia: EntidadEmergencia): Long

    @Query("UPDATE emergencias SET estado = :nuevoEstado WHERE id = :idEmergencia")
    suspend fun actualizarEstadoEmergencia(idEmergencia: Int, nuevoEstado: String)

    @Query("SELECT * FROM publicaciones ORDER BY id DESC")
    fun obtenerPublicaciones(): Flow<List<EntidadPublicacion>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertarPublicacion(publicacion: EntidadPublicacion)

    @Update
    suspend fun actualizarPublicacion(publicacion: EntidadPublicacion)

    @Query("SELECT * FROM comentarios WHERE idPublicacion = :idPublicacion ORDER BY id ASC")
    fun obtenerComentariosPorPublicacion(idPublicacion: Int): Flow<List<EntidadComentario>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertarComentario(comentario: EntidadComentario)

    @Query("SELECT * FROM perfil_usuario WHERE id = 1")
    fun obtenerPerfil(): Flow<EntidadPerfilUsuario?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun guardarPerfil(perfil: EntidadPerfilUsuario)

    @Query("SELECT * FROM favoritos WHERE tipo = :tipo")
    fun obtenerFavoritosPorTipo(tipo: String): Flow<List<EntidadFavorito>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun agregarFavorito(favorito: EntidadFavorito)

    @Delete
    suspend fun eliminarFavorito(favorito: EntidadFavorito)
}