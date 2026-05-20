package com.jmts.geomaps.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.jmts.geomaps.ui.screens.HomeScreen
import com.jmts.geomaps.ui.screens.LocationScreen
import com.jmts.geomaps.ui.screens.MapScreen

sealed class Screen(val route: String) {
    object Home : Screen("home")
    object Map : Screen("map")
    object Location : Screen("location")
}

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = Screen.Home.route) {
        composable(Screen.Home.route) { HomeScreen(navController) }
        composable(Screen.Map.route) { MapScreen(navController) }
        composable(Screen.Location.route) { LocationScreen(navController) }
    }
}