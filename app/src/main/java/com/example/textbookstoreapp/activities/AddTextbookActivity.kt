package com.example.textbookstoreapp.activities

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import com.example.textbookstoreapp.R
import com.example.textbookstoreapp.activities.TextbookDetailsActivity

class AddTextbookActivity : AppCompatActivity() {

    private lateinit var imgBook: ImageView
    private var imageUri: Uri? = null

    private val imagePicker =
        registerForActivityResult(ActivityResultContracts.GetContent()) { uri: Uri? ->
            if (uri != null) {
                imageUri = uri
                imgBook.setImageURI(uri)
            }
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_textbook)

        imgBook = findViewById(R.id.imgBook)

        val btnSelectImage = findViewById<Button>(R.id.btnSelectImage)
        val etTitle = findViewById<EditText>(R.id.etTitle)
        val etAuthor = findViewById<EditText>(R.id.etAuthor)
        val etPrice = findViewById<EditText>(R.id.etPrice)
        val etDescription = findViewById<EditText>(R.id.etDescription)
        val btnNext = findViewById<Button>(R.id.btnNext)

        btnNext.setOnClickListener {

            if (etTitle.text.toString().isEmpty()) {
                etTitle.error = "Enter title"
                return@setOnClickListener
            }

            if (etAuthor.text.toString().isEmpty()) {
                etAuthor.error = "Enter author"
                return@setOnClickListener
            }

            if (etPrice.text.toString().isEmpty()) {
                etPrice.error = "Enter price"
                return@setOnClickListener
            }

            if (etDescription.text.toString().isEmpty()) {
                etDescription.error = "Enter description"
                return@setOnClickListener
            }

            startActivity(
                Intent(this, TextbookListActivity::class.java)
            )
        }
    }
}