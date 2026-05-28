package com.example.myrecipes.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.myrecipes.ui.screens.AddRecipeScreen
import com.example.myrecipes.ui.screens.DetailsRecipeScreen
import com.example.myrecipes.ui.screens.RecipesListScreen
import com.example.myrecipes.ui.viewmodel.RecipeViewModel

@Composable
fun RecipeApp(viewModel: RecipeViewModel) {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "list") {

        // Екран списку
        composable("list") {
            RecipesListScreen(
                viewModel = viewModel,
                onNavigateToDetails = { recipeId ->
                    navController.navigate("details/$recipeId")
                },
                onNavigateToAdd = {
                    navController.navigate("add")
                }
            )
        }

        // Екран деталей
        composable(
            route = "details/{recipeId}",
            arguments = listOf(navArgument("recipeId") { type = NavType.IntType })
        ) { backStackEntry ->
            val recipeId = backStackEntry.arguments?.getInt("recipeId") ?: return@composable
            DetailsRecipeScreen(
                recipeId = recipeId,
                viewModel = viewModel,
                onNavigateBack = { navController.popBackStack() },
                onNavigateToEdit = { id ->
                    navController.navigate("edit/$id")
                }
            )
        }

        // Екран додавання нового рецепту
        composable("add") {
            AddRecipeScreen(
                viewModel = viewModel,
                onNavigateBack = { navController.popBackStack() }
            )
        }

        // Екран редагування
        composable(
            route = "edit/{recipeId}",
            arguments = listOf(navArgument("recipeId") { type = NavType.IntType })
        ) { backStackEntry ->
            val recipeId = backStackEntry.arguments?.getInt("recipeId")
            AddRecipeScreen(
                recipeId = recipeId,
                viewModel = viewModel,
                onNavigateBack = { navController.popBackStack() }
            )
        }
    }
}