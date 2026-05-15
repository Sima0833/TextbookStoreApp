package com.example.textbookstoreapp.adapter

import android.content.Context
import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.textbookstoreapp.R
import com.example.textbookstoreapp.activities.BuyTextbookActivity
import com.example.textbookstoreapp.model.Textbook

class TextbookAdapter(
    private val context: Context,
    private val books: List<Textbook>
) : RecyclerView.Adapter<TextbookAdapter.BookViewHolder>() {

    // ViewHolder holds all views for one item
    class BookViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {

        val imgBook: ImageView = itemView.findViewById(R.id.imgBook)
        val tvTitle: TextView = itemView.findViewById(R.id.tvTitle)
        val tvAuthor: TextView = itemView.findViewById(R.id.tvAuthor)
        val tvPrice: TextView = itemView.findViewById(R.id.tvPrice)
        val tvSeller: TextView = itemView.findViewById(R.id.tvSeller)
        val btnDetails: Button = itemView.findViewById(R.id.btnDetails)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): BookViewHolder {

        val view = LayoutInflater.from(context)
            .inflate(R.layout.item_textbook, parent, false)

        return BookViewHolder(view)
    }

    override fun getItemCount(): Int {
        return books.size
    }

    override fun onBindViewHolder(holder: BookViewHolder, position: Int) {

        val book = books[position]

        // Set text
        holder.tvTitle.text = book.title
        holder.tvAuthor.text = book.author
        holder.tvPrice.text = book.price
        holder.tvSeller.text = "Seller: ${book.sellerName}"

        // Set image
        holder.imgBook.setImageResource(book.imageResId)

        // Open Buy screen on click
        holder.btnDetails.setOnClickListener {

            val intent = Intent(context, BuyTextbookActivity::class.java)

            intent.putExtra("title", book.title)
            intent.putExtra("author", book.author)
            intent.putExtra("price", book.price)
            intent.putExtra("description", book.description)
            intent.putExtra("imageResId", book.imageResId)
            intent.putExtra("sellerName", book.sellerName)

            context.startActivity(intent)
        }
    }
}