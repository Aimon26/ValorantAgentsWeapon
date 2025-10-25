package com.aimon.app.valoranttodo.presentation.detailsScreeen

import AgentListScreen
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowUpward
import androidx.compose.material.icons.filled.Cloud
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FlashOn
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.Card
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.rememberTopAppBarState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.layout.ModifierLocalBeyondBoundsLayout
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.room.util.TableInfo
import androidx.room.util.copy
import coil.compose.AsyncImage
import com.aimon.app.valoranttodo.R
import com.aimon.app.valoranttodo.model.AgentDetails
import com.aimon.app.valoranttodo.presentation.agents.AgentListViewModel
import com.aimon.app.valoranttodo.ui.theme.ValorantFont
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import com.aimon.app.valoranttodo.model.Agent
import com.aimon.app.valoranttodo.model.Agent2
import com.aimon.app.valoranttodo.model.AgentResponse


@Composable
fun DetailsScreen(
    viewModel: DetailsScreenViewModel,
    onBackClick: () -> Unit,
    navController: NavHostController,
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    DetailsScreen(
        uiState = uiState,
        onBackClick = {
            navController.popBackStack()
        },
        onFavouriteClick={
            viewModel.saveFav2(it)

        }
    )

}

@Composable
fun DetailsScreen(
    uiState: AgentDetailsUiState,
    onBackClick: () -> Unit,
    onFavouriteClick:(Agent2)->Unit
) {
    val currentView = LocalView.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    )
    {
        if(uiState.isLoading)
            CircularProgressIndicator()
        else if(uiState.agent!=null) {
            Column(
                modifier= Modifier
                    .verticalScroll(rememberScrollState()
        )
                    .background(Color.White)
            ){
                CenterAlignedTopAppBarExample(uiState,
                    onBackClick = {
                        onBackClick.invoke()
                    },
                    onFavouriteClick = {
                        onFavouriteClick(uiState.agent.data)
                    }
                )
                Box(
                    modifier = Modifier
                        .padding(
                            horizontal = 10.dp,
                            vertical = 10.dp
                        ).clip(RoundedCornerShape(30.dp))

                        .background(Color.Gray)
                        .size(400.dp)
                        ,
                    contentAlignment = Alignment.Center
                ) {

                    if(!currentView.isInEditMode){
                        AsyncImage(
                            model = uiState.agent.data.background,
                            contentDescription = null,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(300.dp)
                                .graphicsLayer(
                                    alpha = 0.4f
                                )
                        )

                        AsyncImage(
                            model = uiState.agent.data.fullPortraitV2,
                            contentDescription = null,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(300.dp)
                        )
                    }else{
                        Image(
                            painter = painterResource(R.drawable.background),
                            contentDescription = null,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(300.dp)
                                .graphicsLayer(
                                    alpha = 0.4f
                                )
                        )

                        Image(
                            painter = painterResource(R.drawable.fullportrait),
                            contentDescription = null,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(300.dp)
                        )
                    }


                }
                Column(
                    modifier = Modifier
                        .fillMaxWidth()


                ){
                    Column(
                        modifier = Modifier
                            .padding(
                                horizontal = 10.dp,
                                vertical =10.dp
                            )
                    ){
                      Text("Abilities:",
                          fontFamily = ValorantFont,
                          fontWeight= FontWeight.Bold,
                          fontSize = 30.sp,
                          color = Color.Red)
                        Spacer(modifier= Modifier.height(10.dp))
                        Column(){
                        for(i in 0 until uiState.agent.data.abilities.size) {
                                    Card(
                                        modifier= Modifier
                                            .padding(10.dp)
                                            .background(Color.Red)

                                    ){
                                    Column(
                                        modifier = Modifier.padding(10.dp)
                                    ){
                                            Row() {
                                                Icon(
                                                    imageVector = Icons.Default.FlashOn,
                                                    contentDescription = "Blade Storm",
                                                    modifier = Modifier
                                                        .size(30.dp)
                                                        .background(Color.White)
                                                )
                                                Spacer(modifier = Modifier.width(15.dp))
                                                Text(
                                                    uiState.agent.data.abilities[i].slot,
                                                    fontSize = 20.sp,
                                                    fontWeight = FontWeight.Bold
                                                )
                                            }
                                            Spacer(modifier = Modifier.height(10.dp))
                                            Row() {
                                                Icon(
                                                    imageVector = Icons.Default.ArrowUpward,
                                                    contentDescription = "Tailwind",
                                                    modifier = Modifier
                                                        .size(30.dp)
                                                        .background(Color.White)
                                                )
                                                Spacer(modifier = Modifier.width(15.dp))
                                                Text(
                                                    "${uiState.agent.data.abilities[i].description}",
                                                    fontSize = 20.sp,
                                                    fontWeight = FontWeight.Bold
                                                )
                                            }
                                            Spacer(modifier = Modifier.height(10.dp))
                                            Row() {
                                                Icon(
                                                    imageVector = Icons.Default.Cloud,
                                                    contentDescription = "Cloudburst",
                                                    modifier = Modifier
                                                        .size(30.dp)
                                                        .background(Color.White)
                                                )
                                                Spacer(modifier = Modifier.width(15.dp))
                                                Text(
                                                    "${uiState.agent.data.abilities[i].displayName}",
                                                    fontSize = 20.sp,
                                                    fontWeight = FontWeight.Bold
                                                )
                                            }
                                        }
                                    }
                                }

                        }

                    }
                }
            }
        }
        else{
            Text("${uiState.messageError}")
        }

    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CenterAlignedTopAppBarExample(
    uiState: AgentDetailsUiState,
    onBackClick:()-> Unit,
    onFavouriteClick:(Agent2)-> Unit
) {
    val scrollBehavior = TopAppBarDefaults.pinnedScrollBehavior(rememberTopAppBarState())
    CenterAlignedTopAppBar(
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer,
            titleContentColor = MaterialTheme.colorScheme.primary,
        ),
        windowInsets = WindowInsets(0,0,0,0),
        title = {
            Text(
                "${uiState.agent?.data?.displayName}",
                fontFamily = ValorantFont,
                fontWeight = FontWeight.Bold,
                fontSize = 30.sp,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        },
        navigationIcon = {
            IconButton(onClick = {
                onBackClick()

            }) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "Localized description"
                )
            }
        },
        actions = {
            IconButton(onClick = {
                uiState.agent?.data?.let {
                    onFavouriteClick(uiState.agent.data)
                }

            }) {
                Icon(
                    imageVector = Icons.Filled.Favorite,
                    contentDescription = "Localized description"
                )
            }
        },
        scrollBehavior = scrollBehavior,
    )
}


