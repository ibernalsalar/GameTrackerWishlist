package com.example.gametrackerwishlist

//Para que no me de error los nombres de los valores
import com.google.gson.annotations.SerializedName

data class JuegoOferta(
    @SerializedName("gameID") val idJuego: String,
    @SerializedName("title") val titulo: String,
    @SerializedName("normalPrice") val precioOriginal: String,
    @SerializedName("salePrice") val precioRebajado: String,
    @SerializedName("thumb") val imagenUrl: String
)