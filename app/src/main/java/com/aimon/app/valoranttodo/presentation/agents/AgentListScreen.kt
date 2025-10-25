import android.R.attr.onClick
import androidx.compose.ui.Modifier
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.aimon.app.valoranttodo.model.Agent
import com.aimon.app.valoranttodo.model.AgentResponse
import com.aimon.app.valoranttodo.ui.theme.ValorantFont
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import com.aimon.app.valoranttodo.presentation.agents.AgentListViewModel


@Composable
fun AgentListScreen(
    navController: NavController,
    viewModel: AgentListViewModel = hiltViewModel(),

) {

    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    Column(
        modifier = Modifier
            .fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        if(uiState.isLoading){
            CircularProgressIndicator()
        }else if(uiState.errorMessage != null){
            Text("${uiState.errorMessage}")
        }else{
            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                content = {
                    items(count = (uiState.agents.size)) { it ->
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(
                                    horizontal = 5.dp,
                                    vertical = 5.dp
                                )
                                .background(Color.Red),
                            onClick = {
                                navController.navigate(route = "DetailsScreen/${uiState.agents[it].uuid}")
                            }

                        ) {
                            Column{
                                Box(
                                    modifier = Modifier
                                        .padding(
                                            horizontal = 10.dp,
                                            vertical = 10.dp
                                        )
                                        .background(Color.LightGray)
                                        .size(200.dp),
                                    contentAlignment = Alignment.Center
                                ) {
                                    AsyncImage(
                                        model = uiState.agents[it].background,
                                        contentDescription = null,
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .height(300.dp)
                                            .graphicsLayer(
                                                alpha=0.4f
                                            )
                                    )

                                    AsyncImage(
                                        model = uiState.agents[it].fullPortraitV2,
                                        contentDescription = null,
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .height(300.dp)
                                    )
                                }
                                Row() {
                                    IconButton(
                                        onClick = {
                                            viewModel.saveFav(uiState.agents[it])
                                        }
                                    ) {
                                        Icon(
                                            imageVector = Icons.Filled.Favorite,
                                            contentDescription = "Favourite"
                                        )
                                    }
                                    Text(
                                        uiState.agents[it].displayName,
                                        fontFamily = ValorantFont,
                                        fontSize = 18.sp,
                                        modifier = Modifier
                                            .fillMaxWidth(),
                                        textAlign = TextAlign.Center
                                    )
                                }
                            }

                        }
                    }
                })
        }
    }
}


@Preview(showBackground = true, showSystemUi = true)
@Composable
fun AgentListScreenPreview() {

    val dummyAgentsPreview = listOf(
        Agent(
            displayName = "Phoenix",
            uuid = "agent-uuid-phoenix",
            displayIcon = "", // Optional: add a URL for image
            description = "Phoenix’s star power shines through in his fighting style.",
            abilities = emptyList(),
            assetPath = "",
            background = "",
            backgroundGradientColors = emptyList(),
            bustPortrait = "",
            characterTags = emptyList(),
            displayIconSmall = "",
            fullPortrait = "",
            fullPortraitV2 = "",
            homeScreenPromoTileImage = "",
            isAvailableForTest = true,
            isBaseContent = true,
            isFullPortraitRightFacing = true,
            isPlayableCharacter = true,
            killfeedPortrait = "",
            minimapPortrait = "",
            recruitmentData = null,
            releaseDate = "",
            developerName = "",
            role = AgentResponse.Data.Role(
                assetPath = "",
                description = "",
                displayIcon = "",
                displayName = "",
                uuid = ""
            ),
            voiceLine = null
        ),
        Agent(
            displayName = "Sage",
            uuid = "agent-uuid-sage",
            displayIcon = "",
            description = "Sage creates safety for herself and her team wherever she goes.",
            abilities = emptyList(),
            assetPath = "",
            background = "",
            backgroundGradientColors = emptyList(),
            bustPortrait = "",
            developerName = "",
            characterTags = emptyList(),
            displayIconSmall = "",
            fullPortrait = "",
            fullPortraitV2 = "",
            homeScreenPromoTileImage = "",
            isAvailableForTest = true,
            isBaseContent = true,
            isFullPortraitRightFacing = false,
            isPlayableCharacter = true,
            killfeedPortrait = "",
            minimapPortrait = "",
            recruitmentData = null,
            releaseDate = "",
            role = AgentResponse.Data.Role(
                assetPath = "",
                description = "",
                displayIcon = "",
                displayName = "",
                uuid = ""
            ),
            voiceLine = null
        )
    )

}