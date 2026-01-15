package com.example.vegiemart.data.model

data class Vegetable(
    val id: String,
    val name: String,
    val price: Double,
    val unit: String, // "kg", "pc", "bunch"
    val imageUrl: String, // Use local drawable for now
    val category: String,
    val inStock: Boolean = true,
    val description: String = "",
    val nutritionInfo: String = ""
)
