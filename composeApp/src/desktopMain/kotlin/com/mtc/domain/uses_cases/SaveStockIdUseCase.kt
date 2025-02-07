package com.mtc.domain.uses_cases

import com.mtc.domain.repositories.StockRepository

class SaveStockIdUseCase(private val repository: StockRepository) {
    operator fun invoke(key: String) {
        repository.saveStockId(key)
    }

}