package com.example.textbookstoreapp.activities

import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.textbookstoreapp.R

class TextbookDetailsActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_textbook_details)

        val imgBook = findViewById<ImageView>(R.id.imgBook)
        val tvTitle = findViewById<TextView>(R.id.tvTitle)
        val tvAuthor = findViewById<TextView>(R.id.tvAuthor)
        val tvPrice = findViewById<TextView>(R.id.tvPrice)
        val tvDescription = findViewById<TextView>(R.id.tvDescription)

        val title = intent.getStringExtra("title")
        val author = intent.getStringExtra("author")
        val price = intent.getStringExtra("price")
        val description = intent.getStringExtra("description")
        val imageResId = intent.getIntExtra("imageResId", 0)

        tvTitle.text = title
        tvAuthor.text = author
        tvPrice.text = price
        tvDescription.text = description

        imgBook.setImageResource(imageResId)
    }
}