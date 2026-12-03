package com.example.safeme.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.example.safeme.R
import com.example.safeme.models.EmergencyNumber
import com.google.android.material.button.MaterialButton

class EmergencyNumberAdapter(
    private val numbers: List<EmergencyNumber>,
    private val onCallClick: (EmergencyNumber) -> Unit
) : RecyclerView.Adapter<EmergencyNumberAdapter.NumberViewHolder>() {

    class NumberViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val ivServiceIcon: ImageView = itemView.findViewById(R.id.ivServiceIcon)
        val tvServiceTitle: TextView = itemView.findViewById(R.id.tvServiceTitle)
        val tvServiceDesc: TextView = itemView.findViewById(R.id.tvServiceDesc)
        val tvNumberBadge: TextView = itemView.findViewById(R.id.tvNumberBadge)
        val btnCallEmergency: MaterialButton = itemView.findViewById(R.id.btnCallEmergency)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): NumberViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_emergency_number, parent, false)
        return NumberViewHolder(view)
    }

    override fun onBindViewHolder(holder: NumberViewHolder, position: Int) {
        val item = numbers[position]
        holder.tvServiceTitle.text = item.title
        holder.tvServiceDesc.text = item.description
        holder.tvNumberBadge.text = item.number
        holder.ivServiceIcon.setImageResource(item.iconResId)

        val color = ContextCompat.getColor(holder.itemView.context, item.badgeColorResId)
        holder.tvNumberBadge.setTextColor(color)

        holder.btnCallEmergency.setOnClickListener { onCallClick(item) }
    }

    override fun getItemCount(): Int = numbers.size
}
