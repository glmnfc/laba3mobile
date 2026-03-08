package com.example.laba3

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class TipAdapter(
    private val tips: List<Tip>,
    private val onItemClick: (Tip) -> Unit
) : RecyclerView.Adapter<TipAdapter.TipViewHolder>() {

    class TipViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val ivTipImage: ImageView = itemView.findViewById(R.id.ivTipImage)
        val tvDayNumber: TextView = itemView.findViewById(R.id.tvDayNumber)
        val tvTipTitle: TextView = itemView.findViewById(R.id.tvTipTitle)
        val tvTipDescription: TextView = itemView.findViewById(R.id.tvTipDescription)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TipViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_tip, parent, false)
        return TipViewHolder(view)
    }

    override fun onBindViewHolder(holder: TipViewHolder, position: Int) {
        val tip = tips[position]
        val context = holder.itemView.context

        holder.ivTipImage.setImageResource(tip.imageResId)
        holder.tvDayNumber.text = context.getString(R.string.day_format, tip.dayNumber)
        holder.tvTipTitle.text = context.getString(tip.titleResId)
        holder.tvTipDescription.text = context.getString(tip.descriptionResId)

        holder.itemView.setOnClickListener { onItemClick(tip) }
    }

    override fun getItemCount(): Int = tips.size
}
