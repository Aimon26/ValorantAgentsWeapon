package com.aimon.app.valoranttodo.data.local.database

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class FavWeapon(
    @PrimaryKey(autoGenerate = false)
    val uuid: String,
    val displayIcon: String,
    val displayName: String,
    val category: String
)