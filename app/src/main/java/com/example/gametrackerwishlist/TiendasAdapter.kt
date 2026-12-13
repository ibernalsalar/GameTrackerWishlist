package com.example.gametrackerwishlist

import android.annotation.SuppressLint
import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.TwoLineListItem
import androidx.recyclerview.widget.RecyclerView

class TiendasAdapter(
    private var lista: List<OfertaTienda>
) : RecyclerView.Adapter<TiendasAdapter.TiendaViewHolder>() {

    class TiendaViewHolder(val view: TwoLineListItem) : RecyclerView.ViewHolder(view)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TiendaViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(android.R.layout.simple_list_item_2, parent, false) as TwoLineListItem
        return TiendaViewHolder(view)
    }

    override fun onBindViewHolder(holder: TiendaViewHolder, position: Int) {
        val tienda = lista[position]
        val ahorro = tienda.descuento.toDoubleOrNull()?.toInt() ?: 0
        holder.view.text1.text = "Tienda #${tienda.idTienda} · -$ahorro%"
        holder.view.text2.text = "$${tienda.precio}"
    }

    override fun getItemCount(): Int = lista.size

    @SuppressLint("NotifyDataSetChanged")
    fun actualizarDatos(nuevaLista: List<OfertaTienda>) {
        lista = nuevaLista
        notifyDataSetChanged()
    }
}