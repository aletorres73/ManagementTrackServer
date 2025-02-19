package com.mtc.data.datasource.repository

import com.mtc.data.datasource.services.ExcelDataSource
import com.mtc.data.datasource.services.StockService
import com.mtc.data.models.RemoteResultStock
import com.mtc.data.models.RemoteResultStockDetail
import com.mtc.domain.models.ExcelFileModel
import com.mtc.domain.models.StockDetail
import com.mtc.domain.models.StockModel
import com.mtc.domain.repositories.RepositoryInterface
import java.io.File

class StockRepository(
    private val service: StockService,
    private val excelDataSource: ExcelDataSource,
    private var stockId: String,
//    var excelData: List<List<String>>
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

    override fun saveStockId(key: String) {
        if (key == stockId)
            println("ya se guardo")
        else
            stockId = key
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
        onSeason = onSeason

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

    override fun List<String>.toDomain(): ExcelFileModel {
        val moduleMap = mutableMapOf<String, String>()
        for (i in 8..18) {
            var pair = 27
            val value = this[i].toInt()
            if (value != 0)
                moduleMap[pair.toString()] = value.toString()
            pair += 1
        }
        println("$moduleMap")
        return ExcelFileModel(
            idStock = this[0],
            idArticle = this[1],
            article = this[2],
            color = this[3],
            toDispatch = this[4],
            inProcess = this[5],
            stock = this[6],
            price = this[7],
            moduleMap = moduleMap,
            imageLink = this[19],
            onSeason = this[20],
            isFirstArticle = this[21],
        )

    }

    override fun readExcelFile(file: File): Pair<List<String>, List<List<String>>> {
        val excelDataSource = excelDataSource.readExcelFile(file)
        val header = excelDataSource[0]
        val data = excelDataSource.drop(1)
        return Pair(header, data)
    }
}


