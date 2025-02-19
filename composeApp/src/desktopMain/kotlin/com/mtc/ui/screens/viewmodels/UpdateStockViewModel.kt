package com.mtc.ui.screens.viewmodels

import androidx.lifecycle.ViewModel
import com.mtc.domain.uses_cases.ReadExcelUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class UpdateStockViewModel(private val readExcelUseCase: ReadExcelUseCase) : ViewModel() {

    private val _state = MutableStateFlow(UiState())
    val state: StateFlow<UiState> = _state.asStateFlow()

    data class UiState(
        val excelData: List<List<String>> = emptyList(),
        val excelHeader: List<String> = emptyList(),
        val isLoading: Boolean = false
    )

    fun readExcelFile() {
        _state.value = _state.value.copy(isLoading = true)
        val excelFile = readExcelUseCase()
        val header = excelFile.first
        val data = excelFile.second
        if (data.isNotEmpty())
            _state.value =
                _state.value.copy(
                    excelData = data,
                    excelHeader = header,
                    isLoading = false
                )
        else
            _state.value = _state.value.copy(isLoading = false)
    }
}