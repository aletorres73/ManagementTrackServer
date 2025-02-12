package com.mtc.domain.uses_cases

import com.mtc.domain.models.StockModel
import com.mtc.domain.repositories.StockRepository


class GetStockUseCase(private val repository: StockRepository) {
    suspend operator fun invoke(onSeason: Boolean): List<StockModel> {
        return repository.fetchStockBySeason(onSeason)
    }
}