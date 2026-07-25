package com.yogiario.ngekorapps.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

@Dao
interface RouteDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertRoute(route: RouteEntity)

    @Query("SELECT * FROM route_table WHERE isSynced = 0 ORDER BY timestamp ASC")
    suspend fun getUnsyncedRoutes(): List<RouteEntity>

    @Query("UPDATE route_table SET isSynced = 1 WHERE id IN (:ids)")
    suspend fun markAsSynced(ids: List<Int>)
    
    @Query("DELETE FROM route_table WHERE isSynced = 1")
    suspend fun clearSyncedRoutes()
}
