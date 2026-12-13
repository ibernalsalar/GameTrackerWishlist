package com.example.gametrackerwishlist

import android.content.Intent
import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.example.gametrackerwishlist.databinding.ActivityDashboardBinding

class DashboardActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDashboardBinding
    private val viewModel: DashboardViewModel by viewModels()
    private var usuarioId = -1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDashboardBinding.inflate(layoutInflater)
        setContentView(binding.root)

        usuarioId = intent.getIntExtra("EXTRA_USUARIO_ID", -1)
        val nombreUsuario = intent.getStringExtra("EXTRA_NOMBRE_USUARIO") ?: "Usuario"
        binding.tvWelcome.text = "¡Bienvenido, $nombreUsuario!"

        viewModel.totalJuegos.observe(this) { total ->
            binding.tvWishlistCount.text = total.toString()
        }

        binding.btnGoCatalog.setOnClickListener {
            val intent = Intent(this, CatalogoActivity::class.java)
            intent.putExtra("EXTRA_USUARIO_ID", usuarioId)
            startActivity(intent)
        }

        binding.btnGoWishlist.setOnClickListener {
            val intent = Intent(this, WishlistActivity::class.java)
            intent.putExtra("EXTRA_USUARIO_ID", usuarioId)
            startActivity(intent)
        }
    }

    override fun onResume() {
        super.onResume()
        if (usuarioId != -1) {
            viewModel.cargarContador(usuarioId)
        }
    }
}