package dev.nikhilkukreja.quotify

import android.net.Uri
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import dev.nikhilkukreja.quotify.screens.ExploreScreen
import dev.nikhilkukreja.quotify.screens.HomeScreen
import dev.nikhilkukreja.quotify.screens.SavedScreen

@Composable
fun AppNavGraph(
    modifier: Modifier = Modifier,
    navHostController: NavHostController,
) {
    NavHost(
        navController = navHostController,
        startDestination = DestinationsRoutes.Home.route
    ) {
        composable(
            DestinationsRoutes.Home.route
        ) {
            HomeScreen(
                modifier = modifier,
                onNavigateToExplore = { category ->
                    val encoded = Uri.encode(category)
                    navHostController.navigate("${DestinationsRoutes.ExploreCategory.route}?category=$encoded")
                }
            )
        }
//        composable(
//            "${DestinationsRoutes.Explore.route}?category={category}",
//            arguments = listOf(navArgument("category") {
//                type = NavType.StringType
//                nullable = true
//            }),
//        ) { backstackEntry ->
//
//            val category = backstackEntry.arguments?.getString("category")
//
//            ExploreScreen(
//                modifier = modifier,
//                selectedCategory = category,
//            )
//        }
        composable(DestinationsRoutes.Explore.route) {
            ExploreScreen(
                modifier = modifier,
                selectedCategory = null,
            )
        }

        composable(
            "${DestinationsRoutes.ExploreCategory.route}?category={category}",
            arguments = listOf(navArgument("category") {
                type = NavType.StringType
                nullable = true
            })
        ) { backStackEntry ->
            val category = backStackEntry.arguments?.getString("category")
            ExploreScreen(
                modifier = modifier,
                selectedCategory = category,
            )
        }

        composable(DestinationsRoutes.Saved.route) {
            SavedScreen(
                modifier = modifier
            )
        }
    }
}