package com.mtc.domain.uses_cases

import com.mtc.data.datasource.repository.StockRepository
import kotlinx.coroutines.delay

class UpdateArticlesByExcelUseCase(private val repository: StockRepository) {
    suspend operator fun invoke(excelFile: List<String>): Boolean {
        val isFirstArticle = excelFile[29].toBoolean()
        return if (isFirstArticle) {
            println(excelFile)
            delay(200)
            repository.updateArticlesByExcelModel(excelFile)
        } else {
            false
        }
    }
}