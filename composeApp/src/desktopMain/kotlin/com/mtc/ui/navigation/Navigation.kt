package com.mtc.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.mtc.ui.screens.stock.StockScreen

@Composable
fun Navigation() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = ScreenRoutes.StockScreen.route) {
        composable(ScreenRoutes.StockScreen.route) {
            StockScreen()
        }
    }
}