package com.example.gametrackerwishlist

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class DetalleViewModel(application: Application) : AndroidViewModel(application) {
    private val wishlistDao = AppDatabase.obtenerBaseDatos(application).wishlistDao()
    private val api: ApiJuegos = Retrofit.Builder()
        .baseUrl("https://www.cheapshark.com/api/1.0/")
        .addConverterFactory(GsonConverterFactory.create())
        .build()
        .create(ApiJuegos::class.java)

    private val _detalle = MutableLiveData<JuegoDetalle?>()
    val detalle: LiveData<JuegoDetalle?> get() = _detalle

    private val _enWishlist = MutableLiveData<Boolean>(false)
    val enWishlist: LiveData<Boolean> get() = _enWishlist

    fun inicializar(usuarioId: Int, idJuego: String) {
        viewModelScope.launch {
            _enWishlist.value = wishlistDao.existe(usuarioId, idJuego)
            try {
                _detalle.value = api.obtenerDetalle(idJuego)
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    fun alternarWishlist(usuarioId: Int, idJuego: String, titulo: String, imagenUrl: String) {
        viewModelScope.launch {
            if (wishlistDao.existe(usuarioId, idJuego)) {
                wishlistDao.eliminar(usuarioId, idJuego)
                _enWishlist.value = false
            } else {
                wishlistDao.guardar(
                    JuegoWishlist(
                        usuarioId = usuarioId,
                        idJuego = idJuego,
                        titulo = titulo,
                        imagenUrl = imagenUrl
                    )
                )
                _enWishlist.value = true
            }
        }
    }
}