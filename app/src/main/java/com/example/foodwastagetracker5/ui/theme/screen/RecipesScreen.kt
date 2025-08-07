@file:OptIn(ExperimentalMaterial3Api::class)

package com.example.foodwastagetracker5.ui.theme.screen

import androidx.compose.runtime.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.clickable
import androidx.compose.material3.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.graphics.Color
import com.example.foodwastagetracker5.viewmodel.InventoryViewModel
import androidx.compose.runtime.collectAsState

data class Recipe(
    val name: String,
    val ingredients: List<String>,
    val instructions: String
)

// Sample recipe list with instructions
val sampleRecipes = listOf(
    Recipe(
        "Tomato Salad",
        listOf("tomato", "onion"),
        "1. Chop the tomato and onion.\n2. Mix them in a bowl.\n3. Add salt, pepper, and a dash of olive oil.\n4. Serve fresh."
    ),
    Recipe(
        "Mashed Potatoes",
        listOf("potato", "butter"),
        "1. Boil potatoes until soft.\n2. Mash them.\n3. Add butter, salt, and mix well.\n4. Serve warm."
    ),
    Recipe(
        "Chicken Curry",
        listOf("chicken", "onion", "tomato"),
        "1. Sauté onion and tomato.\n2. Add chicken and spices.\n3. Cook until chicken is tender.\n4. Serve with rice or bread."
    )
)

@Composable
fun RecipesScreen(
    viewModel: InventoryViewModel,
    onBack: () -> Unit
) {
    val availableItems by viewModel.items.collectAsState(initial = emptyList())
    val availableNames = availableItems.map { it.name.trim().lowercase() }

    val matchingRecipes = sampleRecipes.filter { recipe ->
        recipe.ingredients.all { it in availableNames }
    }

    var expandedRecipe by remember { mutableStateOf<Recipe?>(null) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Recipes") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
                .fillMaxSize()
        ) {
            if (availableItems.isEmpty()) {
                Text("No inventory items to suggest recipes.")
            } else if (matchingRecipes.isEmpty()) {
                Text("No matching recipes found with current inventory.")
            } else {
                Text("Recipes you can make:", style = MaterialTheme.typography.titleMedium)
                Spacer(modifier = Modifier.height(8.dp))

                LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(matchingRecipes) { recipe ->
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { expandedRecipe = if (expandedRecipe == recipe) null else recipe },
                            colors = CardDefaults.cardColors(containerColor = Color(0xFFEDE7F6)),
                            elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
                        ) {
                            Column(modifier = Modifier.padding(16.dp)) {
                                Text(recipe.name, style = MaterialTheme.typography.titleLarge)
                                Spacer(modifier = Modifier.height(4.dp))
                                Text("Ingredients: ${recipe.ingredients.joinToString(", ")}")

                                if (expandedRecipe == recipe) {
                                    Spacer(modifier = Modifier.height(8.dp))
                                    Text(
                                        "Instructions:",
                                        style = MaterialTheme.typography.titleMedium
                                    )
                                    Text(recipe.instructions)
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
