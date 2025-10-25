package com.aimon.app.valoranttodo.presentation.weaponDetails

import android.R.id.message
import android.os.Handler
import android.os.Message
import android.util.Log
import androidx.compose.material3.Text
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.compose.viewModel
import com.aimon.app.valoranttodo.data.local.database.FavWeapon
import com.aimon.app.valoranttodo.data.local.database.ValorantDatabase
import com.aimon.app.valoranttodo.data.network.api.RetrofitInstance
import com.aimon.app.valoranttodo.model.DisplayWeapon
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class DisplayWeaponScreenViewModel @Inject constructor(
    var database: ValorantDatabase,
    var saveStateHandler: SavedStateHandle

) : ViewModel() {
    var _uiState = MutableStateFlow<DisplayWe>(DisplayWe())
    var uiState = _uiState.asStateFlow()
    var apiService = RetrofitInstance.api

    init {
        saveStateHandler.get<String>("id")?.let {
            Log.d("DisplayWeapon", "${it}")
            showWeapon(it)
        }
    }

    fun showWeapon(id: String) {
        viewModelScope.launch(){
            try {
                _uiState.update { state ->
                    state.copy(
                        isLoading = true
                    )
                }
                var weap = apiService.displayWeapon(id)
                Log.d("DisplayWeapon", "${weap}")
                _uiState.update { state ->
                    state.copy(
                        isLoading = false,
                        weaponss = weap
                    )
                }
            }catch (e: Exception) {
                _uiState.update { state->state.copy(
                message= e.message?: "Something Went Wrong",
                isLoading=false
                ) }
            }


        }

    }
    fun showFavWeapon(item: DisplayWeapon.Data){
        viewModelScope.launch {
            database.valorantDao().addFavouriteWeapon(FavWeapon(
                uuid = item.uuid,
                displayName = item.displayName,
                displayIcon = item.displayIcon,
                category = item.category
            ))
        }

    }


}



data class DisplayWe(
    var isLoading: Boolean = true,
    var message: String? = null,
    var weaponss: DisplayWeapon?=null
)