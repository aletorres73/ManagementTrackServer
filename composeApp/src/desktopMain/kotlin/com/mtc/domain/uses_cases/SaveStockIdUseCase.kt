package com.mtc.domain.uses_cases

import com.mtc.data.datasource.repository.StockRepository

class SaveStockIdUseCase(private val repository: StockRepository) {
    operator fun invoke(key: String): Boolean {
        return if (repository.checkStockId(key)) {
            repository.saveStockId(key)
            true
        } else {
            println("Id $key ya se guardó en el repositorio")
            false
        }
    }

}