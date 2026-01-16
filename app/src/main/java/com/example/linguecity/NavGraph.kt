package com.example.linguecity

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.linguecity.ui.AuthViewModel
import com.example.linguecity.ui.screens.AuthScreen
import com.example.linguecity.ui.screens.ConfirmLanguageScreen
import com.example.linguecity.ui.screens.DefineProfileScreen
import com.example.linguecity.ui.screens.DestinationSelectScreen
import com.example.linguecity.ui.screens.HomeScreen
import com.example.linguecity.ui.screens.MissionsScreen

@Composable
fun NavGraph(startDestination: String, authViewModel: AuthViewModel = viewModel()) {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = startDestination) {
        composable(
            route = "auth/{isNewUser}",
            arguments = listOf(navArgument("isNewUser") { type = NavType.BoolType })
        ) { backStackEntry ->
            val isNewUser = backStackEntry.arguments?.getBoolean("isNewUser") ?: true
            AuthScreen(authViewModel = authViewModel, isNewUser = isNewUser)
        }
        composable("destination_select") {
            DestinationSelectScreen(
                onCitySelected = { cityName ->
                    authViewModel.saveCity(cityName)
                    navController.navigate("confirm_language/$cityName")
                }
            )
        }
        composable(
            route = "confirm_language/{cityName}",
            arguments = listOf(navArgument("cityName") { type = NavType.StringType })
        ) { backStackEntry ->
            val cityName = backStackEntry.arguments?.getString("cityName") ?: ""
            ConfirmLanguageScreen(
                cityName = cityName,
                onInitialize = { navController.navigate("define_profile") },
                onChangeCity = { navController.popBackStack() }
            )
        }
        composable("define_profile") {
            DefineProfileScreen(
                onInitiateDeparture = { level, goal ->
                    authViewModel.saveProfile(level, goal)
                    navController.navigate("home") {
                        popUpTo("auth") { inclusive = true }
                    }
                }
            )
        }
        composable("home") {
            HomeScreen(authViewModel = authViewModel)
        }
        composable("missions") {
            MissionsScreen()
        }
    }
}
