package com.example.myrecipes.ui.screens

import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.result.PickVisualMediaRequest
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.LightMode
import androidx.compose.material.icons.filled.PhotoLibrary
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.myrecipes.R
import com.example.myrecipes.data.Recipe
import com.example.myrecipes.ui.viewmodel.RecipeViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddRecipeScreen(
    recipeId: Int? = null,
    viewModel: RecipeViewModel,
    onNavigateBack: () -> Unit
) {
    val isEditing = recipeId != null
    val existingRecipe = if (isEditing) viewModel.getRecipeById(recipeId!!) else null

    var name by remember { mutableStateOf(existingRecipe?.name ?: "") }
    var description by remember { mutableStateOf(existingRecipe?.description ?: "") }
    var ingredients by remember { mutableStateOf(existingRecipe?.ingredients ?: "") }
    var instructions by remember { mutableStateOf(existingRecipe?.instructions ?: "") }
    var timeMinutes by remember { mutableStateOf(existingRecipe?.timeMinutes?.toString() ?: "") }
    var difficulty by remember { mutableStateOf(existingRecipe?.difficulty ?: "ЛЕГКО") }
    var imageUri by remember { mutableStateOf(existingRecipe?.imageUri) }
    var imageResId by remember { mutableStateOf(existingRecipe?.imageResId ?: R.drawable.ic_default_food) }
    val photoPickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.PickVisualMedia()
    ) { uri ->
        if (uri != null) {
            imageUri = uri.toString()
            imageResId = 0
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(if (isEditing) "Редагувати рецепт" else "Новий рецепт") },
                actions = {
                    IconButton(onClick = { viewModel.toggleTheme() }) {
                        val isDark by viewModel.isDarkTheme.collectAsState()
                        Icon(
                            imageVector = if (isDark) Icons.Default.LightMode else Icons.Default.DarkMode,
                            contentDescription = "Змінити тему"
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary,
                    actionIconContentColor = MaterialTheme.colorScheme.onPrimary,
                    navigationIconContentColor = MaterialTheme.colorScheme.onPrimary
                )
            )
        },
        containerColor = MaterialTheme.colorScheme.background
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .padding(paddingValues)
                .padding(16.dp)
                .fillMaxSize()
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            val internalIcons = listOf(
                R.drawable.ic_pasta,
                R.drawable.ic_salad,
                R.drawable.ic_cake,
                R.drawable.ic_default_food
            )

            Text("Оберіть іконку або фото:", color = MaterialTheme.colorScheme.onBackground)
            LazyRow(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                item {
                    // Кнопка для галереї
                    IconButton(
                        onClick = { photoPickerLauncher.launch(PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)) },
                        modifier = Modifier
                            .size(60.dp)
                            .background(MaterialTheme.colorScheme.surfaceVariant, CircleShape)
                    ) {
                        Icon(Icons.Default.PhotoLibrary, contentDescription = "Галерея", tint = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                }
                items(internalIcons) { iconId ->
                    Image(
                        painter = painterResource(id = iconId),
                        contentDescription = null,
                        modifier = Modifier
                            .size(60.dp)
                            .clip(CircleShape)
                            .background(if (imageResId == iconId && imageUri == null) MaterialTheme.colorScheme.primary.copy(0.3f) else Color.Transparent)
                            .clickable {
                                imageResId = iconId
                                imageUri = null
                            }
                            .padding(4.dp)
                    )
                }
            }

            if (imageUri != null) {
                AsyncImage(
                    model = imageUri,
                    contentDescription = null,
                    modifier = Modifier
                        .size(100.dp)
                        .clip(MaterialTheme.shapes.medium)
                )
                Spacer(modifier = Modifier.height(8.dp))
            }

            Spacer(modifier = Modifier.height(16.dp))

            val textFieldColors = OutlinedTextFieldDefaults.colors(
                focusedTextColor = MaterialTheme.colorScheme.onSurface,
                unfocusedTextColor = MaterialTheme.colorScheme.onSurface,
                focusedContainerColor = MaterialTheme.colorScheme.surface,
                unfocusedContainerColor = MaterialTheme.colorScheme.surface,
                focusedLabelColor = MaterialTheme.colorScheme.primary,
                unfocusedLabelColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
            )

            OutlinedTextField(value = name, onValueChange = { name = it }, label = { Text("Назва рецепту") }, modifier = Modifier.fillMaxWidth(), colors = textFieldColors)
            Spacer(modifier = Modifier.height(8.dp))
            OutlinedTextField(value = description, onValueChange = { description = it }, label = { Text("Короткий опис") }, modifier = Modifier.fillMaxWidth(), colors = textFieldColors)
            Spacer(modifier = Modifier.height(8.dp))
            OutlinedTextField(value = ingredients, onValueChange = { ingredients = it }, label = { Text("Інгредієнти") }, modifier = Modifier.fillMaxWidth(), colors = textFieldColors)
            Spacer(modifier = Modifier.height(8.dp))
            OutlinedTextField(value = instructions, onValueChange = { instructions = it }, label = { Text("Інструкції") }, modifier = Modifier.fillMaxWidth(), colors = textFieldColors)
            Spacer(modifier = Modifier.height(8.dp))
            OutlinedTextField(value = timeMinutes, onValueChange = { timeMinutes = it.filter { c -> c.isDigit() } }, label = { Text("Час приготування (хв)") }, modifier = Modifier.fillMaxWidth(), colors = textFieldColors)

            Spacer(modifier = Modifier.height(16.dp))

            Text("Складність страви:", color = MaterialTheme.colorScheme.onBackground, modifier = Modifier.align(Alignment.Start))
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                val levels = listOf("ЛЕГКО", "СЕРЕДНЬО", "СКЛАДНО")
                levels.forEach { level ->
                    FilterChip(
                        selected = (difficulty == level),
                        onClick = { difficulty = level },
                        label = { Text(level) }
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = {
                    val time = timeMinutes.toIntOrNull() ?: 0
                    if (isEditing && existingRecipe != null) {
                        viewModel.updateRecipe(existingRecipe.copy(
                            name = name, description = description, ingredients = ingredients,
                            instructions = instructions, timeMinutes = time, difficulty = difficulty,
                            imageUri = imageUri, imageResId = if (imageResId == 0) null else imageResId
                        ))
                    } else {
                        viewModel.addRecipe(Recipe(
                            id = 0, name = name, description = description, ingredients = ingredients,
                            instructions = instructions, timeMinutes = time, difficulty = difficulty,
                            imageUri = imageUri, imageResId = if (imageResId == 0) null else imageResId
                        ))
                    }
                    onNavigateBack()
                },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.surface, contentColor = MaterialTheme.colorScheme.onSurface),
                border = androidx.compose.foundation.BorderStroke(1.dp, MaterialTheme.colorScheme.onSurface.copy(alpha = 0.2f))
            ) {
                Text("Зберегти")
            }

            Spacer(modifier = Modifier.height(8.dp))

            Button(
                onClick = onNavigateBack,
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.surface, contentColor = MaterialTheme.colorScheme.onSurface),
                border = androidx.compose.foundation.BorderStroke(1.dp, MaterialTheme.colorScheme.onSurface.copy(alpha = 0.2f))
            ) {
                Text("Скасувати")
            }
        }
    }
}