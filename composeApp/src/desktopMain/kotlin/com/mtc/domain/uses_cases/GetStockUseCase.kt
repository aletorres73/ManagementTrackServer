package com.mtc.domain.uses_cases

import com.mtc.data.datasource.repository.StockRepository
import com.mtc.domain.models.StockModel


class GetStockUseCase(private val repository: StockRepository) {
    suspend operator fun invoke(onSeason: Boolean): List<StockModel> {
        return repository.fetchStockBySeason(onSeason)
    }
}