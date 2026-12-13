package com.example.gametrackerwishlist

import android.annotation.SuppressLint
import android.graphics.Paint
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import coil.load
import com.example.gametrackerwishlist.databinding.ActivityItemCatalogoBinding

class CatalogoAdapter(
    private var lista: List<JuegoOferta>,
    private val onClick: (JuegoOferta) -> Unit
) : RecyclerView.Adapter<CatalogoAdapter.CatalogoViewHolder>() {

    class CatalogoViewHolder(val binding: ActivityItemCatalogoBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CatalogoViewHolder {
        val binding = ActivityItemCatalogoBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return CatalogoViewHolder(binding)
    }

    override fun onBindViewHolder(holder: CatalogoViewHolder, position: Int) {
        val juego = lista[position]
        holder.binding.tvTituloCatalogo.text = juego.titulo
        holder.binding.tvPrecioOriginal.text = "$${juego.precioOriginal}"
        holder.binding.tvPrecioOriginal.paintFlags =
            holder.binding.tvPrecioOriginal.paintFlags or Paint.STRIKE_THRU_TEXT_FLAG
        holder.binding.tvPrecioRebajado.text = "$${juego.precioRebajado}"
        holder.binding.ivCoverCatalogo.load(juego.imagenUrl) { crossfade(true) }
        holder.binding.root.setOnClickListener { onClick(juego) }
    }

    override fun getItemCount(): Int = lista.size

    @SuppressLint("NotifyDataSetChanged")
    fun actualizarDatos(nuevaLista: List<JuegoOferta>) {
        lista = nuevaLista
        notifyDataSetChanged()
    }
}