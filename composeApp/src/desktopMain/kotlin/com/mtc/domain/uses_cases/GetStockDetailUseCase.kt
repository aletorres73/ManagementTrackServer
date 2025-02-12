package com.mtc.domain.uses_cases

import com.mtc.data.datasource.repository.StockRepository
import com.mtc.domain.models.StockDetail

class GetStockDetailUseCase(private val repository: StockRepository) {
    suspend operator fun invoke(key: String): List<StockDetail> {
        return repository.fetchStockDetail(key)
    }
}