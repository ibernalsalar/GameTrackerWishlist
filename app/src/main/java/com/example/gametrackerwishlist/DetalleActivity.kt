package com.example.gametrackerwishlist

import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.LinearLayoutManager
import coil.load
import com.example.gametrackerwishlist.databinding.ActivityDetalleBinding

class DetalleActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDetalleBinding
    private val viewModel: DetalleViewModel by viewModels()
    private lateinit var tiendasAdapter: TiendasAdapter

    private var usuarioId = -1
    private var idJuego = ""
    private var tituloJuego = ""
    private var imagenUrl = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetalleBinding.inflate(layoutInflater)
        setContentView(binding.root)

        usuarioId = intent.getIntExtra("EXTRA_USUARIO_ID", -1)
        idJuego = intent.getStringExtra("EXTRA_ID_JUEGO") ?: ""
        tituloJuego = intent.getStringExtra("EXTRA_TITULO_JUEGO") ?: "Juego Desconocido"
        imagenUrl = intent.getStringExtra("EXTRA_IMAGEN_URL") ?: ""

        binding.tvDetalleTitulo.text = tituloJuego
        binding.ivDetallePortada.load(imagenUrl) { crossfade(true) }

        tiendasAdapter = TiendasAdapter(emptyList())
        binding.rvOfertasTiendas.layoutManager = LinearLayoutManager(this)
        binding.rvOfertasTiendas.adapter = tiendasAdapter

        viewModel.detalle.observe(this) { detalle ->
            if (detalle != null) {
                binding.tvDetalleTitulo.text = detalle.datosJuego.titulo
                binding.ivDetallePortada.load(detalle.datosJuego.imagenUrl) { crossfade(true) }
                binding.tvPrecioHistorico.text = "$${detalle.minimoHistorico.precio}"
                tiendasAdapter.actualizarDatos(detalle.tiendas)
            }
        }

        viewModel.enWishlist.observe(this) { guardado ->
            if (guardado) {
                binding.btnToggleWishlist.text = "Eliminar de Wishlist"
                binding.btnToggleWishlist.setBackgroundColor(
                    ContextCompat.getColor(this, android.R.color.holo_red_dark)
                )
            } else {
                binding.btnToggleWishlist.text = "Añadir a Wishlist"
                binding.btnToggleWishlist.setBackgroundColor(0xFF9B7CFF.toInt())
            }
        }

        binding.btnToggleWishlist.setOnClickListener {
            viewModel.alternarWishlist(usuarioId, idJuego, tituloJuego, imagenUrl)
        }

        if (usuarioId != -1 && idJuego.isNotEmpty()) {
            viewModel.inicializar(usuarioId, idJuego)
        }
    }
}