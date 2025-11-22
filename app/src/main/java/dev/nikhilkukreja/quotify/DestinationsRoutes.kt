package dev.nikhilkukreja.quotify

sealed class DestinationsRoutes(val route: String) {
    data object Home : DestinationsRoutes("home")
    data object Explore : DestinationsRoutes("explore")
    data object ExploreCategory : DestinationsRoutes("explore_category")
    data object Saved : DestinationsRoutes("saved")
}

