package com.aimon.app.valoranttodo.ui
import AgentListScreen
import CombineFavouriteListScreen
import android.util.Log
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.NavDestination
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.aimon.app.valoranttodo.data.local.database.Valorant
import com.aimon.app.valoranttodo.model.AgentResponse
import com.aimon.app.valoranttodo.model.BottomBarScreen
import com.aimon.app.valoranttodo.presentation.detailsScreeen.DetailsScreen
import com.aimon.app.valoranttodo.presentation.favourite.FavouriteListScreen
import com.aimon.app.valoranttodo.presentation.weapon.WeaponListScreen
import com.aimon.app.valoranttodo.presentation.weaponDetails.DisplayWeaponScreen

@Composable
fun MainScreen() {
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = navBackStackEntry?.destination
    Scaffold(
        bottomBar = {
            if(currentDestination?.route== BottomBarScreen.Character.route||currentDestination?.route== BottomBarScreen.Weapon.route||currentDestination?.route== BottomBarScreen.Favourite.route){
                BottomBar(navController= navController)
            }

        }
    ) {it
        BottomNavGraph(
            modifier= Modifier.padding(it),
            navController=navController
        )
    }
}
@Composable
fun BottomBar(navController: NavHostController) {
    val screens = listOf(
        BottomBarScreen.Character,
        BottomBarScreen.Favourite,
        BottomBarScreen.Weapon
    )
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = navBackStackEntry?.destination
    NavigationBar {
        screens.forEach { screen ->
            AddItem(
                screen=screen,
                currentDestination =currentDestination,
                navController=navController)
        }
    }
}

@Composable
fun RowScope.AddItem(
        screen: BottomBarScreen,
        currentDestination: NavDestination?,
        navController: NavController
){
    val backStack = navController.currentBackStackEntryAsState()
   NavigationBarItem(
       label={
           Text(screen.title)
       },
       icon ={
            Icon(
                painter = painterResource( screen.icon),
                contentDescription = screen.title
            )
       },
       selected = currentDestination?.hierarchy?.any {
           it.route==screen.route
       }==true,
       onClick = {
           if (currentDestination?.route != screen.route) {
               navController.navigate(screen.route) {
                   popUpTo(navController.graph.startDestinationId) {
                       saveState = true
                   }
                   launchSingleTop = true
                   restoreState = true
               }
           }
       }
   )
}

@Composable
fun BottomNavGraph(
    modifier: Modifier,
    navController: NavHostController,
){
    NavHost(
        modifier = modifier,
        navController=navController,
        startDestination= BottomBarScreen.Character.route
    ){
       composable(route= BottomBarScreen.Character.route){
           AgentListScreen(navController)
       }
        composable(route= BottomBarScreen.Favourite.route){
            CombineFavouriteListScreen(navController)

        }
        composable(route=BottomBarScreen.Weapon.route){
            WeaponListScreen(navController)
        }

        composable(
            route ="DetailsScreen/{id}",
            arguments = listOf(
                navArgument(name = "id"){
                    type= NavType.StringType
                },
            )

        ){backstackEntry->
            DetailsScreen(
                viewModel= hiltViewModel(backstackEntry),
                onBackClick = {
                    navController.popBackStack()
                },
                navController = navController
            )
        }
        composable(
            route = "DisplayWeaponScreen/{id}",
            arguments = listOf(
                navArgument(name = "id") {
                    type = NavType.StringType
                }
            )
        ) { backStackEntry ->
            DisplayWeaponScreen(
                viewModel = hiltViewModel(backStackEntry),
                onBackClick = {
                    navController.popBackStack()
                }

            )

        }
    }

}








