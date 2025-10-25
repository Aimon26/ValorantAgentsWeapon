package com.aimon.app.valoranttodo.presentation.weaponDetails

import android.text.Layout
import android.util.Log.e
import android.view.Display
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons

import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Card
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.rememberTopAppBarState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.modifier.modifierLocalConsumer
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.LineHeightStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil.compose.AsyncImage
import com.aimon.app.valoranttodo.R
import com.aimon.app.valoranttodo.data.local.database.FavWeapon
import com.aimon.app.valoranttodo.model.Agent2
import com.aimon.app.valoranttodo.model.DisplayWeapon
import com.aimon.app.valoranttodo.presentation.detailsScreeen.AgentDetailsUiState
import com.aimon.app.valoranttodo.presentation.weapon.WeaponItemCard
import com.aimon.app.valoranttodo.ui.theme.ValorantFont

@Composable
fun DisplayWeaponScreen(
    viewModel: DisplayWeaponScreenViewModel,
    onBackClick: () -> Unit,
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    DisplayWeaponScreen(uiState = uiState,
        onBackClick = onBackClick,
        onFavouriteClick = {
            viewModel.showFavWeapon(it)
        }
    )
}


@Composable
fun DisplayWeaponScreen(
    uiState: DisplayWe,
    onBackClick: () -> Unit,
    onFavouriteClick:(DisplayWeapon.Data)->Unit
) {
    if (uiState.isLoading) {
        CircularProgressIndicator()
    } else if (uiState.message != null) {
        Text("${uiState.message}")
    } else {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.White)

        ) {

            show(uiState = uiState,onBackClick=onBackClick,onFavouriteClick=onFavouriteClick)
        }
    }


}


//    }
//    else{
//        Text("${uiState.message}")
//    }
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun show(
    uiState: DisplayWe,
    onBackClick: () -> Unit,
    onFavouriteClick:(DisplayWeapon.Data)->Unit
){
    CenterAlignedTopAppBar(
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer,
            titleContentColor = MaterialTheme.colorScheme.primary,
        ),
        title = {
            Text(
                "${uiState.weaponss?.data?.displayName}",
                fontFamily = ValorantFont,
                fontWeight = FontWeight.Bold,
                fontSize = 30.sp,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        },
        windowInsets = WindowInsets(0,0,0,0),
        navigationIcon = {
            IconButton(onClick = {
                onBackClick.invoke()

            }) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "Localized description"
                )
            }
        },
        actions = {
            IconButton(onClick = {
                uiState.weaponss?.data?.let {
                    onFavouriteClick(uiState.weaponss!!.data)
                }


            }) {
                Icon(
                    imageVector = Icons.Filled.Favorite,
                    contentDescription = "Localized description"
                )
            }
        },
    )
    Column(
        modifier = Modifier,
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),
            contentAlignment = Alignment.Center
        ) {
            if (!LocalView.current.isInEditMode) {
                AsyncImage(
                    model = uiState.weaponss?.data?.displayIcon,
                    contentDescription = null,
                )
            } else {
                Image(
                    painter = painterResource(R.drawable.displayicon),
                    contentDescription = null,
                )
            }
        }
        Row(
            modifier = Modifier
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            Card(
                modifier = Modifier
                    .padding(10.dp)
                    .size(180.dp, height = 100.dp)
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(15.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        "Fire Rate",
                        fontFamily = ValorantFont,
                        fontSize = 25.sp,
                        textAlign = TextAlign.Center
                    )
                }
                Box(
                    modifier = Modifier
                        .fillMaxWidth(),
                    contentAlignment = Alignment.Center
                ) {

                    Text(
                        "${uiState.weaponss?.data?.weaponStats?.fireRate}",
                        fontSize = 25.sp,
                        fontWeight = FontWeight.Bold,
                        textAlign = TextAlign.Center,
                        color = Color.Red
                    )
                }

            }
            Card(
                modifier = Modifier
                    .padding(10.dp)
                    .size(180.dp, height = 100.dp)
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(10.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        "Magazine Size",
                        fontFamily = ValorantFont,
                        fontSize = 20.sp,
                        textAlign = TextAlign.Center
                    )
                }
                Box(
                    modifier = Modifier
                        .fillMaxWidth(),
                    contentAlignment = Alignment.Center
                ) {

                    Text(
                        "${uiState.weaponss?.data?.weaponStats?.magazineSize}",
                        fontWeight = FontWeight.Bold,
                        fontSize = 25.sp,
                        textAlign = TextAlign.Center,
                        color = Color.Red
                    )
                }

            }
        }
        Row(
            modifier = Modifier
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            Card(
                modifier = Modifier
                    .padding(10.dp)
                    .size(width = 180.dp, height = 100.dp)
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(10.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        "First Bullet ACcuracy",
                        fontFamily = ValorantFont,
                        fontSize = 20.sp,
                        textAlign = TextAlign.Center
                    )
                }
                Box(
                    modifier = Modifier
                        .fillMaxWidth(),
                    contentAlignment = Alignment.Center
                ) {

                    Text(
                        "${uiState.weaponss?.data?.weaponStats?.firstBulletAccuracy}",
                        fontWeight = FontWeight.Bold,
                        fontSize = 25.sp,
                        textAlign = TextAlign.Center,
                        color = Color.Red
                    )
                }

            }
            Card(
                modifier = Modifier
                    .padding(10.dp)
                    .size(width = 180.dp, height = 100.dp)
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(10.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        "Reload Time Seconds",
                        fontFamily = ValorantFont,
                        fontSize = 20.sp,
                        textAlign = TextAlign.Center
                    )
                }
                Box(
                    modifier = Modifier
                        .fillMaxWidth(),
                    contentAlignment = Alignment.Center
                ) {

                    Text(
                        "${uiState.weaponss?.data?.weaponStats?.reloadTimeSeconds}",
                        fontWeight = FontWeight.Bold,
                        fontSize = 25.sp,
                        textAlign = TextAlign.Center,
                        color = Color.Red
                    )
                }

            }
        }
        Spacer(modifier = Modifier.height(10.dp))
        Text("All Skins", fontFamily = ValorantFont, fontSize = 20.sp)
        if(uiState.weaponss?.data?.skins!=null) {
            LazyColumn(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxSize(),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                items(uiState.weaponss!!.data.skins, key = { it.displayIcon }) { it ->
                    AsyncImage(
                        model = it.displayIcon,
                        contentDescription = null,
                        alignment = Alignment.Center

                    )


                }

            }
        }

    }

}


