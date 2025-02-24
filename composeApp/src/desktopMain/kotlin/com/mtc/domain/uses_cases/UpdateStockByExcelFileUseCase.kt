package com.mtc.domain.uses_cases

import com.mtc.data.datasource.repository.StockRepository

class UpdateStockByExcelFileUseCase(private val stockRepository: StockRepository) {
    suspend operator fun invoke(
        excelFile: List<String>,
    ): Boolean {
        println(excelFile)
        return stockRepository.updateStockDetailByExcelModel(excelFile)
        /*return if (excelFile.isArticle())
            stockRepository.updateArticlesByExcelModel(excelFile)
        else
            stockRepository.updateStockDetailByExcelModel(excelFile)*/
    }

    fun List<String>.isArticle(): Boolean {
        return this[29] == "true"
    }

}