package com.example.gametrackerwishlist

import android.annotation.SuppressLint
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import coil.load
import com.example.gametrackerwishlist.databinding.ActivityItemWihslistBinding

class WishlistAdapter(
    private var lista: List<JuegoWishlist>,
    private val onClick: (JuegoWishlist) -> Unit
) : RecyclerView.Adapter<WishlistAdapter.WishlistViewHolder>() {

    class WishlistViewHolder(val binding: ActivityItemWihslistBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): WishlistViewHolder {
        val binding = ActivityItemWihslistBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return WishlistViewHolder(binding)
    }

    override fun onBindViewHolder(holder: WishlistViewHolder, position: Int) {
        val juego = lista[position]
        holder.binding.tvTituloWishlist.text = juego.titulo
        holder.binding.ivCoverWishlist.load(juego.imagenUrl) { crossfade(true) }
        holder.binding.root.setOnClickListener { onClick(juego) }
    }

    override fun getItemCount(): Int = lista.size

    @SuppressLint("NotifyDataSetChanged")
    fun actualizarDatos(nuevaLista: List<JuegoWishlist>) {
        lista = nuevaLista
        notifyDataSetChanged()
    }
}