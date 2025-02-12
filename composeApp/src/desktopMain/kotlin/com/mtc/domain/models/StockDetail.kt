package com.mtc.domain.models

data class StockDetail(
    val id: String,
    val idStock: String,
    val color: String,
    val production: Int,
    val stock: Int,
    val image: String,
    val notDispatched: Int,
)