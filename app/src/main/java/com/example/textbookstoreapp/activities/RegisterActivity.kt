package com.example.textbookstoreapp.activities

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity
import com.example.textbookstoreapp.R

class RegisterActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register)

        val etName = findViewById<EditText>(R.id.etName)
        val etEmail = findViewById<EditText>(R.id.etEmail)
        val etPassword = findViewById<EditText>(R.id.etPassword)
        val etPhone = findViewById<EditText>(R.id.etPhone)
        val etUniversity = findViewById<EditText>(R.id.etUniversity)

        val btnRegister = findViewById<Button>(R.id.btnRegister)

        btnRegister.setOnClickListener {

            if (etName.text.toString().isEmpty()) {
                etName.error = "Enter name"
                return@setOnClickListener
            }

            if (etEmail.text.toString().isEmpty()) {
                etEmail.error = "Enter email"
                return@setOnClickListener
            }

            if (etPassword.text.toString().isEmpty()) {
                etPassword.error = "Enter password"
                return@setOnClickListener
            }

            startActivity(
                Intent(this, TextbookListActivity::class.java)
            )
        }
    }
}