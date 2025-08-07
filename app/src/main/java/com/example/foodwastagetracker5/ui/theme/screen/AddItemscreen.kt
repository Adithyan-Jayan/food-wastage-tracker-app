@file:OptIn(ExperimentalMaterial3Api::class)
package com.example.foodwastagetracker5.ui.theme.screen


import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.foodwastagetracker5.data.FoodItem
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.time.ZoneId

@Composable
fun AddItemScreen(
    onAdd: (FoodItem) -> Unit,
    onBack: () -> Unit
) {
    var name by remember { mutableStateOf("") }
    var quantity by remember { mutableStateOf("") }
    var category by remember { mutableStateOf("") }
    var expiryDate by remember { mutableStateOf("") }

    // Dropdown state
    var location by remember { mutableStateOf("Fridge") }
    var expanded by remember { mutableStateOf(false) }
    val locationOptions = listOf("Fridge", "Freezer", "Pantry")

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text("Add New Item", style = MaterialTheme.typography.headlineSmall)
        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = name,
            onValueChange = { name = it },
            label = { Text("Name") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = quantity,
            onValueChange = { quantity = it },
            label = { Text("Quantity") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = category,
            onValueChange = { category = it },
            label = { Text("Category") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        // Location Dropdown
        ExposedDropdownMenuBox(
            expanded = expanded,
            onExpandedChange = { expanded = !expanded }
        ) {
            OutlinedTextField(
                value = location,
                onValueChange = {},
                readOnly = true,
                label = { Text("Location") },
                modifier = Modifier
                    .menuAnchor()
                    .fillMaxWidth(),
                trailingIcon = {
                    ExposedDropdownMenuDefaults.TrailingIcon(expanded)
                }
            )

            ExposedDropdownMenu(
                expanded = expanded,
                onDismissRequest = { expanded = false }
            ) {
                locationOptions.forEach { option ->
                    DropdownMenuItem(
                        text = { Text(option) },
                        onClick = {
                            location = option
                            expanded = false
                        }
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = expiryDate,
            onValueChange = { expiryDate = it },
            label = { Text("Expiry (YYYY-MM-DD)") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {
                if (name.isNotBlank() && expiryDate.isNotBlank()) {
                    try {
                        val formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd")
                        val parsedDate = LocalDate.parse(expiryDate, formatter)
                        val millis = parsedDate
                            .atStartOfDay(ZoneId.systemDefault())
                            .toInstant()
                            .toEpochMilli()

                        val item = FoodItem(
                            name = name,
                            quantity = quantity.toIntOrNull() ?: 1,
                            category = category,
                            location = location,
                            expiryDate = millis
                        )

                        onAdd(item)
                        onBack()
                    } catch (e: Exception) {
                        // Handle invalid date format
                    }
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Save Item")
        }

        Spacer(modifier = Modifier.height(8.dp))

        Button(
            onClick = onBack,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Back")
        }
    }
}
