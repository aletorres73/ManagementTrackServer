package com.mtc.domain.uses_cases

import com.mtc.data.datasource.repository.StockRepository
import com.mtc.domain.models.StockModel

class UpdateStockModelUseCase(private val stockRepository: StockRepository) {
    suspend operator fun invoke(data: StockModel): Boolean {
        return stockRepository.updateStockModel(data)
    }
}