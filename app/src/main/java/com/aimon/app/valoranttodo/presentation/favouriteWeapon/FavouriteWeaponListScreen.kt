package com.aimon.app.valoranttodo.presentation.favouriteWeapon

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.aimon.app.valoranttodo.R
import com.aimon.app.valoranttodo.data.local.database.FavWeapon
import com.aimon.app.valoranttodo.model.BottomBarScreen
import com.aimon.app.valoranttodo.model.Weapon
import com.aimon.app.valoranttodo.model.Weapons
import com.aimon.app.valoranttodo.ui.theme.ValorantFont
import com.aimon.app.valoranttodo.ui.theme.ValorantTodoTheme

@Composable
fun FavouriteWeaponListScreen(
    navController: NavController,
    viewModel: FavouriteWeaponListScreenViewModel = hiltViewModel()
) {
    val items by viewModel.items.collectAsStateWithLifecycle()
    FavouriteWeaponListScreen(item = items, onCardClick = {
        navController.navigate("DisplayWeaponScreen/${items[it].uuid}")
    })
}

@Composable
fun FavouriteWeaponListScreen(
    item: List<FavWeapon>,
    onCardClick:(Int)-> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .padding(10.dp)

    ) {
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            content = {
                items(count = item.size, key = { it }) { it ->
                    ItemCard(it=it,item=item, onCardClick = {
                        onCardClick.invoke(it)

                    })

                }


            })

    }
}

@Composable
fun ItemCard(
    it:Int,
    item:List<FavWeapon>,
    onCardClick:()-> Unit
){
    Card(
        modifier = Modifier
            .padding(10.dp)
            .fillMaxWidth()
            .size(width = 250.dp, height = 180.dp)
            .clickable(
                onClick = {
                    onCardClick.invoke()
                }
            )
    ){
        Column(
            modifier = Modifier
                .padding(10.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            AsyncImage(
                model = item[it].displayIcon,
                contentDescription = null
            )
            Spacer(modifier = Modifier.height(20.dp))
            Text("${item[it].displayName}", fontFamily = ValorantFont, fontSize = 25.sp)

        }


    }
}

//@Preview
//@Composable
//fun FavouriteWeaponListScreenPreview() {
//    ValorantTodoTheme {
//        Surface {
//            FavouriteWeaponListScreen(
//                item = listOf(
//                    FavWeapon(
//                        uuid = "xhsx",
//                        displayIcon = "hygyg",
//                        displayName = "Phonix",
//                        category = "xhushx"
//                    )
//                )
//            )
//        }
//    }
//}