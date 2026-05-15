package com.example.textbookstoreapp.activities

import android.content.Intent
import android.os.Bundle
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity
import androidx.core.widget.addTextChangedListener
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.textbookstoreapp.R
import com.example.textbookstoreapp.model.Textbook
import com.example.textbookstoreapp.adapter.TextbookAdapter
import com.google.android.material.floatingactionbutton.FloatingActionButton

class TextbookListActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_textbook_list)

        val recyclerView = findViewById<RecyclerView>(R.id.recyclerView)
        val btnAdd = findViewById<FloatingActionButton>(R.id.btnAdd)
        val etSearch = findViewById<EditText>(R.id.etSearch)

        val books = listOf(
            Textbook(
                "Understanding Architecture",
                "Mohd. Shadab Khan",
                "Architecture",
                "R200",
                "Good condition textbook",
                R.drawable.book1,
                "Sukuse Luve"
            ),
            Textbook(
                "Law A Level",
                "Sarah Davies",
                "Law",
                "R250",
                "Excellent condition",
                R.drawable.book2,
                "Enzo Zolisa"
            )
        )

        var filteredList = books

        val adapter = TextbookAdapter(this, filteredList)
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = adapter

        etSearch.addTextChangedListener { text ->
            filteredList = books.filter {
                it.title.contains(text.toString(), ignoreCase = true) ||
                        it.author.contains(text.toString(), ignoreCase = true)
            }

            recyclerView.adapter = TextbookAdapter(this, filteredList)
        }

        btnAdd.setOnClickListener {
            startActivity(
                Intent(this, AddTextbookActivity::class.java)
            )
        }
    }
}