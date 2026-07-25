package com.yogiario.ngekorapps.data.worker

import android.content.Context
import androidx.hilt.work.HiltWorker
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.google.firebase.firestore.FirebaseFirestore
import com.yogiario.ngekorapps.data.local.RouteDao
import dagger.assisted.Assisted
import dagger.assisted.AssistedInject
import kotlinx.coroutines.tasks.await

@HiltWorker
class SyncWorker @AssistedInject constructor(
    @Assisted appContext: Context,
    @Assisted workerParams: WorkerParameters,
    private val routeDao: RouteDao,
    private val firestore: FirebaseFirestore
) : CoroutineWorker(appContext, workerParams) {

    override suspend fun doWork(): Result {
        return try {
            val unsyncedRoutes = routeDao.getUnsyncedRoutes()
            if (unsyncedRoutes.isNotEmpty()) {
                val batch = firestore.batch()
                val routesCollection = firestore.collection("Routes")

                unsyncedRoutes.forEach { route ->
                    val docRef = routesCollection.document()
                    val routeData = hashMapOf(
                        "convoyId" to route.convoyId,
                        "latitude" to route.latitude,
                        "longitude" to route.longitude,
                        "timestamp" to route.timestamp
                    )
                    batch.set(docRef, routeData)
                }

                // Jalankan batch upload ke Firestore
                batch.commit().await()

                // Tandai sudah di-sync di Room
                routeDao.markAsSynced(unsyncedRoutes.map { it.id })
            }
            Result.success()
        } catch (e: Exception) {
            e.printStackTrace()
            Result.retry()
        }
    }
}
