package com.aimon.app.valoranttodo.data.local.database

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class Valorant(
    @PrimaryKey(autoGenerate = false)
    var uuid: String,
    val background: String,
    val displayName: String,
    val fullPortraitV2: String,
)
