package com.example.gametrackerwishlist

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.widget.addTextChangedListener
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.gametrackerwishlist.databinding.ActivityWishlistBinding

class WishlistActivity : AppCompatActivity() {

    private lateinit var binding: ActivityWishlistBinding
    private val viewModel: WishlistViewModel by viewModels()
    private lateinit var adapter: WishlistAdapter
    private var usuarioId = -1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityWishlistBinding.inflate(layoutInflater)
        setContentView(binding.root)

        usuarioId = intent.getIntExtra("EXTRA_USUARIO_ID", -1)

        adapter = WishlistAdapter(emptyList()) { item ->
            val intent = Intent(this, DetalleActivity::class.java)
            intent.putExtra("EXTRA_USUARIO_ID", usuarioId)
            intent.putExtra("EXTRA_ID_JUEGO", item.idJuego)
            intent.putExtra("EXTRA_TITULO_JUEGO", item.titulo)
            intent.putExtra("EXTRA_IMAGEN_URL", item.imagenUrl)
            startActivity(intent)
        }

        binding.rvWishlist.layoutManager = LinearLayoutManager(this)
        binding.rvWishlist.adapter = adapter

        binding.etSearchWishlist.addTextChangedListener { texto ->
            viewModel.filtrar(texto?.toString().orEmpty())
        }

        viewModel.juegos.observe(this) { lista ->
            adapter.actualizarDatos(lista)
            if (lista.isEmpty()) {
                binding.rvWishlist.visibility = View.GONE
                binding.tvEmptyWishlist.visibility = View.VISIBLE
            } else {
                binding.rvWishlist.visibility = View.VISIBLE
                binding.tvEmptyWishlist.visibility = View.GONE
            }
        }
    }

    override fun onResume() {
        super.onResume()
        if (usuarioId != -1) {
            viewModel.cargarWishlist(usuarioId)
        }
    }
}