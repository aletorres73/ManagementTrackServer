package com.mtc.ui.screens.viewmodels

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.text.input.TextFieldValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.mtc.domain.models.StockDetail
import com.mtc.domain.models.StockModel
import com.mtc.domain.uses_cases.CheckStockIdUseCase
import com.mtc.domain.uses_cases.GetStockDetailUseCase
import com.mtc.domain.uses_cases.GetStockUseCase
import com.mtc.domain.uses_cases.LastUpdateDateUseCase
import com.mtc.domain.uses_cases.SaveStockIdUseCase
import com.mtc.domain.uses_cases.UpdateStockModelUseCase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import kotlinx.coroutines.launch

class StockViewModel(
    private val getStockUseCase: GetStockUseCase,
    private val saveStockIdUseCase: SaveStockIdUseCase,
    private val getStockDetailUseCase: GetStockDetailUseCase,
    private val checkStockIdUseCase: CheckStockIdUseCase,
    private val updateStockModelUseCase: UpdateStockModelUseCase,
    private val getLastUpdateDateUseCase: LastUpdateDateUseCase.GetLastUpdateDateUseCase,
) : ViewModel() {

    var state by mutableStateOf(UiState())
        private set

    data class UiState(
        val loading: Boolean = false,
        val loadingStockDetail: Boolean = false,
        val updatingStockModel: Boolean = false,
        val stock: List<StockModel> = emptyList(),
        val sockDetail: List<StockDetail> = emptyList(),
        val dataList: List<StockModel> = emptyList(),
        val isSearchBarVisible: Boolean = false,
        val query: TextFieldValue = TextFieldValue(),
        val selectedTabIndex: Int = 0,
        val resultState: String = "",
        val lastUpdateDate: String = ""
    )

    fun setSelectedTabIndex(index: Int) {
        state = state.copy(selectedTabIndex = index)
    }

    fun init(onSeason: Boolean) {
        viewModelScope.launch {
            state = state.copy(loading = true)
            val lastUpdateDateDeferred = async(Dispatchers.IO) { getLastUpdateDateUseCase() }
            val lastUpdateDate = lastUpdateDateDeferred.await()
            state = state.copy(lastUpdateDate = lastUpdateDate)
            if (state.dataList.isEmpty()) {
            }
            val stockListDeferred = async(Dispatchers.IO) {
                getStockUseCase(onSeason)
            }
            val stockList = stockListDeferred.await()
            state = state.copy(dataList = stockList, stock = stockList)
            if (stockList.isNotEmpty() && state.sockDetail.isEmpty()) {
                state = state.copy(loadingStockDetail = true)
                val stockDetailDeferred = async(Dispatchers.IO) {
                    getStockDetailUseCase(stockList.first().id)
                }
                val stockDetailList = stockDetailDeferred.await()
                state = state.copy(sockDetail = stockDetailList)
            }
            state = state.copy(
                loading = false,
                loadingStockDetail = false,
            )
        }
    }

    fun getStockDetail(key: String) {
        viewModelScope.launch {
            val result = checkStockIdUseCase(key)
            if (result) {
                state = state.copy(
                    loadingStockDetail = true,
                    sockDetail = getStockDetailUseCase(key)
                )
                state = if (state.sockDetail.isEmpty())
                    state.copy(
                        loadingStockDetail = false,
                        sockDetail = emptyList()
                    )
                else
                    state.copy(
                        loadingStockDetail = false,
                        sockDetail = state.sockDetail
                    )
            }
        }
    }

    fun checkStockId(key: String): Boolean {
        return checkStockIdUseCase(key)
    }

    fun saveQuery(valueQuery: TextFieldValue) {
        state = state.copy(query = valueQuery)
    }

    fun onCleanQuery() {
        state = state.copy(query = TextFieldValue())
        filterList(state.query)
    }

    fun isQueryEmpty(): Boolean {
        return state.query == TextFieldValue()
    }

    fun onSaveSearchBarVisibility(value: Boolean) {
        state = state.copy(isSearchBarVisible = value)
    }

    fun saveStockId(key: String): Boolean {
        println(key)
        return saveStockIdUseCase(key)

    }

    fun filterList(query: TextFieldValue) { //probar sin scope
        viewModelScope.launch {
            if (query.text.isNotEmpty()) {
                state = state.copy(loading = true)
                val listAux = state.dataList
                    .filter { it.name.lowercase().contains(query.text.lowercase()) }
                state = state.copy(
                    loading = false,
                    stock = listAux
                )
            } else {
                state = state.copy(
                    loading = false,
                    stock = state.dataList
                )
            }
        }
    }

    fun getCompleteList() { //probar sin scope
        viewModelScope.launch {
            state = state.copy(loading = true)
            state = state.copy(
                loading = false,
                stock = state.dataList
            )
        }
    }

    fun cleanStockDetailList() {
        state = state.copy(sockDetail = emptyList())
    }

    fun onSaveInput(input: StockModel) {
        println(input)
        viewModelScope.launch {
            state = state.copy(updatingStockModel = true)
            val result = updateStockModelUseCase(input)
            state = if (result)
                state.copy(resultState = "Actualizado")
            else
                state.copy(resultState = "Error al actualizar datos")
            state = state.copy(updatingStockModel = false)
        }
    }

    fun onCleanResult() {
        state = state.copy(resultState = "")
    }
}

