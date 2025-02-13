package com.mtc.domain.uses_cases

import com.mtc.data.datasource.repository.StockRepository
import java.io.File

class ReadExcelUseCase(private val stockRepository: StockRepository) {
    operator fun invoke(file: File): List<List<String>> {
        return stockRepository.readExcelFile(file)
    }
}