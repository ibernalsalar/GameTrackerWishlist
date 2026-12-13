package com.example.gametrackerwishlist

import retrofit2.http.GET
import retrofit2.http.Query

interface ApiJuegos {
    @GET("deals")
    suspend fun obtenerOfertas(
        @Query("pageNumber") pagina: Int = 0,
        @Query("pageSize") tamano: Int = 20,
        @Query("title") busqueda: String? = null
    ): List<JuegoOferta>

    @GET("games")
    suspend fun obtenerDetalle(
        @Query("id") idJuego: String
    ): JuegoDetalle
}