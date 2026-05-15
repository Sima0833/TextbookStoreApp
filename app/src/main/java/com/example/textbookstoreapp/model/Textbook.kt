package com.example.textbookstoreapp.model

import java.io.Serializable

data class Textbook(
    val title: String,
    val author: String,
    val course: String,
    val price: String,
    val description: String,
    val imageResId: Int,
    val sellerName: String
) : Serializable