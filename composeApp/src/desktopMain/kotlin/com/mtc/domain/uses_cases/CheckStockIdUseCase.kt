package com.mtc.domain.uses_cases

import com.mtc.domain.repositories.StockRepository

class CheckStockIdUseCase(private val stockRepository: StockRepository) {
    operator fun invoke(key: String): Boolean {
        return stockRepository.checkStockId(key)
    }
}