package com.mtc.domain.uses_cases

import com.mtc.data.datasource.repository.StockRepository

class SaveStockIdUseCase(private val repository: StockRepository) {
    operator fun invoke(key: String): Boolean {
        return repository.saveStockId(key)
    }

}