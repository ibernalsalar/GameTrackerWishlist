package com.example.gametrackerwishlist

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch

class DashboardViewModel(application: Application) : AndroidViewModel(application) {
    private val wishlistDao = AppDatabase.obtenerBaseDatos(application).wishlistDao()

    private val _totalJuegos = MutableLiveData<Int>()
    val totalJuegos: LiveData<Int> get() = _totalJuegos

    fun cargarContador(usuarioId: Int) {
        viewModelScope.launch {
            _totalJuegos.value = wishlistDao.contarPorUsuario(usuarioId)
        }
    }
}