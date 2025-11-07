package com.example.minibookreader.model

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.minibookreader.R

class BookAdapter(
    private val books: List<Book>,
    private val onBookClick: (Book) -> Unit
) : RecyclerView.Adapter<BookAdapter.BookViewHolder>() {

    inner class BookViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val thumbnail: ImageView = itemView.findViewById(R.id.IvThumbnail)
        val title: TextView = itemView.findViewById(R.id.TvTitle)
        val description: TextView = itemView.findViewById(R.id.TvDesc)

        fun bind(buku: Book) {
            title.text = buku.title
            description.text = buku.description

            Glide.with(itemView.context)
                .load(buku.cover_image)
                .centerCrop()
                .placeholder(R.mipmap.example_pic)
                .error(R.mipmap.example_pic)
                .into(thumbnail)

            itemView.setOnClickListener {
                onBookClick(buku)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): BookViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_book, parent, false)
        return BookViewHolder(view)
    }

    override fun onBindViewHolder(holder: BookViewHolder, position: Int) {
        holder.bind(books[position])
    }

    override fun getItemCount(): Int = books.size
}