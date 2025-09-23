package com.mtc.ui.screens.viewmodels

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.mtc.domain.uses_cases.LastUpdateDateUseCase
import com.mtc.domain.uses_cases.ReadExcelUseCase
import com.mtc.domain.uses_cases.UpdateArticlesByExcelUseCase
import com.mtc.domain.uses_cases.UpdateStockByExcelFileUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.time.LocalDate
import java.time.format.DateTimeFormatter

class UpdateStockViewModel(
    private val readExcelUseCase: ReadExcelUseCase,
    private val updateStockByExcelFileUseCase: UpdateStockByExcelFileUseCase,
    private val updateArticlesByExcelUseCase: UpdateArticlesByExcelUseCase,
    private val setLastUpdateDateUseCase: LastUpdateDateUseCase.SetLastUpdateDateUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(UiState())
    val state: StateFlow<UiState> = _state.asStateFlow()

    data class UiState(
        val excelData: List<List<String>> = emptyList(),
        val excelHeader: List<String> = emptyList(),
        val isLoading: Boolean = false,
        val isUpdating: Boolean = false,
        val isUpdateFinished: Boolean = false,
        val updatingState: String = "",
        val currentProgress: Int = 0
    )


    init {
        _state.value = MutableStateFlow(UiState()).value
    }

    private suspend fun setLastUpdateDate() {
        val date = getToday()
        if (date.isNotEmpty()) {
            setLastUpdateDateUseCase(date)
        }
    }

    private fun getToday(): String {
        val actualDate = LocalDate.now()
        val format = DateTimeFormatter.ofPattern("dd/MM/yyyy")
        return actualDate.format(format)
    }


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

    fun updateStockByExcelFile() {
        _state.value = _state.value.copy(isUpdating = true, updatingState = "stock")
        viewModelScope.launch {
            try {
                state.value.excelData.forEach { list ->
//                    updateStockByExcelFileUseCase(list)
//                    _state.value =
//                        _state.value.copy(currentProgress = _state.value.currentProgress + 1)
                    val isUpdated = updateStockByExcelFileUseCase(list)
                    if (isUpdated) {
                        _state.value = _state.value.copy(
                            currentProgress = _state.value.currentProgress + 1,
                        )
                        Log.d("UpdateStock", "Updated:\n$list") // Usa Log en lugar de println
                    } else {
                        Log.e("UpdateStock", "Error on $list") // Usa Log en lugar de println
                    }
                }
                setLastUpdateDate()
            } catch (e: Exception) {
                Log.e("UpdateStock", "Error: $e") // Usa Log en lugar de println
                _state.value = _state.value.copy(
                    updatingState = "Error al acutalizar la base de datos",
                    isUpdateFinished = true,
                    isUpdating = false,
                    currentProgress = 0
                )
            } finally {
                _state.value =
                    _state.value.copy(
                        isUpdating = false,
                        isUpdateFinished = true,
                        updatingState = "Actualización de base de datos finalizada",
                        currentProgress = 0
                    )
            }
        }
    }

    fun updateArticlesAndStockByExcelFile() {
        _state.value = _state.value.copy(isUpdating = true, updatingState = "artículos")
        viewModelScope.launch {
            try {
                state.value.excelData.forEach { list ->
                    updateArticlesByExcelUseCase(list)
                    _state.value =
                        _state.value.copy(currentProgress = _state.value.currentProgress + 1)
                }
                updateStockByExcelFile()
                setLastUpdateDate()
//                success = true
            } catch (e: Exception) {
                Log.e("UpdateStock", "Error: $e") // Usa Log en lugar de println
                _state.value = _state.value.copy(
                    updatingState = "Error al acutalizar la base de datos",
                    isUpdateFinished = true,
                    isUpdating = false,
                    currentProgress = 0
                )
            } finally {
                _state.value =
                    _state.value.copy(
//                        isUpdating = false,
//                        isUpdateFinished = true,
                        currentProgress = 0
                    )
            }
        }
    }
}