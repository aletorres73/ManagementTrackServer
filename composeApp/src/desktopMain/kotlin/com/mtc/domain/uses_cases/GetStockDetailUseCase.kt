package com.mtc.domain.uses_cases

import com.mtc.domain.models.StockDetail
import com.mtc.domain.repositories.StockRepository

class GetStockDetailUseCase(private val repository: StockRepository) {
    suspend operator fun invoke(key: String): List<StockDetail> {
        return repository.fetchStockDetail(key)
    }
}