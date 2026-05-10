package com.example.poeticvernissage

import android.content.res.Configuration
import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView

class MatchSilentAdapter(
    private val items: List<String>,
    private val itemIds: List<Int>,
    private val matchedIds: MutableSet<Int>,
    private val onItemClick: (Int) -> Unit,
    private val imageResIds: List<Int>? = null
) : RecyclerView.Adapter<MatchSilentAdapter.ViewHolder>() {

    private var selectedId: Int? = null

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val textView: TextView? = view.findViewById(android.R.id.text1)
        val imageView: ImageView? = view.findViewById(R.id.imageItem)
        val container: View = view
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_match, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val id = itemIds[position]
        val hasImage = imageResIds != null && position < imageResIds.size && imageResIds[position] != 0

        if (hasImage) {
            holder.textView?.visibility = View.GONE
            holder.imageView?.visibility = View.VISIBLE
            holder.imageView?.setImageResource(imageResIds!![position])
        } else {
            holder.textView?.visibility = View.VISIBLE
            holder.imageView?.visibility = View.GONE
            holder.textView?.text = items[position]
        }

        // Определяем тему
        val isDarkTheme = (holder.container.context.resources.configuration.uiMode and Configuration.UI_MODE_NIGHT_MASK) == Configuration.UI_MODE_NIGHT_YES
        val defaultTextColor = if (isDarkTheme) Color.WHITE else Color.BLACK

        when {
            matchedIds.contains(id) -> {
                holder.container.setBackgroundColor(ContextCompat.getColor(holder.container.context, R.color.matched_background))
                holder.textView?.setTextColor(ContextCompat.getColor(holder.container.context, R.color.matched_text))
            }
            selectedId == id -> {
                holder.container.setBackgroundColor(ContextCompat.getColor(holder.container.context, R.color.selected_background))
                holder.textView?.setTextColor(Color.BLACK)
            }
            else -> {
                holder.container.setBackgroundColor(Color.TRANSPARENT)
                holder.textView?.setTextColor(defaultTextColor)
            }
        }

        holder.itemView.setOnClickListener {
            onItemClick(id)
        }
    }

    override fun getItemCount(): Int = items.size

    fun setSelectedId(id: Int?) {
        selectedId = id
        notifyDataSetChanged()
    }
}