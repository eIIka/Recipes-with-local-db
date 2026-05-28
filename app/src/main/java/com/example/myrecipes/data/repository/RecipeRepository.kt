package com.example.myrecipes.data.repository

import com.example.myrecipes.data.Recipe
import com.example.myrecipes.data.local.dao.RecipeDao
import com.example.myrecipes.data.mapper.toDomain
import com.example.myrecipes.data.mapper.toEntity
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class RecipeRepository(private val recipeDao: RecipeDao) {

    val allRecipes: Flow<List<Recipe>> = recipeDao.getAllRecipes().map { entities ->
        entities.map { it.toDomain() }
    }

    suspend fun insert(recipe: Recipe) {
        recipeDao.insertRecipe(recipe.toEntity())
    }

    suspend fun update(recipe: Recipe) {
        recipeDao.updateRecipe(recipe.toEntity())
    }

    suspend fun delete(recipe: Recipe) {
        recipeDao.deleteRecipe(recipe.toEntity())
    }
}