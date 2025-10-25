package com.aimon.app.valoranttodo.presentation.weapon

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.compose.viewModel
import com.aimon.app.valoranttodo.data.local.database.ValorantDatabase
import com.aimon.app.valoranttodo.data.network.api.RetrofitInstance
import com.aimon.app.valoranttodo.model.Weapons
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class WeaponListScreenViewModel @Inject constructor(
    val database: ValorantDatabase
): ViewModel() {

    private val _uiState = MutableStateFlow<WeaponUiState>(WeaponUiState())
    var uiState = _uiState.asStateFlow()
    var apiService = RetrofitInstance.api

    init {
      showWeapon()
    }


    fun showWeapon() {
        try {
            _uiState.update {state->state.copy(
                isLoading = true
            ) }
            viewModelScope.launch {
                var weapon = apiService.showAllWeapons()
                _uiState.update { state->state.copy(
                    isLoading = false,
                    weapons = weapon.data.toMutableList()
                )}
            }
        }catch (e: Exception){
            _uiState.update { state->state.copy(
                message = e.message?:"Something Went Wrong",
                isLoading = false
            ) }
        }
    }
}



data class WeaponUiState(
    var isLoading:Boolean=true,
    var message:String?=null,
    var weapons: MutableList<Weapons.Data> = mutableListOf<Weapons.Data>()
)