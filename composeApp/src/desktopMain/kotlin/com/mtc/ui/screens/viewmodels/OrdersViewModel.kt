package com.mtc.ui.screens.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.mtc.domain.entities.OrderStatus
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
        val filterOrderState: String = OrderStatus.Pending.state
    )

    private val _state = MutableStateFlow(UiState())
    val state = _state.asStateFlow()

    sealed class UiEvent(open val message: String) {
        data class Idle(override val message: String = "") : UiEvent(message)
        data object OrderUpdated : UiEvent("Pedido actualizado correctamente")
        data class Error(override val message: String) : UiEvent("Error al actualizar el pedido")
    }

    private val _event = MutableStateFlow<UiEvent>(UiEvent.Idle())
    val event = _event.asStateFlow()

    init {
        getOrdersUseCase.resetPagination()
        fetchOrders(clear = true) // ✅ primera carga = limpiar
    }

    fun loadNextPage() {
        if (!_state.value.hasMore || _state.value.updatingData) return
        fetchOrders(clear = false) // ✅ acumula datos
    }

    private fun refresh() {
        getOrdersUseCase.resetPagination()
        fetchOrders(clear = true) // ✅ reemplaza datos
    }

    private fun fetchOrders(
        clear: Boolean,
        filter: String = _state.value.filterOrderState,
        value: Boolean = true
    ) {
        viewModelScope.launch {
            _state.update { it.copy(updatingData = true) }
            try {
                val (newData, hasMore) = getOrdersUseCase(filter, value)

                val updateData = if (clear) {
                    newData // 🔹 reemplaza
                } else {
                    _state.value.orders + newData // 🔹 acumula
                }

                _state.update {
                    it.copy(
                        orders = updateData,
                        hasMore = hasMore,
                        updatingData = false
                    )
                }
                updateData.ifEmpty { _event.value = UiEvent.Idle("Sin pedidos para mostrar") }
                println("Orders: $updateData")
            } catch (e: Exception) {
                _state.update { it.copy(updatingData = false, error = e.message) }
                _event.value = UiEvent.Error("Error al cargar ordenes")
                println("Error: ${e.message}")
            }
        }
    }

    fun updateOrder(order: OrderModel) {
        viewModelScope.launch {
            _state.update { it.copy(updatingData = true) }
            val result = getOrdersUseCase.updateOrder(order)
            if (result) {
                _event.value = UiEvent.OrderUpdated
                _state.update { it.copy(updatingData = false) }
                refresh()
            } else {
                _state.update {
                    it.copy(
                        updatingData = false,
                        error = "Error al actualizar el pedido"
                    )
                }
                _event.value = UiEvent.Error(_state.value.error.toString())
            }
        }
    }

    private fun cleanError() {
        _state.update { it.copy(error = null) }
    }

    fun cleanEvent() {
        _event.value = UiEvent.Idle("")
        cleanError()
    }

    fun updateFilterState(state: String) {
        _state.update { it.copy(filterOrderState = state) }
        refresh()
    }
}
