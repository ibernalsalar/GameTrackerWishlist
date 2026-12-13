package com.example.gametrackerwishlist

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch

class WishlistViewModel(application: Application) : AndroidViewModel(application) {
    private val wishlistDao = AppDatabase.obtenerBaseDatos(application).wishlistDao()

    private var listaCompleta: List<JuegoWishlist> = emptyList()
    private var filtroTexto = ""

    private val _juegos = MutableLiveData<List<JuegoWishlist>>(emptyList())
    val juegos: LiveData<List<JuegoWishlist>> get() = _juegos

    fun cargarWishlist(usuarioId: Int) {
        viewModelScope.launch {
            listaCompleta = wishlistDao.obtenerPorUsuario(usuarioId)
            filtrar(filtroTexto)
        }
    }

    fun filtrar(texto: String) {
        filtroTexto = texto
        _juegos.value = if (texto.isBlank()) {
            listaCompleta
        } else {
            listaCompleta.filter { it.titulo.contains(texto.trim(), ignoreCase = true) }
        }
    }
}