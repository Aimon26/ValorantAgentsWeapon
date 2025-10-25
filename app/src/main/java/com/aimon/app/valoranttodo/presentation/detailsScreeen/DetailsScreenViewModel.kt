package com.aimon.app.valoranttodo.presentation.detailsScreeen

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.rememberTopAppBarState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.text.style.TextOverflow
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.compose.viewModel
import com.aimon.app.valoranttodo.data.local.database.Valorant
import com.aimon.app.valoranttodo.data.local.database.ValorantDatabase
import com.aimon.app.valoranttodo.data.network.api.RetrofitInstance
import com.aimon.app.valoranttodo.model.Agent
import com.aimon.app.valoranttodo.model.Agent2
import com.aimon.app.valoranttodo.model.AgentDetails
import com.aimon.app.valoranttodo.model.AgentResponse
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class DetailsScreenViewModel @Inject constructor(
    val database: ValorantDatabase,
    val saveStateHandler: SavedStateHandle
): ViewModel() {
    var _uiState= MutableStateFlow<AgentDetailsUiState>(AgentDetailsUiState())
    var uiState=_uiState.asStateFlow()

    private val apiService = RetrofitInstance.api

    init {
        saveStateHandler.get<String>("id")?.let {
            showDetails(it)
        }

    }

    fun saveFav2(item: Agent2){
        viewModelScope.launch {
            database.valorantDao().addFavourite(Valorant(
                uuid = item.uuid,
                background = item.background,
                displayName = item.displayName,
                fullPortraitV2 = item.fullPortraitV2
            ))
        }
    }


    fun showDetails(id: String) {
        viewModelScope.launch {
            try{
                _uiState.update { state-> state.copy(
                    isLoading=true
                )}
                var agent=apiService.showAgents(id)
                _uiState.update { state -> state.copy(
                    isLoading = false,
                    agent=agent
                ) }
            }
            catch(e: Exception){
                _uiState.update{state->state.copy(
                    messageError = e.message?:"Something Went Wrong"

                )}
            }
        }
    }
}


data class AgentDetailsUiState(
    val isLoading: Boolean = true,
    val messageError:String?=null,
    val agent: AgentDetails?=null

)
