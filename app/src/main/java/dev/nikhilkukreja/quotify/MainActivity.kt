package dev.nikhilkukreja.quotify

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Explore
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import dev.nikhilkukreja.quotify.ui.theme.QuotesAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val navHostController = rememberNavController()

            val navItemList = listOf(
                NavItem("Home", DestinationsRoutes.Home.route, Icons.Default.Home),
                NavItem("Explore", DestinationsRoutes.Explore.route, Icons.Default.Explore),
                NavItem("Saved", DestinationsRoutes.Saved.route, Icons.Default.Favorite),
            )

            val navBackStackEntry by navHostController.currentBackStackEntryAsState()
            val currentRoute = navBackStackEntry?.destination?.route
            val baseRoute = currentRoute?.substringBefore("?")

            val selectedIndex = navItemList.indexOfFirst { navItem ->
                baseRoute == navItem.route ||
                        (baseRoute == DestinationsRoutes.ExploreCategory.route && navItem.route == DestinationsRoutes.Explore.route)
            }.coerceAtLeast(0)

            QuotesAppTheme {
                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    bottomBar = {
                        NavigationBar {
                            navItemList.forEachIndexed { index, navItem ->
                                NavigationBarItem(
                                    selected = selectedIndex == index,
                                    onClick = {
                                        Log.d("MainActivity", "onClick: ${navItem.route}")
                                        navHostController.navigate(navItem.route) {
                                            launchSingleTop = true
                                            restoreState = true
                                            popUpTo(navHostController.graph.findStartDestination().id) {
                                                saveState = true
                                                inclusive = true
                                            }
                                        }
                                    },
                                    icon = { Icon(navItem.icon, contentDescription = navItem.label) },
                                    label = { Text(navItem.label) }
                                )
                            }
                        }
                    }
                ) { innerPadding ->
                    AppNavGraph(
                        modifier = Modifier.padding(innerPadding),
                        navHostController = navHostController
                    )

                }
            }
        }
    }
}

