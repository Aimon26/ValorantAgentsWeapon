package com.aimon.app.valoranttodo.presentation.favourite

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.aimon.app.valoranttodo.data.local.database.Valorant
import com.aimon.app.valoranttodo.data.local.database.ValorantDatabase
import com.aimon.app.valoranttodo.model.Agent
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class FavouriteViewModel @Inject  constructor(
    private val database: ValorantDatabase
) : ViewModel(){

    fun delete(item: Valorant){
        viewModelScope.launch {
            database.valorantDao().delete(item)
        }
    }
    val items = database.valorantDao().getFavourite()
        .stateIn(
            scope = viewModelScope,
            initialValue = emptyList<Valorant>(),
            started = SharingStarted.WhileSubscribed(50000)
        )


}