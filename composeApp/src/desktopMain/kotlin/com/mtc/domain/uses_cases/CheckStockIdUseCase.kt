package com.mtc.domain.uses_cases

import com.mtc.data.datasource.repository.StockRepository

class CheckStockIdUseCase(private val stockRepository: StockRepository) {
    operator fun invoke(key: String): Boolean {
        return stockRepository.checkStockId(key)
    }
}