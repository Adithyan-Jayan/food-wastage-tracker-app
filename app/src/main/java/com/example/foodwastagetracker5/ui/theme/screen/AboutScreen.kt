@file:OptIn(ExperimentalMaterial3Api::class)
package com.example.foodwastagetracker5.ui.theme.screen


import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun AboutScreen(onBack: () -> Unit) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("About") },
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
            Text("Food Waste Reduction Tracker", style = MaterialTheme.typography.headlineSmall)
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                "This app helps users reduce food waste by tracking expiry dates, "
                        + "suggesting recipes, and giving notifications for expiring and expired items."
            )
            Spacer(modifier = Modifier.height(16.dp))
            Text("Version 1.0.0")
            Spacer(modifier = Modifier.height(4.dp))
            Text("Developed by Adithyan Jayan")
        }
    }
}
