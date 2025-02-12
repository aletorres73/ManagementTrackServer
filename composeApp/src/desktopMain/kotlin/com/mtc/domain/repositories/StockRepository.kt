package com.mtc.domain.repositories

import com.mtc.data.remote_models.toStockDetailModel
import com.mtc.data.remote_models.toStockModel
import com.mtc.data.remote_services.StockService
import com.mtc.domain.models.StockDetail
import com.mtc.domain.models.StockModel

class StockRepository(
    private val service: StockService,
    var stockId: String
) {
    //    private var stockId = ""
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
        if (key == stockId)
            println("ya se guardo")
        else
            stockId = key
    }

    fun checkStockId(key: String): Boolean {
        return stockId != key
    }
}
