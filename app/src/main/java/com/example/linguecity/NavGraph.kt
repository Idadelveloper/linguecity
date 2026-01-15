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
import com.example.linguecity.ui.screens.HomeScreen
import com.example.linguecity.ui.screens.WelcomeScreen

@Composable
fun NavGraph(authViewModel: AuthViewModel = viewModel()) {
    val navController = rememberNavController()
    val uiState by authViewModel.uiState.collectAsState()

    LaunchedEffect(uiState.isAuthenticated) {
        if (uiState.isAuthenticated) {
            navController.navigate("welcome/${uiState.name}") {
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
        composable("welcome/{name}") { backStackEntry ->
            val name = backStackEntry.arguments?.getString("name") ?: ""
            WelcomeScreen(name = name)
        }
    }
}
