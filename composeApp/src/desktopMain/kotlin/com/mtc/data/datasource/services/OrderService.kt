package com.mtc.data.datasource.services

import android.util.Log
import com.google.firebase.firestore.Query
import com.mtc.data.sourcemodels.OrderRemoteResult
import dev.gitlive.firebase.firestore.DocumentSnapshot
import dev.gitlive.firebase.firestore.FieldPath
import dev.gitlive.firebase.firestore.FirebaseFirestore

class OrderService(private val db: FirebaseFirestore) {
    companion object {
        const val COLLECTION_ORDERS = "orders"
        const val COLLECTION_USERS = "Usuarios"
    }

    private var lastDocumentSnapshot: DocumentSnapshot? = null
    private var hasMore = true

    fun resetPagination() {
        lastDocumentSnapshot = null
        hasMore = true

    }

    suspend fun getUserName(userId: String): Pair<String?, String?> {
        return try {
            val snapshot = db.collection(COLLECTION_USERS)
                .where { FieldPath("ID").equalTo(userId) }
                .get()
                .documents
                .map { it.get("NOMBRE") as? String to it.get("APELLIDO") as? String }
            snapshot.first()
        } catch (e: Exception) {
            Log.e("firestore", "Error on getUserName: $e")
            "" to ""
        }
    }

    suspend fun getAllOrders(limit: Long): Pair<List<OrderRemoteResult>, Boolean> {
        return try {
            if (!hasMore) return emptyList<OrderRemoteResult>() to false

            val query = db.collection(COLLECTION_ORDERS)
                .orderBy("ID", Query.Direction.DESCENDING)
                .limit(limit)
                .let { if (lastDocumentSnapshot != null) it.startAfter(lastDocumentSnapshot!!) else it }

            val snapshot = query.get()

            if (snapshot.documents.isEmpty()) {
                hasMore = false
                Log.i("firestore", "on fetchOrders: empty")
                return emptyList<OrderRemoteResult>() to false
            }
            lastDocumentSnapshot = snapshot.documents.last()

            val items = snapshot.documents.mapNotNull { doc ->
                try {
                    doc.data<OrderRemoteResult>()
                    /*                   OrderRemoteResult(
                                           clientId = doc.get("Cliente Id") ?: "",
                                           clientName = doc.get("Razon Social") ?: ""
                                       )*/
                } catch (e: Exception) {
                    Log.e("firestore", "Error on fetchOrders: $e")
                    null
                }
            }

            Log.i("firestore", "on fetchOrders: $items")
            items to true

        } catch (e: Exception) {
            Log.e("firestore", "Error on fetchOrders: $e")
            emptyList<OrderRemoteResult>() to false
        }
    }

    suspend fun updateOrder(order: OrderRemoteResult): Boolean {
        return try {
            db.collection(COLLECTION_ORDERS).document(order.id.toString()).set(order)
            true
        } catch (e: Exception) {
            Log.e("firestore", "Error on updateOrder: $e")
            false
        }
    }
}