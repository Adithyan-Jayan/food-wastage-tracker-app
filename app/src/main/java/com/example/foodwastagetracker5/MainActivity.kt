package com.example.foodwastagetracker5

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.rememberNavController
import androidx.room.Room
import com.example.foodwastagetracker5.data.AppDatabase
import com.example.foodwastagetracker5.data.FoodRepository
import com.example.foodwastagetracker5.navigation.AppNavigation
import com.example.foodwastagetracker5.ui.theme.FoodWastageTrackerTheme
import com.example.foodwastagetracker5.viewmodel.InventoryViewModel
import com.example.foodwastagetracker5.viewmodel.InventoryViewModelFactory

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val database = Room.databaseBuilder(
            applicationContext,
            AppDatabase::class.java,
            "food_db"
        ).fallbackToDestructiveMigration().build()

        val repository = FoodRepository(database.foodItemDao())

        setContent {
            FoodWastageTrackerTheme {
                val navController = rememberNavController()
                val inventoryViewModel: InventoryViewModel = viewModel(
                    factory = InventoryViewModelFactory(repository)
                )

                AppNavigation(
                    navController = navController,
                    inventoryViewModel = inventoryViewModel
                )
            }
        }
    }
}
