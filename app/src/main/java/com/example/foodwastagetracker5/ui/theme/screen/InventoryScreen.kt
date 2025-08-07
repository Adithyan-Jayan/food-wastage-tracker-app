@file:OptIn(ExperimentalMaterial3Api::class)
package com.example.foodwastagetracker5.ui.theme.screen


import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.foodwastagetracker5.data.FoodItem
import com.example.foodwastagetracker5.viewmodel.InventoryViewModel
import java.time.Instant
import java.time.ZoneId
import java.time.format.DateTimeFormatter

@Composable
fun InventoryScreen(viewModel: InventoryViewModel, onBack: () -> Unit) {
    val items by viewModel.allItems.collectAsState(initial = emptyList())

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("My Inventory") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
                .fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(items) { item ->
                // Convert expiry timestamp to readable date
                val expiryDate = Instant.ofEpochMilli(item.expiryDate)
                    .atZone(ZoneId.systemDefault())
                    .toLocalDate()
                val formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd")

                // Display item card
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFFEDE7F6)),
                    elevation = CardDefaults.cardElevation(4.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(text = item.name, style = MaterialTheme.typography.titleMedium)
                        Text(text = "Category: ${item.category}")
                        Text(text = "Expiry: ${expiryDate.format(formatter)}")

                        Spacer(modifier = Modifier.height(8.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            TextButton(onClick = {
                                // Add 2 days
                                val updatedDate = expiryDate.plusDays(2)
                                val millis = updatedDate
                                    .atStartOfDay(ZoneId.systemDefault())
                                    .toInstant()
                                    .toEpochMilli()
                                viewModel.updateExpiryDate(item.id!!.toLong(), millis)
                            }) {
                                Text("Add 2 Days")
                            }

                            TextButton(onClick = {
                                viewModel.updateCategory(item.id!!.toLong(), "Pantry")
                            }) {
                                Text("Change Category")
                            }

                            TextButton(onClick = {
                                viewModel.deleteItem(item)
                            }) {
                                Text("Delete", color = Color.Red)
                            }
                        }
                    }
                }
            }
        }
    }
}
