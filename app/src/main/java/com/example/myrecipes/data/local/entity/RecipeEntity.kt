package com.example.myrecipes.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "recipes")
data class RecipeEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val name: String,
    val description: String,
    val ingredients: String,
    val instructions: String,
    val timeMinutes: Int,
    val difficulty: String,
    val imageResId: Int? = null,
    val imageUri: String? = null
)