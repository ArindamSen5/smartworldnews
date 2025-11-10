package com.smartworldnews

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.smartworldnews.databinding.ItemArticleBinding

class NewsAdapter(private val onClick: (MainActivity.Article) -> Unit) : RecyclerView.Adapter<NewsAdapter.VH>() {
    private val items = mutableListOf<MainActivity.Article>()
    fun submitList(list: List<MainActivity.Article>) {
        items.clear()
        items.addAll(list)
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val binding = ItemArticleBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return VH(binding)
    }

    override fun onBindViewHolder(holder: VH, position: Int) {
        val a = items[position]
        holder.binding.title.text = a.title ?: "Untitled"
        holder.binding.summary.text = a.summary ?: ""
        holder.binding.source.text = a.source ?: ""
        holder.itemView.setOnClickListener { onClick(a) }
    }

    override fun getItemCount(): Int = items.size

    class VH(val binding: ItemArticleBinding) : RecyclerView.ViewHolder(binding.root)
}
