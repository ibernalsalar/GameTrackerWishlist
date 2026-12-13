package com.example.gametrackerwishlist

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.view.WindowManager
import android.view.inputmethod.EditorInfo
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.gametrackerwishlist.databinding.ActivityCatalogoBinding

class CatalogoActivity : AppCompatActivity() {

    private lateinit var binding: ActivityCatalogoBinding
    private val viewModel: CatalogoViewModel by viewModels()
    private lateinit var adapter: CatalogoAdapter
    private var usuarioId = -1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityCatalogoBinding.inflate(layoutInflater)
        setContentView(binding.root)

        usuarioId = intent.getIntExtra("EXTRA_USUARIO_ID", -1)
        val layoutManager = LinearLayoutManager(this)

        adapter = CatalogoAdapter(emptyList()) { juego ->
            val intent = Intent(this, DetalleActivity::class.java)
            intent.putExtra("EXTRA_USUARIO_ID", usuarioId)
            intent.putExtra("EXTRA_ID_JUEGO", juego.idJuego)
            intent.putExtra("EXTRA_TITULO_JUEGO", juego.titulo)
            intent.putExtra("EXTRA_IMAGEN_URL", juego.imagenUrl)
            startActivity(intent)
        }

        binding.rvCatalogo.layoutManager = layoutManager
        binding.rvCatalogo.adapter = adapter

        binding.rvCatalogo.addOnScrollListener(object : RecyclerView.OnScrollListener() {
            override fun onScrolled(recyclerView: RecyclerView, dx: Int, dy: Int) {
                super.onScrolled(recyclerView, dx, dy)
                if (dy > 0) {
                    val visibles = layoutManager.childCount
                    val totales = layoutManager.itemCount
                    val primeroVisible = layoutManager.findFirstVisibleItemPosition()
                    if ((visibles + primeroVisible) >= totales - 3) {
                        viewModel.cargarSiguientePagina()
                    }
                }
            }
        })

        binding.etSearchCatalog.setOnEditorActionListener { tv, actionId, _ ->
            if (actionId == EditorInfo.IME_ACTION_SEARCH) {
                viewModel.buscar(tv.text?.toString())
                true
            } else {
                false
            }
        }

        binding.tilSearchCatalog.setEndIconOnClickListener {
            binding.etSearchCatalog.text?.clear()
            viewModel.buscar(null)
        }

        viewModel.ofertas.observe(this) { lista ->
            adapter.actualizarDatos(lista)
        }

        viewModel.cargando.observe(this) { estaCargando ->
            if (estaCargando) {
                binding.progressBarCatalogo.visibility = View.VISIBLE
                window.setFlags(
                    WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE,
                    WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE
                )
            } else {
                binding.progressBarCatalogo.visibility = View.GONE
                window.clearFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE)
            }
        }
    }
}