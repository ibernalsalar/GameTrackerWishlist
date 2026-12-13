package com.example.gametrackerwishlist

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "tabla_wishlist")
data class JuegoWishlist(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val usuarioId: Int,
    val idJuego: String,
    val titulo: String,
    val imagenUrl: String
)