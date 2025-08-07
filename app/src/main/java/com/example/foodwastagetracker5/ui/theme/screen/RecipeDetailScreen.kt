package com.example.foodwastagetracker5.ui.theme.screen


import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import java.util.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RecipeDetailScreen(
    recipe: Recipe,
    onBack: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(recipe.name) },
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
            Text("Ingredients:", style = MaterialTheme.typography.titleMedium)
            Text(recipe.ingredients.joinToString(", "))
            Spacer(modifier = Modifier.height(16.dp))
            Text("Instructions:", style = MaterialTheme.typography.titleMedium)

            // 🔧 Sample Instructions (you can later fetch this from a data source)
            Text(
                when (recipe.name) {
                    "Tomato Salad" -> "Chop tomatoes and onions, mix with salt and serve fresh."
                    "Mashed Potatoes" -> "Boil potatoes, mash them, add butter, and mix well."
                    "Fruit Bowl" -> "Slice fruits and serve chilled."
                    "Veggie Stir Fry" -> "Stir fry vegetables in oil and spices for 5-10 minutes."
                    "Chicken Curry" -> "Cook chicken with spices, onion, and tomato until soft."
                    else -> "Follow your favorite recipe instructions."
                }
            )
        }
    }
}
