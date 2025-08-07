@file:OptIn(ExperimentalMaterial3Api::class)
package com.example.foodwastagetracker5.ui.theme.screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.foodwastagetracker5.viewmodel.InventoryViewModel
import java.time.Instant
import java.time.ZoneId
import java.time.format.DateTimeFormatter

@Composable
fun ExpiredItemsScreen(
    viewModel: InventoryViewModel,
    onBack: () -> Unit
) {
    val expiredList by viewModel.expiredItems.collectAsState(initial = emptyList())

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Expired Items") },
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
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(expiredList) { item ->
                val expiryDate = Instant.ofEpochMilli(item.expiryDate)
                    .atZone(ZoneId.systemDefault())
                    .toLocalDate()

                val formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd")

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFFEDE7F6)),
                    elevation = CardDefaults.cardElevation(4.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(item.name, style = MaterialTheme.typography.titleMedium)
                        Text(
                            text = "Expired on: ${expiryDate.format(formatter)}",
                            color = Color.Red
                        )
                    }
                }
            }
        }
    }
}
