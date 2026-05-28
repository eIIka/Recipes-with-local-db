package com.example.myrecipes.data

data class Recipe(
    val id: Int,
    val name: String,
    val description: String,
    val ingredients: String,
    val instructions: String,
    val timeMinutes: Int,
    val difficulty: String,
    val imageResId: Int? = null,
    val imageUri: String? = null
)