package com.utem.avisosapp

import android.annotation.SuppressLint
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

/** Pinta cada aviso en la lista (RecyclerView) */
class AvisosAdapter : RecyclerView.Adapter<AvisosAdapter.AvisoViewHolder>() {

    private val avisos = mutableListOf<Aviso>()

    class AvisoViewHolder(vista: View) : RecyclerView.ViewHolder(vista) {
        val txtTitulo: TextView = vista.findViewById(R.id.txtTitulo)
        val txtMensaje: TextView = vista.findViewById(R.id.txtMensaje)
        val txtFecha: TextView = vista.findViewById(R.id.txtFecha)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): AvisoViewHolder {
        val vista = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_aviso, parent, false)
        return AvisoViewHolder(vista)
    }

    override fun onBindViewHolder(holder: AvisoViewHolder, position: Int) {
        val aviso = avisos[position]
        holder.txtTitulo.text = aviso.titulo
        holder.txtMensaje.text = aviso.mensaje
        holder.txtFecha.text = aviso.fecha
    }

    override fun getItemCount() = avisos.size

    @SuppressLint("NotifyDataSetChanged")
    fun actualizar(nuevos: List<Aviso>) {
        avisos.clear()
        avisos.addAll(nuevos)
        notifyDataSetChanged()
    }
}
