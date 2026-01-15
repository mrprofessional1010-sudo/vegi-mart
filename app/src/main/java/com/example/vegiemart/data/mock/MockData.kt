package com.example.vegiemart.data.mock

import com.example.vegiemart.data.model.Vegetable

object MockData {
    val vegetables = listOf(
        Vegetable("1", "Tomato", 40.0, "kg", "img_tomato", "Vegetables", true),
        Vegetable("2", "Onion", 35.0, "kg", "img_onion", "Vegetables", true),
        Vegetable("3", "Potato", 25.0, "kg", "img_potato", "Vegetables", true),
        Vegetable("4", "Carrot", 50.0, "kg", "img_carrot", "Vegetables", true),
        Vegetable("5", "Spinach", 30.0, "bunch", "img_spinach", "Leafy Greens", true),
        Vegetable("6", "Cauliflower", 45.0, "pc", "img_cauliflower", "Vegetables", false),
        Vegetable("7", "Broccoli", 120.0, "kg", "img_broccoli", "Exotic", true),
        Vegetable("8", "Capsicum", 60.0, "kg", "img_capsicum", "Vegetables", true),
        Vegetable("9", "Brinjal", 30.0, "kg", "img_brinjal", "Vegetables", true),
        Vegetable("10", "Lady Finger", 40.0, "kg", "img_ladyfinger", "Vegetables", true)
    )
}
