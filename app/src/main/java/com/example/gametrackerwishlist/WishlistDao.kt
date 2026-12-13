package com.example.gametrackerwishlist

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

@Dao
@JvmSuppressWildcards
interface WishlistDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun guardar(item: JuegoWishlist)

    @Query("DELETE FROM tabla_wishlist WHERE usuarioId = :usuarioId AND idJuego = :idJuego")
    suspend fun eliminar(usuarioId: Int, idJuego: String)

    @Query("SELECT * FROM tabla_wishlist WHERE usuarioId = :usuarioId")
    suspend fun obtenerPorUsuario(usuarioId: Int): List<JuegoWishlist>

    @Query("SELECT COUNT(*) FROM tabla_wishlist WHERE usuarioId = :usuarioId")
    suspend fun contarPorUsuario(usuarioId: Int): Int

    @Query("SELECT EXISTS(SELECT 1 FROM tabla_wishlist WHERE usuarioId = :usuarioId AND idJuego = :idJuego)")
    suspend fun existe(usuarioId: Int, idJuego: String): Boolean
}