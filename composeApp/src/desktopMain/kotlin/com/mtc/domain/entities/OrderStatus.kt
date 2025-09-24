package com.mtc.domain.entities

sealed class OrderStatus(val state: String, val value: Boolean) {
    data object Pending : OrderStatus("PENDIENTE", true)
    data object InProgress : OrderStatus("EN PROCESO", true)
    data object Completed : OrderStatus("COMPLETATDO", true)
}