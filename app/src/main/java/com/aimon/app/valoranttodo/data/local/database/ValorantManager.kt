package com.aimon.app.valoranttodo.data.local.database

import com.aimon.app.valoranttodo.model.Agent

interface ValorantManager {
    fun addFavourite(valorant: Valorant)
    fun getFavourite(): List<Valorant>
    fun delete(valorant: Valorant)
}