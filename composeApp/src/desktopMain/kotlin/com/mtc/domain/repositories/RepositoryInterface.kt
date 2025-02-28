package com.mtc.domain.repositories

import com.mtc.data.sourcemodels.RemoteResultStock
import com.mtc.data.sourcemodels.RemoteResultStockDetail
import com.mtc.domain.models.LastUpdateModel
import com.mtc.domain.models.StockDetail
import com.mtc.domain.models.StockModel
import java.io.File

interface RepositoryInterface {
    suspend fun fetchStockBySeason(onSeason: Boolean): List<StockModel>

    suspend fun fetchStockDetail(key: String): List<StockDetail>

    suspend fun fetchArticleInfo(key: String): StockModel

    fun saveStockId(key: String): Boolean

    fun checkStockId(key: String): Boolean

    fun RemoteResultStock.toDomain(): StockModel

    fun RemoteResultStockDetail.toDomain(): StockDetail

    fun readExcelFile(file: File): Pair<List<String>, List<List<String>>>

    fun List<String>.toDomainArticles(): RemoteResultStock

    fun List<String>.toDomainStockDetail(): RemoteResultStockDetail

    suspend fun updateStockDetailByExcelModel(excelDataList: List<String>): Boolean

    suspend fun updateArticlesByExcelModel(excelDataList: List<String>): Boolean

    suspend fun updateStockModel(data: StockModel): Boolean

    suspend fun getLastUpdate(): LastUpdateModel

    suspend fun setLastUpdate(date: LastUpdateModel)
}