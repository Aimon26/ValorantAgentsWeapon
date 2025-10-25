package com.aimon.app.valoranttodo.data.network.api

import com.aimon.app.valoranttodo.model.AgentDetails
import com.aimon.app.valoranttodo.model.AgentResponse
import com.aimon.app.valoranttodo.model.DisplayWeapon
import com.aimon.app.valoranttodo.model.Weapons
import retrofit2.http.GET
import retrofit2.http.Path
import kotlin.uuid.Uuid

interface ApiService {
    @GET("v1/agents")
    suspend fun getAgents(): AgentResponse

    @GET("v1/agents/{uuid}")
    suspend fun showAgents(@Path("uuid") uuid: String): AgentDetails

    @GET("v1/weapons")
    suspend fun showAllWeapons(): Weapons

    @GET("v1/weapons/{uuid}")
    suspend fun displayWeapon(@Path("uuid")uuid: String): DisplayWeapon

}