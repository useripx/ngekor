package com.yogiario.ngekorapps.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "route_table")
data class RouteEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val convoyId: String,
    val latitude: Double,
    val longitude: Double,
    val timestamp: Long,
    val isSynced: Boolean = false // Penanda status sinkronisasi ke Firestore
)
