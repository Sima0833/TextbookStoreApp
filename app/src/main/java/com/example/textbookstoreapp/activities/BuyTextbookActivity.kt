package com.example.textbookstoreapp.activities

import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.textbookstoreapp.R

class BuyTextbookActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_buy_textbook)

        val imgBook = findViewById<ImageView>(R.id.imgBook)
        val tvTitle = findViewById<TextView>(R.id.tvTitle)
        val tvAuthor = findViewById<TextView>(R.id.tvAuthor)
        val tvPrice = findViewById<TextView>(R.id.tvPrice)
        val tvDescription = findViewById<TextView>(R.id.tvDescription)
        val tvSeller = findViewById<TextView>(R.id.tvSeller)
        val btnBuy = findViewById<Button>(R.id.btnBuy)

        val title = intent.getStringExtra("title")
        val author = intent.getStringExtra("author")
        val price = intent.getStringExtra("price")
        val description = intent.getStringExtra("description")
        val seller = intent.getStringExtra("sellerName")
        val imageResId = intent.getIntExtra("imageResId", 0)

        tvTitle.text = title ?: "No Title"
        tvAuthor.text = author ?: "No Author"
        tvPrice.text = price ?: "No Price"
        tvDescription.text = description ?: "No Description"

        tvSeller.text = "Sold by: ${seller ?: "Unknown"}"

        if (imageResId != 0) {
            imgBook.setImageResource(imageResId)
        }

        btnBuy.setOnClickListener {
            Toast.makeText(this, "Purchase successful!", Toast.LENGTH_SHORT).show()
        }
    }
}