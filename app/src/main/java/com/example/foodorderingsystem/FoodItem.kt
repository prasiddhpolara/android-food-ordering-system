package com.example.foodorderingsystem

data class FoodItem(
    val id: Int,
    val name: String,
    val category: String,
    val price: Double,
    val imageRes: Int,
    val rating: String,
    val time: String,
    val calories: String,
    val description: String
)
