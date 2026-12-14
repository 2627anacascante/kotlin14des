package com.example.kotlin_proba.view

import android.view.View
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.example.kotlin_proba.model.Categoria
import com.example.kotlin_proba.model.Estat
import com.example.kotlin_proba.R
import com.example.kotlin_proba.model.Tasca


class TascaViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {


    private val nom: TextView = itemView.findViewById(R.id.nom)
    private val categoria: TextView = itemView.findViewById(R.id.categoria)
    private val data: TextView = itemView.findViewById(R.id.data)
    private val estat: TextView = itemView.findViewById(R.id.estat)

    fun renderitza(tasca: Tasca) {
        nom.text = tasca.nom
        categoria.text = tasca.categoria.nom as CharSequence?
        data.text = tasca.data
        estat.text = tasca.estat.nom as CharSequence?


        val colorTasca = when (tasca.estat) {
            Estat.NoComencada -> R.color.nocomencada
            Estat.EnCurs -> R.color.encurs
            Estat.Finalitzada -> R.color.finalitzada
        }
        estat.setTextColor(ContextCompat.getColor(itemView.context, colorTasca))
    }

}