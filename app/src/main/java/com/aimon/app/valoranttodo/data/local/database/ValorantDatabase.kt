package com.aimon.app.valoranttodo.data.local.database

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(entities = [Valorant::class, FavWeapon::class], version = 3,exportSchema=true)
abstract class ValorantDatabase : RoomDatabase() {
    abstract fun valorantDao(): ValorantDao
}