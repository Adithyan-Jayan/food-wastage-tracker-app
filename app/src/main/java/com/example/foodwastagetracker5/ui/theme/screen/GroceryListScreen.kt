package com.example.foodwastagetracker5.ui.theme.screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun GroceryListScreen(onBack: () -> Unit) {
    val groceries = remember { mutableStateListOf("Milk", "Eggs", "Bread") }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text("Grocery List", style = MaterialTheme.typography.headlineMedium)
        Spacer(modifier = Modifier.height(8.dp))

        LazyColumn {
            items(groceries) { item ->
                Text("- $item")
            }
        }

        Spacer(modifier = Modifier.height(16.dp))
        Button(onClick = onBack) { Text("Back") }
    }
}
