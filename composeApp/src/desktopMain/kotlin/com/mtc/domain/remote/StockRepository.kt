package com.mtc.domain.remote

import com.mtc.data.model.StockDetail
import com.mtc.data.model.StockModel
import com.mtc.data.remote.toStockDetailModel
import com.mtc.data.remote.toStockModel
import com.mtc.domain.service.StockService

class StockRepository(private val service: StockService) {
    lateinit var stockId: String
    suspend fun fetchStockBySeason(onSeason: Boolean): List<StockModel> {
        return service.getStockCollectionByField(
            field = "TEMPORADA ACTUAL",
            value = onSeason
        ).map { it.toStockModel() }.sortedBy { it.name }
    }

    suspend fun fetchStockDetail(key: String): List<StockDetail> {
        return service.getStockDetailCollection(key).map { it.toStockDetailModel() }
            .sortedBy { it.id }
    }

    suspend fun fetchArticleInfo(key: String): StockModel {
        return service.getStockArticleInfo(key).toStockModel()
    }

    fun saveStockId(key: String) {
        stockId = key
    }
}
