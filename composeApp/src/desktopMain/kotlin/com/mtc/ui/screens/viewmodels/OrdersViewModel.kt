package com.mtc.ui.screens.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.mtc.domain.models.OrderModel
import com.mtc.domain.uses_cases.GetOrdersUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class OrdersViewModel(
    private val getOrdersUseCase: GetOrdersUseCase
) : ViewModel() {

    data class UiState(
        val orders: List<OrderModel> = emptyList(),
        val isLoading: Boolean = false,
        val error: String? = null,
        val hasMore: Boolean = true,
        val updatingData: Boolean = false,
    )

    private val _state = MutableStateFlow(UiState())
    val state = _state.asStateFlow()

    init {
        getOrdersUseCase.resetPagination()
        loadNextPage()
    }
    /*todo  setear comentarios */
    /*todo boton actualizar order detail */

    private fun loadNextPage() {
        if (!_state.value.hasMore || _state.value.updatingData) return

        viewModelScope.launch {
            _state.update { it.copy(updatingData = true) }
            try {
                val (newData, hasMore) = getOrdersUseCase()
                val data = _state.value.orders.toMutableList()
                data.addAll(newData)
                val updateData = data.toList()

                _state.update {
                    it.copy(
                        orders = updateData,
                        hasMore = hasMore,
                        updatingData = false
                    )
                }
                println("Orders: $updateData")
            } catch (e: Exception) {
                _state.update { it.copy(updatingData = false, error = e.message) }
                println("Error: ${e.message}")
            }
        }
    }

    fun updateOrder(order: OrderModel) {
        viewModelScope.launch {
            _state.update { it.copy(updatingData = true) }
            val result = getOrdersUseCase.updateOrder(order)
            if (result) {
                _state.update { it.copy(updatingData = false) }
                loadNextPage()
            } else {
                _state.update {
                    it.copy(
                        updatingData = false,
                        error = "Error al actualizar el pedido"
                    )
                }
            }
        }
    }

    fun cleanError() {
        _state.update { it.copy(error = null) }
    }
}