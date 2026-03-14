package com.projectOne.grayMattox

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class AppUsageAdapter(private val items: List<AppUsageModel>) :
    RecyclerView.Adapter<AppUsageAdapter.ViewHolder>() {

    // ViewHolder caches references to all views in one row
    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val ivAppIcon: ImageView = itemView.findViewById(R.id.ivAppIcon)
        val tvAppName: TextView = itemView.findViewById(R.id.tvAppName)
        val tvUsageTime: TextView = itemView.findViewById(R.id.tvUsageTime)
        val viewUsageBar: View = itemView.findViewById(R.id.viewUsageBar)
    }

    // Called when RecyclerView needs a new empty row
    // LayoutInflater converts the XML file into actual View objects
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_app_usage, parent, false)
        return ViewHolder(view)
    }

    // Called when RecyclerView wants to fill a row with data
    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = items[position]

        holder.tvAppName.text = item.appName
        holder.tvUsageTime.text = formatTime(item.usageTimeMs)

        if (item.icon != null) {
            holder.ivAppIcon.setImageDrawable(item.icon)
        } else {
            holder.ivAppIcon.setImageResource(android.R.drawable.sym_def_app_icon)
        }

        // Set bar width as a percentage of the longest app's time
        // We use post() so the bar's parent has finished measuring itself first
        val maxTime = items.firstOrNull()?.usageTimeMs ?: 1L
        val percentage = item.usageTimeMs.toFloat() / maxTime.toFloat()
        holder.viewUsageBar.post {
            val parentWidth = (holder.viewUsageBar.parent as View).width
            val targetWidth = (parentWidth * percentage).toInt()
            holder.viewUsageBar.layoutParams.width = targetWidth
            holder.viewUsageBar.requestLayout()
        }
    }

    override fun getItemCount(): Int = items.size

    private fun formatTime(timeMs: Long): String {
        val totalSeconds = timeMs / 1000
        val hours = totalSeconds / 3600
        val minutes = (totalSeconds % 3600) / 60
        val seconds = totalSeconds % 60
        return when {
            hours > 0 -> "${hours}h ${minutes}m ${seconds}s"
            minutes > 0 -> "${minutes}m ${seconds}s"
            else -> "${seconds}s"
        }
    }
}