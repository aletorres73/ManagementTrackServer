package com.mtc.domain.service

import android.util.Log
import com.mtc.data.remote.RemoteResultStock
import com.mtc.data.remote.RemoteResultStockDetail
import dev.gitlive.firebase.firestore.FieldPath
import dev.gitlive.firebase.firestore.FirebaseFirestore

class StockService(private val db: FirebaseFirestore) {
    companion object {
        const val COLLECTION_STOCK_DETAIL = "stock"
        const val COLLECTION_STOCK = "articles"
        const val FIELD_STOCK_NAME = "ID"
    }

    suspend fun getStockCollection(): List<RemoteResultStock> {
        return try {
            val data = db
                .collection(COLLECTION_STOCK)
                .get()
                .documents
                .map { it.data<RemoteResultStock>() }
            Log.i("Firestore", "Data from getStockCollection: $data")
            data
        } catch (e: Exception) {
            Log.e("Firestore", "firestore getCollections: ", e)
            emptyList()
        }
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
            Log.i("getStockDetailCollection", "Data from firestore: $data")
            data
        } catch (e: Exception) {
            Log.e("getStockDetailCollection", "firestore getCollections: ", e)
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
            Log.i("firestore", "Data from getStockArticleInfo: $data")
            data
        } catch (e: Exception) {
            Log.e("firestore", "Error fetching data from getStockArticleInfo", e)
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
}