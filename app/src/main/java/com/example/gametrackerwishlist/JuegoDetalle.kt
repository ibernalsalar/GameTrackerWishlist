package com.example.gametrackerwishlist

import com.google.gson.annotations.SerializedName

data class JuegoDetalle(
    @SerializedName("info") val datosJuego: DatosJuego,
    @SerializedName("cheapestPriceEver") val minimoHistorico: MinimoHistorico,
    @SerializedName("deals") val tiendas: List<OfertaTienda>
)

data class DatosJuego(
    @SerializedName("title") val titulo: String,
    @SerializedName("thumb") val imagenUrl: String
)

data class MinimoHistorico(
    @SerializedName("price") val precio: String
)

data class OfertaTienda(
    @SerializedName("storeID") val idTienda: String,
    @SerializedName("price") val precio: String,
    @SerializedName("savings") val descuento: String
)