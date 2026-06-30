package com.example.fitpath.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.example.fitpath.R
import com.example.fitpath.databinding.ItemWorkoutDayBinding
import com.example.fitpath.model.WorkoutDay

class WorkoutAdapter(
    private var days: List<WorkoutDay>,
    private val onItemClick: (WorkoutDay) -> Unit
) : RecyclerView.Adapter<WorkoutAdapter.WorkoutViewHolder>() {

    class WorkoutViewHolder(val binding: ItemWorkoutDayBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): WorkoutViewHolder {
        val binding = ItemWorkoutDayBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return WorkoutViewHolder(binding)
    }

    override fun onBindViewHolder(holder: WorkoutViewHolder, position: Int) {
        val day = days[position]
        holder.binding.tvDayTitle.text = day.title
        
        val context = holder.itemView.context
        if (day.isCompleted) {
            holder.binding.ivCheck.setColorFilter(ContextCompat.getColor(context, R.color.accent_blue))
            holder.itemView.alpha = 1.0f
        } else {
            // Check if it's the next available day (first uncompleted)
            // Note: Since we don't know the full list status here easily without passing more info,
            // we'll keep it simple: always clickable but visually distinct if uncompleted.
            holder.binding.ivCheck.setColorFilter(ContextCompat.getColor(context, R.color.text_secondary))
            holder.itemView.alpha = 0.8f
        }

        holder.itemView.setOnClickListener { onItemClick(day) }
    }

    override fun getItemCount() = days.size

    fun updateData(newDays: List<WorkoutDay>) {
        days = newDays
        notifyDataSetChanged()
    }
}
