package com.aimon.app.valoranttodo.di

import android.content.Context
import androidx.room.Room
import androidx.room.RoomDatabase
import com.aimon.app.valoranttodo.data.local.database.ValorantDatabase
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
    fun provideDatabase(
        @ApplicationContext context: Context
    ): ValorantDatabase = Room.databaseBuilder(
        context,
        ValorantDatabase::class.java,
        "valorant_database"
    ).fallbackToDestructiveMigration().build()

}