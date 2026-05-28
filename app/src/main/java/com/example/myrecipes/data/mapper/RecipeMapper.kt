package com.example.myrecipes.data.mapper

import com.example.myrecipes.data.Recipe
import com.example.myrecipes.data.local.entity.RecipeEntity

fun RecipeEntity.toDomain(): Recipe {
    return Recipe(id, name, description, ingredients, instructions, timeMinutes, difficulty, imageResId, imageUri)
}

fun Recipe.toEntity(): RecipeEntity {
    return RecipeEntity(id, name, description, ingredients, instructions, timeMinutes, difficulty, imageResId, imageUri)
}