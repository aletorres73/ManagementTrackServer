package com.mtc.domain.entities

sealed class ScreenRoutes(val route: String) {
    data object StockScreen : ScreenRoutes("stock_screen")
    data object UpdateStockScreen : ScreenRoutes("update_stock_screen")
    data object OrderScreen : ScreenRoutes("order_screen")
}