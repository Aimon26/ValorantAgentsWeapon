package com.aimon.app.valoranttodo.data.local.database

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface ValorantDao {
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun addFavourite(valorant: Valorant)

    @Delete
    suspend fun delete(valorant: Valorant)

    @Query("SELECT * FROM Valorant")
    fun getFavourite(): Flow<List<Valorant>>

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun addFavouriteWeapon(favWeapon: FavWeapon)

    @Query("SELECT * FROM FavWeapon")
    fun getFavouriteWeapon(): Flow<List<FavWeapon>>


}