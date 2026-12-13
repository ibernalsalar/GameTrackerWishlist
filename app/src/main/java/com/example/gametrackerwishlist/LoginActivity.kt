package com.example.gametrackerwishlist

import android.content.Intent
import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.example.gametrackerwishlist.databinding.ActivityLoginBinding
import com.google.android.material.snackbar.Snackbar

class LoginActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLoginBinding
    private val viewModel: LoginViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnLogin.setOnClickListener {
            viewModel.comprobarUsuario(binding.etUsername.text?.toString().orEmpty())
        }

        viewModel.errorCampoVacio.observe(this) { vacio ->
            if (vacio) {
                Snackbar.make(binding.root, "Introduce un nombre de usuario", Snackbar.LENGTH_SHORT).show()
                viewModel.limpiarErrorCampoVacio()
            }
        }

        viewModel.usuarioNuevoParaConfirmar.observe(this) { nombreNuevo ->
            if (nombreNuevo != null) {
                AlertDialog.Builder(this)
                    .setTitle("Usuario no encontrado")
                    .setMessage("El perfil \"$nombreNuevo\" no existe. ¿Deseas crear un nuevo perfil y acceder?")
                    .setNegativeButton("Cancelar", null)
                    .setPositiveButton("Crear Perfil y Entrar") { _, _ ->
                        viewModel.crearPerfilYEntrar(nombreNuevo)
                    }
                    .show()
                viewModel.limpiarConfirmacion()
            }
        }

        viewModel.usuarioLogueado.observe(this) { usuario ->
            if (usuario != null) {
                val intent = Intent(this, DashboardActivity::class.java)
                intent.putExtra("EXTRA_USUARIO_ID", usuario.id)
                intent.putExtra("EXTRA_NOMBRE_USUARIO", usuario.nombre)
                startActivity(intent)
                viewModel.limpiarUsuarioLogueado()
            }
        }
    }
}