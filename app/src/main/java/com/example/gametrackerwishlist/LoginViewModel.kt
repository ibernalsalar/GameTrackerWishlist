package com.example.gametrackerwishlist

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch

class LoginViewModel(application: Application) : AndroidViewModel(application) {
    private val usuarioDao = AppDatabase.obtenerBaseDatos(application).usuarioDao()

    private val _usuarioLogueado = MutableLiveData<Usuario?>()
    val usuarioLogueado: LiveData<Usuario?> get() = _usuarioLogueado

    private val _usuarioNuevoParaConfirmar = MutableLiveData<String?>()
    val usuarioNuevoParaConfirmar: LiveData<String?> get() = _usuarioNuevoParaConfirmar

    private val _errorCampoVacio = MutableLiveData<Boolean>(false)
    val errorCampoVacio: LiveData<Boolean> get() = _errorCampoVacio

    fun comprobarUsuario(nombreRaw: String) {
        val nombre = nombreRaw.trim()
        if (nombre.isEmpty()) {
            _errorCampoVacio.value = true
            return
        }

        viewModelScope.launch {
            val usuario = usuarioDao.buscarPorNombre(nombre)
            if (usuario != null) {
                _usuarioLogueado.value = usuario
            } else {
                _usuarioNuevoParaConfirmar.value = nombre
            }
        }
    }

    fun crearPerfilYEntrar(nombre: String) {
        viewModelScope.launch {
            val id = usuarioDao.insertar(Usuario(nombre = nombre)).toInt()
            _usuarioLogueado.value = Usuario(id = id, nombre = nombre)
        }
    }

    //Sirven para limpiar el estado del usuario
    fun limpiarErrorCampoVacio() {
        _errorCampoVacio.value = false
    }

    fun limpiarConfirmacion() {
        _usuarioNuevoParaConfirmar.value = null
    }

    fun limpiarUsuarioLogueado() {
        _usuarioLogueado.value = null
    }
}