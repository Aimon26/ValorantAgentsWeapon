package com.aimon.app.valoranttodo.model
import com.aimon.app.valoranttodo.R

sealed class BottomBarScreen(
    val route:String,
    val title: String,
    val icon: Int
){
    object Character: BottomBarScreen(
        route="character",
        title = "Character",
        icon= R.drawable.outline_face_24
    )
    object Favourite: BottomBarScreen(
        route="favourite",
        title = "Favourite",
        icon= R.drawable.outline_favorite_24
    )
    object Weapon: BottomBarScreen(
        route = "weapon",
        title = "Weapon",
        icon= R.drawable.outline_swords_24
    )
}
