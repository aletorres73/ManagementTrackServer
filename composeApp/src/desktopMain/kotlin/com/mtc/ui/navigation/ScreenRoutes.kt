package com.mtc.ui.navigation

sealed class ScreenRoutes(val route: String) {
    data object StockScreen : ScreenRoutes("stock_screen")
//    data object
}