@Preview(showBackground = true)
@Composable
fun AgentDetailsPreview() {
    val previewAgent = AgentDetails(
        data = AgentDetails.Data(
            abilities = listOf(
                AgentDetails.Data.Ability(
                    description = "Throws a flash grenade that blinds enemies.",
                    displayIcon = "https://example.com/flash.png",
                    displayName = "Flashbang",
                    slot = "Ability1"
                ),
                AgentDetails.Data.Ability(
                    description = "Deploys a smoke cloud that blocks vision.",
                    displayIcon = "https://example.com/smoke.png",
                    displayName = "Smoke",
                    slot = "Ability2"
                )
            ),
            assetPath = "/Game/Agents/Duelist",
            background = "android.resource://com.aimon.app.valoranttodo/drawable/background",
            backgroundGradientColors = listOf("#FF5733", "#33C1FF"),
            bustPortrait = "https://example.com/bust.png",
            characterTags = "",
            description = "A fast-paced duelist who excels in taking fights head-on.",
            developerName = "Riot Games",
            displayIcon = "https://example.com/icon.png",
            displayIconSmall = "https://example.com/icon_small.png",
            displayName = "Phoenix",
            fullPortrait = "https://example.com/full.png",
            fullPortraitV2 = "android.resource://com.aimon.app.valoranttodo/drawable/background",
            homeScreenPromoTileImage = "",
            isAvailableForTest = true,
            isBaseContent = true,
            isFullPortraitRightFacing = true,
            isPlayableCharacter = true,
            killfeedPortrait = "https://example.com/killfeed.png",
            minimapPortrait = "https://example.com/minimap.png",
            recruitmentData = "",
            releaseDate = "2020-06-02",
            role = AgentDetails.Data.Role(
                assetPath = "/Game/Roles/Duelist",
                description = "Duelists are self-sufficient fraggers who can take on fights independently.",
                displayIcon = "https://example.com/role_icon.png",
                displayName = "Duelist",
                uuid = "role-uuid"
            ),
            uuid = "agent-uuid",
            voiceLine = ""
        ),
        status = 200
    )

    val previewUiState = AgentDetailsUiState(
        isLoading = false,
        agent = previewAgent,
        messageError = null
    )

    DetailsScreen(uiState = previewUiState, onBackClick = {}, onFavouriteClick = {})
}