package com.mtc.data.models

data class StockModel(
    var id: String = "",
    var stockId: String = "",
    var name: String = "",
    var image: String = "",
    var module: Map<String, Int> = mapOf(),
    var price: Int = 0,
    var onSeason: Boolean = false,
    var comments: String = "",
)