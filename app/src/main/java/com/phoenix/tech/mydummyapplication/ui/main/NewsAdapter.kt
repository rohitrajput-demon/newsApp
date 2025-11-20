package com.phoenix.tech.mydummyapplication.ui.main


import android.R
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import coil.load
import com.phoenix.tech.mydummyapplication.data.models.Article
import com.phoenix.tech.mydummyapplication.databinding.ItemArticleBinding

class NewsAdapter(
    private val listener: OnItemClickListener
) : ListAdapter<Article, NewsAdapter.NewsViewHolder>(DiffCallback) {

    interface OnItemClickListener {
        fun onItemClick(url: String?)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): NewsViewHolder {
        val binding = ItemArticleBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return NewsViewHolder(binding)
    }

    override fun onBindViewHolder(holder: NewsViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class NewsViewHolder(private val binding: ItemArticleBinding) :
        RecyclerView.ViewHolder(binding.root) {

        init {
            binding.root.setOnClickListener {
                val position = adapterPosition
                if (position != RecyclerView.NO_POSITION) {
                    val article = getItem(position)
                    listener.onItemClick(article.url)
                }
            }
        }

        fun bind(article: Article) {
            binding.title.text = article.title ?: "(No Title)"
            binding.description.text = article.description ?: ""
            binding.publishedAt.text = article.publishedAt ?: ""

            if (!article.urlToImage.isNullOrEmpty()) {
                binding.image.load(article.urlToImage) {
                    crossfade(true)
                    placeholder(R.color.transparent)
                }
            } else {
                binding.image.setImageResource(R.color.transparent)
            }
        }
    }

    object DiffCallback : DiffUtil.ItemCallback<Article>() {
        override fun areItemsTheSame(oldItem: Article, newItem: Article): Boolean {
            return oldItem.url == newItem.url
        }

        override fun areContentsTheSame(oldItem: Article, newItem: Article): Boolean {
            return oldItem == newItem
        }
    }
}
