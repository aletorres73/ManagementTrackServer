package com.mtc.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.mtc.domain.entities.MenuOptions
import com.mtc.domain.entities.ScreenRoutes
import com.mtc.ui.screens.orders.OrdersScreen
import com.mtc.ui.screens.stock.StockScreen
import com.mtc.ui.screens.updatestock.UpdateStockScreen

@Composable
fun Navigation() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = ScreenRoutes.StockScreen.route
    ) {
        composable(ScreenRoutes.StockScreen.route) {
            StockScreen(
                onMenuItemClick = {
                    when (it) {
                        MenuOptions.UpdateStock -> {
                            navController.navigate(ScreenRoutes.UpdateStockScreen.route)
                        }

                        MenuOptions.OrderStock -> {
                            navController.navigate(ScreenRoutes.OrderScreen.route)
                        }
                    }
                }
            )
        }
        composable(ScreenRoutes.UpdateStockScreen.route) {
            UpdateStockScreen(
                onBack = { navController.navigate(ScreenRoutes.StockScreen.route) }
            )
        }
        composable(ScreenRoutes.OrderScreen.route) {
            OrdersScreen(
                onBack = { navController.navigate(ScreenRoutes.StockScreen.route) }
            )
        }
    }
}