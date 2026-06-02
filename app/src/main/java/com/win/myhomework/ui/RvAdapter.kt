package com.win.myhomework.ui

import android.graphics.Color
import android.view.View
import android.widget.TextView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.win.myhomework.R
import com.win.myhomework.model.MainPageData.Feature
import java.util.Date

/**
 * Created by p_dmweidu on 2026/6/1
 * Desc: RecyclerView Adapter for displaying earthquake data
 *
 * Simple implementation of RecyclerView.Adapter
 */
class RvAdapter() :
    ListAdapter<Feature, RvAdapter.ViewHolder>(EarthquakeDiffCallback()) {

    var onclickAction: ((Feature) -> Unit)? = null

    private val dateFormat = java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss")


    override fun onCreateViewHolder(parent: android.view.ViewGroup, viewType: Int): ViewHolder {
        val view = android.view.LayoutInflater.from(parent.context)
            .inflate(R.layout.item_earthquake, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = currentList?.get(position)
        with(holder) {
            tvTitle.text = item?.properties?.title
            tvPlace.text = item?.properties?.place
            val timeInMillis = item?.properties?.time ?: 0L
            val date = Date(timeInMillis)

            tvTime.text = dateFormat.format(date)

            val mag: Double? = item?.properties?.mag

            if ((mag ?: 0.0) > 7.5) {
                tvTitle.setTextColor(Color.RED) // 大地震标红
            } else {
                tvTitle.setTextColor(Color.BLACK)
            }

            itemView.setOnClickListener {
                item?.let { feature ->
                    onclickAction?.invoke(feature)
                }
            }
        }

    }

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvTitle: TextView = itemView.findViewById(R.id.tv_title)
        val tvPlace: TextView = itemView.findViewById(R.id.tv_place)
        val tvTime: TextView = itemView.findViewById(R.id.tv_time)
    }

    class EarthquakeDiffCallback : DiffUtil.ItemCallback<Feature>() {

        /**
         * When the item is the same
         */
        override fun areItemsTheSame(oldItem: Feature, newItem: Feature): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: Feature, newItem: Feature): Boolean {
            return oldItem == newItem
        }
    }
}