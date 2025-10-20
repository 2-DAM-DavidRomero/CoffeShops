package com.example.coffeshops

import android.annotation.SuppressLint
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.PopupMenu
import android.widget.RatingBar
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class CardAdapter(private val lista: MutableList<Card>) :
    RecyclerView.Adapter<CardAdapter.CargarDatos>() {

    class CargarDatos(view: View) : RecyclerView.ViewHolder(view) {
        val imagenCard: ImageView = view.findViewById(R.id.imgCard)
        val titulo: TextView = view.findViewById(R.id.tituloCard)
        val subtitulo: TextView = view.findViewById(R.id.subtituloCard)
        val estrellas: RatingBar = view.findViewById(R.id.ratingBarCard)
        val puntuacion: TextView = view.findViewById(R.id.puntuacionCard)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CargarDatos {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.card, parent, false)
        return CargarDatos(view)
    }

    @SuppressLint("ClickableViewAccessibility")
    override fun onBindViewHolder(holder:CargarDatos, position: Int) {
        val item = lista[position]
        holder.imagenCard.setImageResource(item.idImg)
        holder.titulo.text = item.titulo
        holder.subtitulo.text = item.subtitulo

        holder.estrellas.setOnTouchListener { ratingBar, event ->
            val rating = holder.estrellas.rating
            holder.puntuacion.text = String.format("%.1f", rating)
            false
        }

    }

    override fun getItemCount() = lista.size


    }