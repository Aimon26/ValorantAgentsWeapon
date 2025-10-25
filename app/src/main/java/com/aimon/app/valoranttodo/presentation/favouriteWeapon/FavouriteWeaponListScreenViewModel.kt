package com.aimon.app.valoranttodo.presentation.favouriteWeapon

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.aimon.app.valoranttodo.data.local.database.FavWeapon
import com.aimon.app.valoranttodo.data.local.database.ValorantDatabase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

@HiltViewModel
class FavouriteWeaponListScreenViewModel @Inject constructor(
    private val database: ValorantDatabase,

): ViewModel(){
    var items=database.valorantDao().getFavouriteWeapon()
        .stateIn(
            scope = viewModelScope,
            initialValue = emptyList<FavWeapon>(),
            started = SharingStarted.WhileSubscribed(50000)
        )
}