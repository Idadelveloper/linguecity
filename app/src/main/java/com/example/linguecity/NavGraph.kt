package com.example.linguecity

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.linguecity.ui.screens.AuthScreen
import com.example.linguecity.ui.screens.WelcomeScreen

@Composable
fun NavGraph() {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = "welcome") {
        composable("welcome") {
            WelcomeScreen(
                onSignUpClick = { navController.navigate("auth/true") },
                onLoginClick = { navController.navigate("auth/false") }
            )
        }
        composable(
            route = "auth/{isNewUser}",
            arguments = listOf(navArgument("isNewUser") { type = NavType.BoolType })
        ) { backStackEntry ->
            val isNewUser = backStackEntry.arguments?.getBoolean("isNewUser") ?: true
            AuthScreen(isNewUser = isNewUser)
        }
    }
}
