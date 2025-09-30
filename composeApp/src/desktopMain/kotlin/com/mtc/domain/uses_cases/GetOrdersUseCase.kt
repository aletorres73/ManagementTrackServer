package com.mtc.domain.uses_cases

import com.mtc.data.datasource.services.OrderService
import com.mtc.domain.mappers.toOrderModel
import com.mtc.domain.mappers.toOrderRemoteResult
import com.mtc.domain.models.OrderModel

class GetOrdersUseCase(private val service: OrderService) {
    private var currentPage = 0

    suspend operator fun invoke(): Pair<List<OrderModel>, Boolean> {
        val pageSize = 15
        val (items, _) = service.getAllOrders(pageSize.toLong(), "PENDIENTE", true)
        currentPage++
        val hasMore = items.size == pageSize
        return items.map { it.toOrderModel() } to hasMore

    }

    fun resetPagination() {
        currentPage = 0
        service.resetPagination()
    }

    suspend fun updateOrder(order: OrderModel) = service.updateOrder(order.toOrderRemoteResult())
}