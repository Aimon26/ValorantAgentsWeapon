@file:OptIn(ExperimentalMaterial3Api::class)

package com.aimon.app.valoranttodo
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.lifecycle.lifecycleScope
import androidx.room.Room
import com.aimon.app.valoranttodo.data.network.api.ApiService
import com.aimon.app.valoranttodo.data.network.api.RetrofitInstance
import com.aimon.app.valoranttodo.data.local.database.Valorant
import com.aimon.app.valoranttodo.model.Agent
import com.aimon.app.valoranttodo.ui.MainScreen
import com.aimon.app.valoranttodo.ui.theme.ValorantTodoTheme
import com.aimon.app.valoranttodo.data.local.database.ValorantDatabase
import dagger.hilt.android.AndroidEntryPoint


import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ValorantTodoTheme {
                Scaffold {
                    Box(modifier = Modifier.padding(it)){
                        MainScreen()
                    }
                }
            }
        }
    }
}