@Preview
@Composable
fun showPreview() {

    val dummyDisplayWeapon = DisplayWeapon(
        data = DisplayWeapon.Data(
            assetPath = "ShooterGame/Weapons/Rifles/Vandal/Vandal",
            category = "Rifle",
            defaultSkinUuid = "default-skin-uuid",
            displayIcon = "https://example.com/vandal_icon.png",
            displayName = "Vandal",
            killStreamIcon = "https://example.com/kill_icon.png",
            shopData = DisplayWeapon.Data.ShopData(
                assetPath = "ShooterGame/Content/Weapons/VandalShop",
                canBeTrashed = false,
                category = "Rifle",
                categoryText = "Rifle",
                cost = 2900,
                gridPosition = DisplayWeapon.Data.ShopData.GridPosition(
                    column = 3,
                    row = 2
                ),
                image = "https://example.com/vandal_shop_image.png",
                newImage = "https://example.com/vandal_new_image.png",
                newImage2 = "https://example.com/vandal_new_image2.png",
                shopOrderPriority = 1
            ),
            skins = listOf(
                DisplayWeapon.Data.Skin(
                    assetPath = "ShooterGame/Weapons/Skin/Vandal_Elderflame",
                    chromas = listOf(
                        DisplayWeapon.Data.Skin.Chroma(
                            assetPath = "Chroma/Elderflame_Red",
                            displayIcon = "https://example.com/chroma_icon.png",
                            displayName = "Elderflame Red",
                            fullRender = "https://example.com/full_render.png",
                            streamedVideo = "https://example.com/chroma_video.mp4",
                            swatch = "https://example.com/swatch.png",
                            uuid = "chroma-uuid-1"
                        )
                    ),
                    contentTierUuid = "tier-uuid-legendary",
                    displayIcon = "https://example.com/vandal_skin_icon.png",
                    displayName = "Elderflame Vandal",
                    levels = listOf(
                        DisplayWeapon.Data.Skin.Level(
                            assetPath = "Level1",
                            displayIcon = "https://example.com/level1_icon.png",
                            displayName = "Level 1",
                            levelItem = "VFX Upgrade",
                            streamedVideo = "https://example.com/level1_video.mp4",
                            uuid = "level-uuid-1"
                        )
                    ),
                    themeUuid = "theme-uuid-1",
                    uuid = "skin-uuid-1",
                    wallpaper = "https://example.com/vandal_wallpaper.png"
                )
            ),
            uuid = "weapon-uuid-vandal",
            weaponStats = DisplayWeapon.Data.WeaponStats(
                adsStats = DisplayWeapon.Data.WeaponStats.AdsStats(
                    burstCount = 1,
                    fireRate = 9.9,
                    firstBulletAccuracy = 0.25,
                    runSpeedMultiplier = 0.76,
                    zoomMultiplier = 1.25
                ),
                airBurstStats = "none",
                altFireType = "ADS",
                altShotgunStats = "none",
                damageRanges = listOf(
                    DisplayWeapon.Data.WeaponStats.DamageRange(
                        bodyDamage = 40,
                        headDamage = 160.0,
                        legDamage = 33.6,
                        rangeEndMeters = 50,
                        rangeStartMeters = 0
                    )
                ),
                equipTimeSeconds = 1.0,
                feature = "Automatic Rifle",
                fireMode = "Full-Auto",
                fireRate = 9.0,
                firstBulletAccuracy = 0.25,
                magazineSize = 25,
                reloadTimeSeconds = 2.0,
                runSpeedMultiplier = 0.76,
                shotgunPelletCount = 1,
                wallPenetration = "High"
            )
        ),
        status = 200
    )

    DisplayWeaponScreen(
        uiState = DisplayWe(weaponss = dummyDisplayWeapon, isLoading = false),
        onBackClick = {},
        onFavouriteClick = {})
}