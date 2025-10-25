package com.aimon.app.valoranttodo.model

enum class Favourite(
    val route:String,
    val title: String,
    val index:Int
){
    FavouriteAgents(
        route="FavCharacter",
        title = "Character",
        index= 0
    ),
     FavouriteWeapon(
         route = "FavWeapon",
         title = "Weapon",
         index= 1
     )
}