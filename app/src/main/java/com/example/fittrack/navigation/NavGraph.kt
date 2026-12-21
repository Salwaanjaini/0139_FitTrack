package com.example.fittrack.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.fittrack.ui.screens.SplashScreen
import com.example.fittrack.ui.screens.auth.LoginScreen
import com.example.fittrack.ui.screens.auth.RegisterScreen
import com.example.fittrack.ui.screens.home.HomeScreen

object FitTrackRoute {
    const val SPLASH = "splash"
    const val LOGIN = "login"
    const val REGISTER = "register"
    const val HOME = "home"
}

@Composable
fun FitTrackNavGraph() {
    val navController = rememberNavController()
    val context = LocalContext.current

    NavHost(
        navController = navController,
        startDestination = FitTrackRoute.SPLASH
    ) {
        composable(FitTrackRoute.SPLASH) {
            SplashScreen(
                onTimeout = {
                    val preferences = context.getSharedPreferences(
                        "fittrack_session",
                        android.content.Context.MODE_PRIVATE
                    )

                    val token = preferences.getString(
                        "access_token",
                        null
                    )

                    val destination = if (token.isNullOrBlank()) {
                        FitTrackRoute.LOGIN
                    } else {
                        FitTrackRoute.HOME
                    }

                    navController.navigate(destination) {
                        popUpTo(FitTrackRoute.SPLASH) {
                            inclusive = true
                        }
                        launchSingleTop = true
                    }
                }
            )
        }

        composable(FitTrackRoute.LOGIN) {
            LoginScreen(
                onNavigateRegister = {
                    navController.navigate(FitTrackRoute.REGISTER)
                },
                onLoginSuccess = {
                    navController.navigate(FitTrackRoute.HOME) {
                        popUpTo(FitTrackRoute.LOGIN) {
                            inclusive = true
                        }
                        launchSingleTop = true
                    }
                }
            )
        }

        composable(FitTrackRoute.REGISTER) {
            RegisterScreen(
                onNavigateLogin = {
                    navController.popBackStack()
                },
                onRegisterSuccess = {
                    navController.navigate(FitTrackRoute.HOME) {
                        popUpTo(FitTrackRoute.REGISTER) {
                            inclusive = true
                        }
                        launchSingleTop = true
                    }
                }
            )
        }

        composable(FitTrackRoute.HOME) {
            HomeScreen()
        }
    }
}
