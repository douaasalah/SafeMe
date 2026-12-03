package com.example.safeme.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.safeme.R
import com.example.safeme.models.SafetyTip

class SafetyTipAdapter(
    private val tips: List<SafetyTip>
) : RecyclerView.Adapter<SafetyTipAdapter.TipViewHolder>() {

    class TipViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val ivTipIcon: ImageView = itemView.findViewById(R.id.ivTipIcon)
        val tvTipCategory: TextView = itemView.findViewById(R.id.tvTipCategory)
        val tvTipTitle: TextView = itemView.findViewById(R.id.tvTipTitle)
        val tvTipSummary: TextView = itemView.findViewById(R.id.tvTipSummary)
        val layoutSteps: LinearLayout = itemView.findViewById(R.id.layoutSteps)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TipViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_safety_tip, parent, false)
        return TipViewHolder(view)
    }

    override fun onBindViewHolder(holder: TipViewHolder, position: Int) {
        val tip = tips[position]
        holder.tvTipCategory.text = tip.category.uppercase()
        holder.tvTipTitle.text = tip.title
        holder.tvTipSummary.text = tip.summary
        holder.ivTipIcon.setImageResource(tip.iconResId)

        holder.layoutSteps.removeAllViews()
        tip.steps.forEachIndexed { index, stepText ->
            val stepView = TextView(holder.itemView.context).apply {
                text = "${index + 1}. $stepText"
                setTextColor(context.getColor(R.color.text_primary))
                textSize = 14f
                setPadding(0, 4, 0, 4)
            }
            holder.layoutSteps.addView(stepView)
        }
    }

    override fun getItemCount(): Int = tips.size
}
