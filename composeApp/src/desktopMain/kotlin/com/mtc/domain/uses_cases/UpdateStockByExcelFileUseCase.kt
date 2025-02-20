package com.mtc.domain.uses_cases

import com.mtc.data.datasource.repository.StockRepository

class UpdateStockByExcelFileUseCase(private val stockRepository: StockRepository) {
    suspend operator fun invoke(excelFile: List<String>): Boolean {
        return stockRepository.updateStockByExcelModel(excelFile)
    }

}