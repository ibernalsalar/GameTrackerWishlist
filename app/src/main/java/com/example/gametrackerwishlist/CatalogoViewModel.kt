package com.example.gametrackerwishlist

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class CatalogoViewModel : ViewModel() {
    private val api: ApiJuegos = Retrofit.Builder()
        .baseUrl("https://www.cheapshark.com/api/1.0/")
        .addConverterFactory(GsonConverterFactory.create())
        .build()
        .create(ApiJuegos::class.java)

    private val _ofertas = MutableLiveData<List<JuegoOferta>>(emptyList())
    val ofertas: LiveData<List<JuegoOferta>> get() = _ofertas

    private val _cargando = MutableLiveData<Boolean>(false)
    val cargando: LiveData<Boolean> get() = _cargando

    private var pagina = 0
    private var busqueda: String? = null
    private var cargandoPagina = false
    private var hayMas = true

    init {
        cargarPrimeraPagina()
    }

    fun buscar(texto: String?) {
        busqueda = texto?.trim()?.takeIf { it.isNotEmpty() }
        cargarPrimeraPagina()
    }

    fun cargarPrimeraPagina() {
        pagina = 0
        hayMas = true
        _ofertas.value = emptyList()
        cargarSiguientePagina()
    }

    fun cargarSiguientePagina() {
        if (cargandoPagina || !hayMas) return

        viewModelScope.launch {
            cargandoPagina = true
            _cargando.value = true
            try {
                val bloque = api.obtenerOfertas(pagina = pagina, tamano = 20, busqueda = busqueda)
                if (bloque.isEmpty()) {
                    hayMas = false
                } else {
                    _ofertas.value = _ofertas.value.orEmpty() + bloque
                    pagina++
                }
            } catch (e: Exception) {
                e.printStackTrace()
            } finally {
                cargandoPagina = false
                _cargando.value = false
            }
        }
    }
}