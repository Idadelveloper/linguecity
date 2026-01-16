package com.example.linguecity

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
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

@Composable
fun NavGraph(authViewModel: AuthViewModel = viewModel()) {
    val navController = rememberNavController()
    val uiState by authViewModel.uiState.collectAsState()

    LaunchedEffect(uiState.isAuthenticated) {
        if (uiState.isAuthenticated) {
            navController.navigate("destination_select") {
                popUpTo("home") { inclusive = true }
            }
        }
    }

    NavHost(navController = navController, startDestination = "home") {
        composable("home") {
            HomeScreen(
                onSignUpClick = { navController.navigate("auth/true") },
                onLoginClick = { navController.navigate("auth/false") }
            )
        }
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
                onInitiateDeparture = { /* TODO: Navigate to the main app screen */ }
            )
        }
    }
}
