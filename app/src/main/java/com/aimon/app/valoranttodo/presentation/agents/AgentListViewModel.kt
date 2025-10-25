package com.aimon.app.valoranttodo.presentation.agents

import AgentListScreen
import android.util.Log
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.rememberTopAppBarState
import androidx.compose.runtime.Composable
import androidx.compose.ui.text.style.TextOverflow
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.NavController
import com.aimon.app.valoranttodo.data.local.database.Valorant
import com.aimon.app.valoranttodo.data.local.database.ValorantDatabase
import com.aimon.app.valoranttodo.data.network.api.RetrofitInstance
import com.aimon.app.valoranttodo.model.Agent
import com.aimon.app.valoranttodo.presentation.detailsScreeen.AgentDetailsUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AgentListViewModel @Inject constructor(
    val database: ValorantDatabase
) : ViewModel(){

    private val _uiState = MutableStateFlow<AgentUiState>(AgentUiState())
    val uiState = _uiState.asStateFlow()

    private val apiService = RetrofitInstance.api


    init {
        getAgents()
    }

    fun saveFav(item: Agent){
        viewModelScope.launch {
            database.valorantDao().addFavourite(Valorant(
                uuid = item.uuid,
                background = item.background,
                displayName = item.displayName,
                fullPortraitV2 = item.fullPortraitV2
            ))
        }
    }

    private fun getAgents(){
        viewModelScope.launch {
            try {
                _uiState.update { state -> state.copy(
                    isLoading = true
                ) }
                val agents = apiService.getAgents()
                _uiState.update { state -> state.copy(
                    isLoading = false,
                    agents = agents.data.toMutableList()
                ) }
            }catch (e: Exception){
                _uiState.update { state -> state.copy(
                    errorMessage = e.message ?: "Something went wrong",
                    isLoading = false
                ) }
            }
        }
    }


}



data class AgentUiState(
    val isLoading: Boolean = true,
    val errorMessage: String? = null,
    val agents: MutableList<Agent> = mutableListOf<Agent>()
)
