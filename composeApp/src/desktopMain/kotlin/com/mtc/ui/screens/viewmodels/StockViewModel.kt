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
import com.mtc.domain.uses_cases.SaveStockIdUseCase
import kotlinx.coroutines.launch

class StockViewModel(
    private val getStockUseCase: GetStockUseCase,
    private val saveStockIdUseCase: SaveStockIdUseCase,
    private val getStockDetailUseCase: GetStockDetailUseCase,
    private val checkStockIdUseCase: CheckStockIdUseCase
) : ViewModel() {

    var state by mutableStateOf(UiState())
        private set

    data class UiState(
        val loading: Boolean = false,
        val loadingStockDetail: Boolean = false,
        val stock: List<StockModel> = emptyList(),
        val sockDetail: List<StockDetail> = emptyList(),
        val dataList: List<StockModel> = emptyList(),
        val isSearchBarVisible: Boolean = false,
        val query: TextFieldValue = TextFieldValue(),
        val selectedTabIndex: Int = 0

    )

    fun setSelectedTabIndex(index: Int) {
        state = state.copy(selectedTabIndex = index)
    }

    fun init(onSeason: Boolean) {
        viewModelScope.launch {
            state = state.copy(
                loading = true,
                dataList = getStockUseCase(onSeason)
            )
            state = state.copy(
                loading = false,
                stock = state.dataList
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

    fun saveStockId(key: String) {
        saveStockIdUseCase(key)
        println(key)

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
}

