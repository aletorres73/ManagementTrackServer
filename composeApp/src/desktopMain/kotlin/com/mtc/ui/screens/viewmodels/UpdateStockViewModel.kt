package com.mtc.ui.screens.viewmodels

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.mtc.domain.uses_cases.ReadExcelUseCase
import java.io.File

class UpdateStockViewModel(private val readExcelUseCase: ReadExcelUseCase) : ViewModel() {
    var excelData by mutableStateOf<List<List<String>>>(emptyList())
        private set

    fun readExcelFile(file: File) {
        excelData = readExcelUseCase(file)
    }
}