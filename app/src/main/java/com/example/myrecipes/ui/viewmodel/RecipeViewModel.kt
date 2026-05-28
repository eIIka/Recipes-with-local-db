package com.example.myrecipes.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myrecipes.data.Recipe
import com.example.myrecipes.data.repository.RecipeRepository
import com.example.myrecipes.data.ThemePreferences
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class RecipeViewModel(
    private val repository: RecipeRepository,
    private val themePreferences: ThemePreferences
) : ViewModel() {

    val isDarkTheme: StateFlow<Boolean> = themePreferences.isDarkThemeFlow
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = false
        )

    fun toggleTheme() {
        viewModelScope.launch {
            val currentTheme = isDarkTheme.value
            themePreferences.saveTheme(!currentTheme)
        }
    }
    val recipes: StateFlow<List<Recipe>> = repository.allRecipes
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    fun getRecipeById(id: Int): Recipe? {
        return recipes.value.find { it.id == id }
    }

    fun addRecipe(recipe: Recipe) {
        viewModelScope.launch {
            repository.insert(recipe)
        }
    }

    fun updateRecipe(recipe: Recipe) {
        viewModelScope.launch {
            repository.update(recipe)
        }
    }

    fun deleteRecipe(id: Int) {
        viewModelScope.launch {
            val recipeToDelete = getRecipeById(id)
            if (recipeToDelete != null) {
                repository.delete(recipeToDelete)
            }
        }
    }
}