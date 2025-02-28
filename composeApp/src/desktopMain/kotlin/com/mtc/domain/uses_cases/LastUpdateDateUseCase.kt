package com.mtc.domain.uses_cases

import com.mtc.data.datasource.repository.StockRepository
import com.mtc.domain.models.LastUpdateModel

class LastUpdateDateUseCase(private val stockRepository: StockRepository) {
    inner class GetLastUpdateDateUseCase {
        suspend operator fun invoke(): String {
            return stockRepository.getLastUpdate().lastUpdateModel
        }
    }

    inner class SetLastUpdateDateUseCase() {
        suspend operator fun invoke(date: String) {
            stockRepository.setLastUpdate(LastUpdateModel(date))
        }
    }
}