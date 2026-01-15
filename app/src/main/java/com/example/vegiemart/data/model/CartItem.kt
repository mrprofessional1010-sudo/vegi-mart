package com.example.vegiemart.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "cart_items")
data class CartItem(
    @PrimaryKey val vegetableId: String,
    val name: String,
    val price: Double,
    val unit: String,
    val imageUrl: String,
    var quantity: Int,
    val timestamp: Long = System.currentTimeMillis()
)
