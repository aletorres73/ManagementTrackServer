package com.mtc.data.datasource.services

import android.util.Log
import com.mtc.data.sourcemodels.LastUpdateRemoteResult
import com.mtc.data.sourcemodels.RemoteResultStock
import com.mtc.data.sourcemodels.RemoteResultStockDetail
import dev.gitlive.firebase.firestore.FieldPath
import dev.gitlive.firebase.firestore.FirebaseFirestore

class StockService(private val db: FirebaseFirestore) {
    companion object {
        //        const val COLLECTION_STOCK_DETAIL = "stock"
//        const val COLLECTION_STOCK = "articles"
        const val COLLECTION_STOCK_DETAIL = "stock_test"
        const val COLLECTION_STOCK = "articles_test"
        const val FIELD_STOCK_NAME = "ID"
    }

    suspend fun getStockDetailCollection(id: String): List<RemoteResultStockDetail> {
        return try {
            Log.i("getStockDetailCollection", "Id article: $id")
            val data = db
                .collection(COLLECTION_STOCK_DETAIL)
                .where { FieldPath(FIELD_STOCK_NAME).equalTo(id) }
                .get()
                .documents
                .map { it.data<RemoteResultStockDetail>() }
            println("Data from getStockDetailCollection: $data")
            data
        } catch (e: Exception) {
            println("Error fetching data from getStockDetailCollection: $e")
            emptyList()
        }
    }

    suspend fun getStockArticleInfo(id: String): RemoteResultStock {
        return try {
            Log.i("getStockDetailCollection", "Id article: $id")
            val data = db
                .collection(COLLECTION_STOCK)
                .where { FieldPath(FIELD_STOCK_NAME).equalTo(id) }
                .get()
                .documents
                .map { it.data<RemoteResultStock>() }
                .first()
            println("Data from getStockArticleInfo: $data")
            data
        } catch (e: Exception) {
            println("Error fetching data from getStockArticleInfo: $e")
            RemoteResultStock()
        }
    }

    suspend fun getStockCollectionByField(
        field: String,
        value: Boolean
    ): List<RemoteResultStock> {
        return try {
            val data = db
                .collection(COLLECTION_STOCK)
                .where { FieldPath(field).equalTo(value) }
                .get()
                .documents
                .map { it.data<RemoteResultStock>() }
            Log.i("firestore", "getStockCollectionByField: $data")
            data
        } catch (e: Exception) {
            Log.e("firestore", "getStockCollectionByField: ", e)
            emptyList()
        }
    }

    suspend fun updateStockByExcelModel(data: RemoteResultStockDetail): Boolean {
        return try {
//            db.collection(COLLECTION_STOCK_DETAIL)
//                .document(data.idStock)
//                .set(data = data, merge = true)
            true
        } catch (e: Exception) {
            Log.e("firestore", "updateStockByExcelModel: ", e)
            false
        }
    }

    suspend fun updateStockByExcelModel(data: RemoteResultStock): Boolean {
        return try {
//            Log.i("firestore", "updateStockByExcelModel: $data")
//            db.collection(COLLECTION_STOCK)
//                .document(data.id)
//                .set(data = data, merge = true)
            true
        } catch (e: Exception) {
            Log.e("firestore", "updateStockByExcelModel: ", e)
            false
        }
    }

    suspend fun updateStockModel(data: RemoteResultStock): Boolean {
        return try {
            db.collection(COLLECTION_STOCK)
                .document(data.id)
                .set(data = data, merge = true)
            Log.e("firestore", "updateStockModel: Successes")
            true
        } catch (e: Exception) {
            Log.e("firestore", "updateStockModel: ", e)
            false
        }
    }

    suspend fun setLastUpdate(date: LastUpdateRemoteResult) {
        try {
            db.collection("lastUpdate")
                .document("lastUpdate")
                .set(data = date, merge = true)
            Log.e("firestore", "setLastUpdate: Successes")
        } catch (e: Exception) {
            Log.e("firestore", "setLastUpdate: $e")
        }
    }

    suspend fun getLastUpdate(): LastUpdateRemoteResult {
        return try {
            val date = db
                .collection("lastUpdate")
                .document("lastUpdate")
                .get()
                .data<LastUpdateRemoteResult>()
            Log.e("firestore", "getLastUpdate: $date")
            date
        } catch (e: Exception) {
            Log.e("firestore", "getLastUpdate: $e")
            LastUpdateRemoteResult()
        }

    }
}