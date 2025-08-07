@file:OptIn(ExperimentalMaterial3Api::class)
package com.example.foodwastagetracker5.navigation
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.foodwastagetracker5.data.FoodItem
import com.example.foodwastagetracker5.ui.theme.screen.*
import com.example.foodwastagetracker5.viewmodel.InventoryViewModel

@Composable
fun AppNavigation(
    navController: NavHostController,
    inventoryViewModel: InventoryViewModel
) {
    NavHost(navController = navController, startDestination = "signup") {

        composable("signup") {
            SignUpScreen(
                onNavigateToLogin = {
                    navController.navigate("login") {
                        popUpTo("signup") { inclusive = true }
                    }
                }
            )
        }

        composable("login") {
            LoginScreen(
                onLoginSuccess = {
                    navController.navigate("dashboard") {
                        popUpTo("login") { inclusive = true }
                    }
                },
                onNavigateToSignUp = {
                    navController.navigate("signup") {
                        popUpTo("login") { inclusive = true }
                    }
                }
            )
        }

        composable("dashboard") {
            DashboardScreen(
                onNavigateToAddItem = { navController.navigate("additem") },
                onNavigateToExpired = { navController.navigate("expired") },
                onNavigateToExpiring = { navController.navigate("expiring") },
                onNavigateToInventory = { navController.navigate("inventory") },
                onNavigateToRecipes = { navController.navigate("recipes") },
                onNavigateToNotifications = { navController.navigate("notifications") },
                onNavigateToAbout = { navController.navigate("about") },
                onLogOut = {
                    navController.navigate("login") {
                        popUpTo("dashboard") { inclusive = true }
                    }
                }
            )
        }

        composable("inventory") {
            InventoryScreen(
                viewModel = inventoryViewModel,
                onBack = { navController.popBackStack() }
            )
        }

        composable("additem") {
            AddItemScreen(
                onAdd = { item: FoodItem ->
                    inventoryViewModel.addItem(item)
                    navController.popBackStack()
                },
                onBack = { navController.popBackStack() }
            )
        }

        composable("expired") {
            ExpiredItemsScreen(
                viewModel = inventoryViewModel,
                onBack = { navController.popBackStack() }
            )
        }

        composable("expiring") {
            ExpiringItemsScreen(
                viewModel = inventoryViewModel,
                onBack = { navController.popBackStack() }
            )
        }

        composable("recipes") {
            RecipesScreen(
                viewModel = inventoryViewModel,
                onBack = { navController.popBackStack() }
            )
        }

        composable("notifications") {
            ExpiredItemsScreen(
                viewModel = inventoryViewModel,
                onBack = { navController.popBackStack() }
            )
        }

        composable("about") {
            AboutScreen(
                onBack = { navController.popBackStack() }
            )
        }
    }
}
