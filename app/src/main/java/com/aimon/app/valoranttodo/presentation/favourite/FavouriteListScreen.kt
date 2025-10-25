package com.aimon.app.valoranttodo.presentation.favourite

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ModifierLocalBeyondBoundsLayout
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.aimon.app.valoranttodo.R
import com.aimon.app.valoranttodo.data.local.database.Valorant
import com.aimon.app.valoranttodo.ui.theme.ValorantFont

@Composable
fun FavouriteListScreen(
    navController: NavController,
    viewModel: FavouriteViewModel = hiltViewModel()
) {
    val items by viewModel.items.collectAsStateWithLifecycle()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White),
    ) {
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            content = {

                items(count = (items.size), key = {it}) { it ->
                    Card(
                        modifier = Modifier
                            .animateItem()
                            .fillMaxWidth()
                            .padding(
                                horizontal = 5.dp,
                                vertical = 5.dp
                            )
                            .background(Color.Red),
                        onClick = {
                            navController.navigate("DetailsScreen/${items[it].uuid}")
                        }
                    ) {
                        Row() {
                            Spacer(modifier = Modifier.width(130.dp))
                            IconButton(onClick = {
                                viewModel.delete(items[it])
                            }) {
                                Icon(
                                    painter = painterResource(R.drawable.outline_delete_24),
                                    contentDescription = null,
                                )
                            }
                        }
                        Column(

                        ){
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
                                    model = items[it],
                                    contentDescription = null,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(300.dp)
                                        .graphicsLayer(
                                            alpha=0.4f
                                        )
                                )

                                AsyncImage(
                                    model = items[it].fullPortraitV2,
                                    contentDescription = null,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(300.dp)
                                )
                            }
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.Center
                            ) {
                                Text(
                                    "${items[it].displayName}",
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