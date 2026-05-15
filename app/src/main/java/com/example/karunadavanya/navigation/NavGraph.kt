package com.example.karunadavanya.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.karunadavanya.ui.*

@Composable
fun NavGraph(navController: NavHostController) {

    NavHost(
        navController = navController,
        startDestination = "login"
    ) {

        composable("login") {
            LoginScreen(navController)
        }

        composable("register") {
            RegisterScreen(navController)
        }

        composable("forgot") {
            ForgotPasswordScreen(navController)
        }

        composable("verify/{email}") { backStackEntry ->
            val email = backStackEntry.arguments?.getString("email") ?: ""
            VerifyCodeScreen(navController, email)
        }

        composable("reset/{email}") { backStackEntry ->
            val email = backStackEntry.arguments?.getString("email") ?: ""
            ResetPasswordScreen(navController, email)
        }

        composable("home") {
            HomeScreen(navController)
        }

        composable("wiki") {
            WildlifeScreen(navController)
        }

        composable("alerts") {
            AlertScreen(navController)
        }

        composable("report") {
            ReportScreen(navController)
        }

        composable("guide") {
            SafetyGuideScreen(navController)
        }

        composable("sounds") {
            SoundScreen(navController)
        }
    }
}