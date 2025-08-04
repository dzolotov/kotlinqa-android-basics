package com.example.contentproviderdemo.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.contentproviderdemo.models.DataItem
import com.example.contentproviderdemo.models.DataType

class DataAdapter : RecyclerView.Adapter<DataAdapter.DataViewHolder>() {
    
    private var items: List<DataItem> = emptyList()
    
    fun updateData(newItems: List<DataItem>) {
        items = newItems
        notifyDataSetChanged()
    }
    
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): DataViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(android.R.layout.simple_list_item_2, parent, false)
        return DataViewHolder(view)
    }
    
    override fun onBindViewHolder(holder: DataViewHolder, position: Int) {
        holder.bind(items[position])
    }
    
    override fun getItemCount(): Int = items.size
    
    class DataViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val titleView: TextView = itemView.findViewById(android.R.id.text1)
        private val descriptionView: TextView = itemView.findViewById(android.R.id.text2)
        
        fun bind(item: DataItem) {
            val typePrefix = when (item.type) {
                DataType.CONTACT -> "📞"
                DataType.IMAGE -> "🖼️"
                DataType.NOTE -> "📝"
            }
            titleView.text = "$typePrefix ${item.title}"
            descriptionView.text = item.description
        }
    }
}