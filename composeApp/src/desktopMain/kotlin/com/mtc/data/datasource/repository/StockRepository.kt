package com.mtc.data.datasource.repository

import com.mtc.data.datasource.services.ExcelDataSource
import com.mtc.data.datasource.services.StockService
import com.mtc.data.sourcemodels.RemoteResultStock
import com.mtc.data.sourcemodels.RemoteResultStockDetail
import com.mtc.data.sourcemodels.toDomain
import com.mtc.domain.models.LastUpdateModel
import com.mtc.domain.models.StockDetail
import com.mtc.domain.models.StockModel
import com.mtc.domain.models.toRemoteDomain
import com.mtc.domain.repositories.RepositoryInterface
import java.io.File

class StockRepository(
    private val service: StockService,
    private val excelDataSource: ExcelDataSource,
    private var stockId: String,
) : RepositoryInterface {
    override suspend fun fetchStockBySeason(onSeason: Boolean): List<StockModel> {
        return service.getStockCollectionByField(
            field = "TEMPORADA ACTUAL",
            value = onSeason
        ).map { it.toDomain() }.sortedBy { it.name }
    }

    override suspend fun fetchStockDetail(key: String): List<StockDetail> {
        return service.getStockDetailCollection(key).map { it.toDomain() }
            .sortedBy { it.id }
    }

    override suspend fun fetchArticleInfo(key: String): StockModel {
        return service.getStockArticleInfo(key).toDomain()
    }

    override fun saveStockId(key: String): Boolean {
        return if (key == stockId) {
            println("ya se guardo")
            false
        } else {
            stockId = key
            true
        }
    }

    override fun checkStockId(key: String): Boolean {
        return stockId != key
    }

    override fun RemoteResultStock.toDomain() = StockModel(
        id = id,
        stockId = stockId,
        name = name,
        image = image,
        module = module,
        price = price,
        onSeason = onSeason,
        comments = comments

    )

    override fun RemoteResultStockDetail.toDomain() = StockDetail(
        id = id,
        idStock = idStock,
        color = color,
        production = production,
        stock = stock,
        image = image,
        notDispatched = notDispatched,
    )

    override fun List<String>.toDomainArticles(): RemoteResultStock {
        val moduleMap = mutableMapOf<String, Int>()
        var pair = 27
        for (i in 8..26) {
            val value = this[i].toInt()
            if (value != 0)
                moduleMap[pair.toString()] = value
            pair += 1
        }
        return RemoteResultStock(
            stockId = this[0],
            id = this[1],
            name = this[2],
            module = moduleMap,
            price = this[7].toInt(),
            image = this[27],
            onSeason = this[28].toBoolean(),
        )
    }

    override fun List<String>.toDomainStockDetail() = RemoteResultStockDetail(
        idStock = this[0],
        id = this[1],
        color = this[3],
        notDispatched = this[4].toInt(),
        production = this[5].toInt(),
        stock = this[6].toInt(),
        image = this[27],
    )

    override fun readExcelFile(file: File): Pair<List<String>, List<List<String>>> {
        val excelDataSource = excelDataSource.readExcelFile(file)
        val header = excelDataSource[0]
        val data = excelDataSource.drop(1)
        return Pair(header, data)
    }

    override suspend fun updateStockDetailByExcelModel(excelDataList: List<String>): Boolean {
        val data = excelDataList.toDomainStockDetail()
        println(data)
        return service.updateStockByExcelModel(data)
    }

    override suspend fun updateArticlesByExcelModel(excelDataList: List<String>): Boolean {
        val data = excelDataList.toDomainArticles()
        println(data)
        return service.updateStockByExcelModel(data)
    }

    override suspend fun updateStockModel(data: StockModel): Boolean {
        return service.updateStockModel(data.toRemoteDomain())
    }

    override suspend fun getLastUpdate(): LastUpdateModel {
        return service.getLastUpdate().toDomain()
    }

    override suspend fun setLastUpdate(date: LastUpdateModel) {
        service.setLastUpdate(date.toRemoteDomain())
    }
}


