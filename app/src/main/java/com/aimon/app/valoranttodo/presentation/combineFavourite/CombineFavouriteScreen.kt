import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.PrimaryTabRow
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.aimon.app.valoranttodo.model.BottomBarScreen
import com.aimon.app.valoranttodo.model.Favourite
import com.aimon.app.valoranttodo.presentation.detailsScreeen.DetailsScreen
import com.aimon.app.valoranttodo.presentation.favourite.FavouriteListScreen
import com.aimon.app.valoranttodo.presentation.favouriteWeapon.FavouriteWeaponListScreen
import com.aimon.app.valoranttodo.presentation.weaponDetails.DisplayWeaponScreen
import com.aimon.app.valoranttodo.ui.theme.ValorantTodoTheme

@Composable
fun CombineFavouriteListScreen(
    navController: NavHostController,
    modifier: Modifier = Modifier
) {
    val navController = rememberNavController()
    val startDestination = Favourite.FavouriteAgents
    var selectedDestination by rememberSaveable { mutableIntStateOf(startDestination.index) }
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = navBackStackEntry?.destination
    Column(
        modifier = Modifier
            .padding(10.dp)
    ) {
        if (currentDestination?.route == Favourite.FavouriteAgents.route || currentDestination?.route == Favourite.FavouriteWeapon.route) {
            PrimaryTabRow(
                selectedTabIndex = selectedDestination,
            ) {
                Favourite.entries.forEachIndexed { index, destination ->
                    Tab(
                        selected = selectedDestination == index,
                        onClick = {
                            navController.navigate(route = destination.route)
                            selectedDestination = index
                        },
                        text = {
                            Text(
                                text = destination.title,
                                maxLines = 2,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    )
                }
            }
        }

            NavHost(
                modifier = Modifier.weight(1f).fillMaxSize(),
                navController = navController,
                startDestination = Favourite.FavouriteAgents.route
            ) {
                composable(route = Favourite.FavouriteAgents.route) {
                    FavouriteListScreen(navController)

                }
                composable(route = Favourite.FavouriteWeapon.route) {
                    FavouriteWeaponListScreen(navController)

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
                composable(
                    route = "DetailsScreen/{id}",
                    arguments = listOf(
                        navArgument(name = "id") {
                            type = NavType.StringType
                        },
                    )

                ) { backstackEntry ->
                    DetailsScreen(
                        viewModel = hiltViewModel(backstackEntry),
                        onBackClick = {
                            navController.popBackStack()
                        },
                        navController = navController
                    )
                }
            }
        }
    }

