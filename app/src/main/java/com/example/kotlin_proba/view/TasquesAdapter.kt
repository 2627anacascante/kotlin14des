package com.example.kotlin_proba.view

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.kotlin_proba.model.Tasca
import com.example.kotlin_proba.R



// Adapter per RecyclerView
class TasquesAdapter(private val listener: onTascaClickListener) : RecyclerView.Adapter<TascaViewHolder>() {

    private var tasques = listOf<Tasca>()

    fun setTasques(novesTasques: List<Tasca>) {
        tasques = novesTasques
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TascaViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_tasca, parent, false)
        return TascaViewHolder(view)
    }

    override fun onBindViewHolder(holder: TascaViewHolder, position: Int) {
        holder.renderitza(tasques[position])
        holder.itemView.setOnClickListener {
            listener.onTascaClick(tasques[position])
        }
    }

    override fun getItemCount(): Int {
        return tasques.size
    }

}