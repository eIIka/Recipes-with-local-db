package com.example.myrecipes.viewmodel

import androidx.lifecycle.ViewModel
import com.example.myrecipes.R
import com.example.myrecipes.data.Recipe
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class RecipeViewModel : ViewModel() {
    private val _isDarkTheme = MutableStateFlow(false)
    val isDarkTheme: StateFlow<Boolean> = _isDarkTheme.asStateFlow()

    fun toggleTheme() {
        _isDarkTheme.value = !_isDarkTheme.value
    }

    private val _recipes = MutableStateFlow<List<Recipe>>(
        listOf(
            Recipe(1, "Паста Карбонара", "Італійська класика", "Паста, яйця, бекон, пармезан", "...", 25, "ЛЕГКО", R.drawable.ic_pasta),
            Recipe(2, "Цезар із куркою", "Легкий салат", "Куряче філе, салат айсберг...", "...", 15, "ЛЕГКО", R.drawable.ic_salad),
            Recipe(3, "Шоколадний торт", "Десерт", "Шоколад, борошно, яйця...", "...", 60, "СЕРЕДНЬО", R.drawable.ic_cake)
        )
    )
    val recipes: StateFlow<List<Recipe>> = _recipes.asStateFlow()

    fun getRecipeById(id: Int): Recipe? = _recipes.value.find { it.id == id }

    fun addRecipe(recipe: Recipe) {
        val currentList = _recipes.value.toMutableList()
        val newId = if (currentList.isEmpty()) 1 else currentList.maxOf { it.id } + 1
        currentList.add(recipe.copy(id = newId))
        _recipes.value = currentList
    }

    fun updateRecipe(updatedRecipe: Recipe) {
        val currentList = _recipes.value.toMutableList()
        val index = currentList.indexOfFirst { it.id == updatedRecipe.id }
        if (index != -1) {
            currentList[index] = updatedRecipe
            _recipes.value = currentList
        }
    }

    fun deleteRecipe(id: Int) {
        val currentList = _recipes.value.toMutableList()
        currentList.removeAll { it.id == id }
        _recipes.value = currentList
    }
}