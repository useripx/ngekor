package com.yogiario.ngekorapps.di

import android.content.Context
import androidx.room.Room
import com.yogiario.ngekorapps.data.local.NgekorDatabase
import com.yogiario.ngekorapps.data.local.RouteDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): NgekorDatabase {
        return Room.databaseBuilder(
            context,
            NgekorDatabase::class.java,
            "ngekor_database"
        ).build()
    }

    @Provides
    @Singleton
    fun provideRouteDao(database: NgekorDatabase): RouteDao {
        return database.routeDao()
    }
}
