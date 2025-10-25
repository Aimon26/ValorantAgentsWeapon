package com.aimon.app.valoranttodo.presentation.weapon

import android.database.sqlite.SQLiteBindOrColumnIndexOutOfRangeException
import android.graphics.Color
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Favorite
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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.LineHeightStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.aimon.app.valoranttodo.R
import com.aimon.app.valoranttodo.model.Agent2
import com.aimon.app.valoranttodo.model.Weapon
import com.aimon.app.valoranttodo.model.Weapons
import com.aimon.app.valoranttodo.presentation.agents.AgentListViewModel
import com.aimon.app.valoranttodo.presentation.detailsScreeen.AgentDetailsUiState
import com.aimon.app.valoranttodo.presentation.detailsScreeen.CenterAlignedTopAppBarExample
import com.aimon.app.valoranttodo.ui.theme.ValorantFont

@Composable
fun WeaponListScreen(
    navController: NavController,
    viewModel: WeaponListScreenViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    WeaponListScreen(
        uiState=uiState,
        onWeaponClick = {
            navController.navigate("DisplayWeaponScreen/${it.uuid}")
        }
    )

}

@Composable
fun WeaponListScreen(
    uiState: WeaponUiState,
    onWeaponClick : (Weapons.Data) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(androidx.compose.ui.graphics.Color.White)

    ) {
        CenterAlignedTopAppBarExample1()
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(5.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            if(uiState.isLoading){
                CircularProgressIndicator()
            }
            else if(uiState.message!=null) {
                Box(
                    contentAlignment = Alignment.Center
                ){
                    Text("${uiState.message}")

                }
            }
            else{
                LazyColumn(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxSize()
                ) {
                    items(uiState.weapons, key = {it.uuid}){
                        WeaponItemCard(
                            modifier = Modifier
                                .padding(
                                    bottom = 8.dp
                                ),
                            weapon = it,
                            onWeaponClick = {
                                onWeaponClick.invoke(it)
                            }
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun WeaponItemCard(
    modifier: Modifier = Modifier,
    weapon: Weapon,
    onWeaponClick: () -> Unit
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .background(androidx.compose.ui.graphics.Color.Red)
            .padding(5.dp)
            .clickable(onClick = {
                onWeaponClick.invoke()
            })
    ) {
        Row(
            modifier = Modifier
                .height(60.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            if (!LocalView.current.isInEditMode){
                AsyncImage(
                    model = weapon.displayIcon,
                    contentDescription = null,
                    modifier = Modifier.weight(1f)
                )
            }else{
                Image(
                    painter = painterResource(R.drawable.displayicon),
                    contentDescription = null,
                    modifier = Modifier.weight(1f)
                )
            }

            Text(
                weapon.displayName,
                fontFamily = ValorantFont,
                textAlign = TextAlign.Center,
                fontWeight = FontWeight.Bold,
                fontSize = 20.sp,
                modifier = Modifier.weight(1f)
            )

        }
    }
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CenterAlignedTopAppBarExample1() {
    CenterAlignedTopAppBar(
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer,
            titleContentColor = MaterialTheme.colorScheme.primary,
        ),
        windowInsets = WindowInsets(0,0,0,0),
        title = {
            Text(
                "Weapon List",
                fontFamily = ValorantFont,
                fontWeight = FontWeight.Bold,
                fontSize = 35.sp,
                color = androidx.compose.ui.graphics.Color.Red,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        })
}


@Preview
    @Composable
    fun WeaponsPreview() {

        val previewWeapons = Weapons(
            data = listOf(
                Weapons.Data(
                    assetPath = "ShooterGame/Content/Weapons/AssaultRifles/Vandal/Vandal",
                    category = "EEquippableCategory::Rifle",
                    defaultSkinUuid = "uuid-default-skin",
                    displayIcon = "https://example.com/vandal_icon.png",
                    displayName = "Vandal",
                    killStreamIcon = "https://example.com/vandal_kill.png",
                    shopData = Weapons.Data.ShopData(
                        assetPath = "ShooterGame/Content/Weapons/AssaultRifles/Vandal/ShopData",
                        canBeTrashed = true,
                        category = "Weapon",
                        categoryText = "Rifle",
                        cost = 2900,
                        gridPosition = Weapons.Data.ShopData.GridPosition(
                            column = 2,
                            row = 1
                        ),
                        image = "",
                        newImage = "https://example.com/vandal_shop.png",
                        newImage2 = "",
                        shopOrderPriority = 1
                    ),
                    skins = listOf(
                        Weapons.Data.Skin(
                            assetPath = "ShooterGame/Content/Weapons/AssaultRifles/Vandal/Skins/Vandal_Skin",
                            chromas = listOf(
                                Weapons.Data.Skin.Chroma(
                                    assetPath = "ShooterGame/Content/Weapons/AssaultRifles/Vandal/Skins/Chroma1",
                                    displayIcon = "https://example.com/chroma_icon.png",
                                    displayName = "Vandal Red",
                                    fullRender = "https://example.com/vandal_full.png",
                                    streamedVideo = "",
                                    swatch = "https://example.com/swatch.png",
                                    uuid = "uuid-chroma"
                                )
                            ),
                            contentTierUuid = "uuid-tier",
                            displayIcon = "https://example.com/vandal_skin_icon.png",
                            displayName = "Vandal Prime",
                            levels = listOf(
                                Weapons.Data.Skin.Level(
                                    assetPath = "ShooterGame/Content/Weapons/AssaultRifles/Vandal/Skins/Level1",
                                    displayIcon = "https://example.com/level_icon.png",
                                    displayName = "Prime Level 1",
                                    levelItem = "Upgrade Level 1",
                                    streamedVideo = "",
                                    uuid = "uuid-level"
                                )
                            ),
                            themeUuid = "uuid-theme",
                            uuid = "uuid-skin",
                            wallpaper = "https://example.com/wallpaper.png"
                        )
                    ),
                    uuid = "uuid-weapon",
                    weaponStats = Weapons.Data.WeaponStats(
                        adsStats = Weapons.Data.WeaponStats.AdsStats(
                            burstCount = 1,
                            fireRate = 9.75,
                            firstBulletAccuracy = 0.8,
                            runSpeedMultiplier = 0.76,
                            zoomMultiplier = 1.25
                        ),
                        airBurstStats = Weapons.Data.WeaponStats.AirBurstStats(
                            burstDistance = 0.0,
                            shotgunPelletCount = 0
                        ),
                        altFireType = "ADS",
                        altShotgunStats = Weapons.Data.WeaponStats.AltShotgunStats(
                            burstRate = 1.0,
                            shotgunPelletCount = 0
                        ),
                        damageRanges = listOf(
                            Weapons.Data.WeaponStats.DamageRange(
                                bodyDamage = 40,
                                headDamage = 160.0,
                                legDamage = 34.0,
                                rangeEndMeters = 50,
                                rangeStartMeters = 0
                            )
                        ),
                        equipTimeSeconds = 1.0,
                        feature = "Fully Automatic",
                        fireMode = "Auto",
                        fireRate = 9.75,
                        firstBulletAccuracy = 0.8,
                        magazineSize = 25,
                        reloadTimeSeconds = 2.5,
                        runSpeedMultiplier = 0.76,
                        shotgunPelletCount = 0,
                        wallPenetration = "High"
                    )
                ),
                Weapons.Data(
                    assetPath = "ShooterGame/Content/Weapons/AssaultRifles/Vandal/Vandal",
                    category = "EEquippableCategory::Rifle",
                    defaultSkinUuid = "uuid-default-skin",
                    displayIcon = "https://example.com/vandal_icon.png",
                    displayName = "Vandal",
                    killStreamIcon = "https://example.com/vandal_kill.png",
                    shopData = Weapons.Data.ShopData(
                        assetPath = "ShooterGame/Content/Weapons/AssaultRifles/Vandal/ShopData",
                        canBeTrashed = true,
                        category = "Weapon",
                        categoryText = "Rifle",
                        cost = 2900,
                        gridPosition = Weapons.Data.ShopData.GridPosition(
                            column = 2,
                            row = 1
                        ),
                        image = "",
                        newImage = "https://example.com/vandal_shop.png",
                        newImage2 = "",
                        shopOrderPriority = 1
                    ),
                    skins = listOf(
                        Weapons.Data.Skin(
                            assetPath = "ShooterGame/Content/Weapons/AssaultRifles/Vandal/Skins/Vandal_Skin",
                            chromas = listOf(
                                Weapons.Data.Skin.Chroma(
                                    assetPath = "ShooterGame/Content/Weapons/AssaultRifles/Vandal/Skins/Chroma1",
                                    displayIcon = "https://example.com/chroma_icon.png",
                                    displayName = "Vandal Red",
                                    fullRender = "https://example.com/vandal_full.png",
                                    streamedVideo = "",
                                    swatch = "https://example.com/swatch.png",
                                    uuid = "uuid-chroma"
                                )
                            ),
                            contentTierUuid = "uuid-tier",
                            displayIcon = "https://example.com/vandal_skin_icon.png",
                            displayName = "Vandal Prime",
                            levels = listOf(
                                Weapons.Data.Skin.Level(
                                    assetPath = "ShooterGame/Content/Weapons/AssaultRifles/Vandal/Skins/Level1",
                                    displayIcon = "https://example.com/level_icon.png",
                                    displayName = "Prime Level 1",
                                    levelItem = "Upgrade Level 1",
                                    streamedVideo = "",
                                    uuid = "uuid-level"
                                )
                            ),
                            themeUuid = "uuid-theme",
                            uuid = "uuid-skin",
                            wallpaper = "https://example.com/wallpaper.png"
                        )
                    ),
                    uuid = "uuid-weapon",
                    weaponStats = Weapons.Data.WeaponStats(
                        adsStats = Weapons.Data.WeaponStats.AdsStats(
                            burstCount = 1,
                            fireRate = 9.75,
                            firstBulletAccuracy = 0.8,
                            runSpeedMultiplier = 0.76,
                            zoomMultiplier = 1.25
                        ),
                        airBurstStats = Weapons.Data.WeaponStats.AirBurstStats(
                            burstDistance = 0.0,
                            shotgunPelletCount = 0
                        ),
                        altFireType = "ADS",
                        altShotgunStats = Weapons.Data.WeaponStats.AltShotgunStats(
                            burstRate = 1.0,
                            shotgunPelletCount = 0
                        ),
                        damageRanges = listOf(
                            Weapons.Data.WeaponStats.DamageRange(
                                bodyDamage = 40,
                                headDamage = 160.0,
                                legDamage = 34.0,
                                rangeEndMeters = 50,
                                rangeStartMeters = 0
                            )
                        ),
                        equipTimeSeconds = 1.0,
                        feature = "Fully Automatic",
                        fireMode = "Auto",
                        fireRate = 9.75,
                        firstBulletAccuracy = 0.8,
                        magazineSize = 25,
                        reloadTimeSeconds = 2.5,
                        runSpeedMultiplier = 0.76,
                        shotgunPelletCount = 0,
                        wallPenetration = "High"
                    )
                ),
                Weapons.Data(
                    assetPath = "ShooterGame/Content/Weapons/AssaultRifles/Vandal/Vandal",
                    category = "EEquippableCategory::Rifle",
                    defaultSkinUuid = "uuid-default-skin",
                    displayIcon = "https://example.com/vandal_icon.png",
                    displayName = "Vandal",
                    killStreamIcon = "https://example.com/vandal_kill.png",
                    shopData = Weapons.Data.ShopData(
                        assetPath = "ShooterGame/Content/Weapons/AssaultRifles/Vandal/ShopData",
                        canBeTrashed = true,
                        category = "Weapon",
                        categoryText = "Rifle",
                        cost = 2900,
                        gridPosition = Weapons.Data.ShopData.GridPosition(
                            column = 2,
                            row = 1
                        ),
                        image = "",
                        newImage = "https://example.com/vandal_shop.png",
                        newImage2 = "",
                        shopOrderPriority = 1
                    ),
                    skins = listOf(
                        Weapons.Data.Skin(
                            assetPath = "ShooterGame/Content/Weapons/AssaultRifles/Vandal/Skins/Vandal_Skin",
                            chromas = listOf(
                                Weapons.Data.Skin.Chroma(
                                    assetPath = "ShooterGame/Content/Weapons/AssaultRifles/Vandal/Skins/Chroma1",
                                    displayIcon = "https://example.com/chroma_icon.png",
                                    displayName = "Vandal Red",
                                    fullRender = "https://example.com/vandal_full.png",
                                    streamedVideo = "",
                                    swatch = "https://example.com/swatch.png",
                                    uuid = "uuid-chroma"
                                )
                            ),
                            contentTierUuid = "uuid-tier",
                            displayIcon = "https://example.com/vandal_skin_icon.png",
                            displayName = "Vandal Prime",
                            levels = listOf(
                                Weapons.Data.Skin.Level(
                                    assetPath = "ShooterGame/Content/Weapons/AssaultRifles/Vandal/Skins/Level1",
                                    displayIcon = "https://example.com/level_icon.png",
                                    displayName = "Prime Level 1",
                                    levelItem = "Upgrade Level 1",
                                    streamedVideo = "",
                                    uuid = "uuid-level"
                                )
                            ),
                            themeUuid = "uuid-theme",
                            uuid = "uuid-skin",
                            wallpaper = "https://example.com/wallpaper.png"
                        )
                    ),
                    uuid = "uuid-weapon",
                    weaponStats = Weapons.Data.WeaponStats(
                        adsStats = Weapons.Data.WeaponStats.AdsStats(
                            burstCount = 1,
                            fireRate = 9.75,
                            firstBulletAccuracy = 0.8,
                            runSpeedMultiplier = 0.76,
                            zoomMultiplier = 1.25
                        ),
                        airBurstStats = Weapons.Data.WeaponStats.AirBurstStats(
                            burstDistance = 0.0,
                            shotgunPelletCount = 0
                        ),
                        altFireType = "ADS",
                        altShotgunStats = Weapons.Data.WeaponStats.AltShotgunStats(
                            burstRate = 1.0,
                            shotgunPelletCount = 0
                        ),
                        damageRanges = listOf(
                            Weapons.Data.WeaponStats.DamageRange(
                                bodyDamage = 40,
                                headDamage = 160.0,
                                legDamage = 34.0,
                                rangeEndMeters = 50,
                                rangeStartMeters = 0
                            )
                        ),
                        equipTimeSeconds = 1.0,
                        feature = "Fully Automatic",
                        fireMode = "Auto",
                        fireRate = 9.75,
                        firstBulletAccuracy = 0.8,
                        magazineSize = 25,
                        reloadTimeSeconds = 2.5,
                        runSpeedMultiplier = 0.76,
                        shotgunPelletCount = 0,
                        wallPenetration = "High"
                    )
                ),
                Weapons.Data(
                    assetPath = "ShooterGame/Content/Weapons/AssaultRifles/Vandal/Vandal",
                    category = "EEquippableCategory::Rifle",
                    defaultSkinUuid = "uuid-default-skin",
                    displayIcon = "https://example.com/vandal_icon.png",
                    displayName = "Vandal",
                    killStreamIcon = "https://example.com/vandal_kill.png",
                    shopData = Weapons.Data.ShopData(
                        assetPath = "ShooterGame/Content/Weapons/AssaultRifles/Vandal/ShopData",
                        canBeTrashed = true,
                        category = "Weapon",
                        categoryText = "Rifle",
                        cost = 2900,
                        gridPosition = Weapons.Data.ShopData.GridPosition(
                            column = 2,
                            row = 1
                        ),
                        image = "",
                        newImage = "https://example.com/vandal_shop.png",
                        newImage2 = "",
                        shopOrderPriority = 1
                    ),
                    skins = listOf(
                        Weapons.Data.Skin(
                            assetPath = "ShooterGame/Content/Weapons/AssaultRifles/Vandal/Skins/Vandal_Skin",
                            chromas = listOf(
                                Weapons.Data.Skin.Chroma(
                                    assetPath = "ShooterGame/Content/Weapons/AssaultRifles/Vandal/Skins/Chroma1",
                                    displayIcon = "https://example.com/chroma_icon.png",
                                    displayName = "Vandal Red",
                                    fullRender = "https://example.com/vandal_full.png",
                                    streamedVideo = "",
                                    swatch = "https://example.com/swatch.png",
                                    uuid = "uuid-chroma"
                                )
                            ),
                            contentTierUuid = "uuid-tier",
                            displayIcon = "https://example.com/vandal_skin_icon.png",
                            displayName = "Vandal Prime",
                            levels = listOf(
                                Weapons.Data.Skin.Level(
                                    assetPath = "ShooterGame/Content/Weapons/AssaultRifles/Vandal/Skins/Level1",
                                    displayIcon = "https://example.com/level_icon.png",
                                    displayName = "Prime Level 1",
                                    levelItem = "Upgrade Level 1",
                                    streamedVideo = "",
                                    uuid = "uuid-level"
                                )
                            ),
                            themeUuid = "uuid-theme",
                            uuid = "uuid-skin",
                            wallpaper = "https://example.com/wallpaper.png"
                        )
                    ),
                    uuid = "uuid-weapon",
                    weaponStats = Weapons.Data.WeaponStats(
                        adsStats = Weapons.Data.WeaponStats.AdsStats(
                            burstCount = 1,
                            fireRate = 9.75,
                            firstBulletAccuracy = 0.8,
                            runSpeedMultiplier = 0.76,
                            zoomMultiplier = 1.25
                        ),
                        airBurstStats = Weapons.Data.WeaponStats.AirBurstStats(
                            burstDistance = 0.0,
                            shotgunPelletCount = 0
                        ),
                        altFireType = "ADS",
                        altShotgunStats = Weapons.Data.WeaponStats.AltShotgunStats(
                            burstRate = 1.0,
                            shotgunPelletCount = 0
                        ),
                        damageRanges = listOf(
                            Weapons.Data.WeaponStats.DamageRange(
                                bodyDamage = 40,
                                headDamage = 160.0,
                                legDamage = 34.0,
                                rangeEndMeters = 50,
                                rangeStartMeters = 0
                            )
                        ),
                        equipTimeSeconds = 1.0,
                        feature = "Fully Automatic",
                        fireMode = "Auto",
                        fireRate = 9.75,
                        firstBulletAccuracy = 0.8,
                        magazineSize = 25,
                        reloadTimeSeconds = 2.5,
                        runSpeedMultiplier = 0.76,
                        shotgunPelletCount = 0,
                        wallPenetration = "High"
                    )
                )
            ),
            status = 200
        )
        WeaponListScreen(uiState = WeaponUiState(weapons = previewWeapons.data.toMutableList(), isLoading = false), onWeaponClick = {

        })
    }

