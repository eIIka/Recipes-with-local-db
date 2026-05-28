package com.example.myrecipes

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.myrecipes.data.local.database.RecipeDatabase
import com.example.myrecipes.data.repository.RecipeRepository
import com.example.myrecipes.data.ThemePreferences
import com.example.myrecipes.navigation.RecipeApp
import com.example.myrecipes.ui.theme.MyRecipesTheme
import com.example.myrecipes.ui.viewmodel.RecipeViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val database = RecipeDatabase.getDatabase(this)
        val repository = RecipeRepository(database.recipeDao())

        val themePreferences = ThemePreferences(this)

        val factory = object : ViewModelProvider.Factory {
            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                if (modelClass.isAssignableFrom(RecipeViewModel::class.java)) {
                    @Suppress("UNCHECKED_CAST")
                    return RecipeViewModel(repository, themePreferences) as T
                }
                throw IllegalArgumentException("Unknown ViewModel class")
            }
        }

        setContent {
            val viewModel: RecipeViewModel = viewModel(factory = factory)
            val isDarkTheme by viewModel.isDarkTheme.collectAsState()

            MyRecipesTheme(darkTheme = isDarkTheme) {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    RecipeApp(viewModel = viewModel)
                }
            }
        }
    }
}