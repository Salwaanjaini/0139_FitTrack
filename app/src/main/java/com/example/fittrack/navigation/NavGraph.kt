
package com.example.fittrack.navigation

import androidx.activity.ComponentActivity
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

// SCREENS
import com.example.fittrack.ui.screens.SplashScreen
import com.example.fittrack.ui.screens.activity.ActivityListScreen
import com.example.fittrack.ui.screens.admin.CategoryManagementScreen
import com.example.fittrack.ui.screens.admin.SportsManagementScreen
import com.example.fittrack.ui.screens.admin.UserManagementScreen
import com.example.fittrack.ui.screens.auth.LoginScreen
import com.example.fittrack.ui.screens.auth.RegisterScreen
import com.example.fittrack.ui.screens.home.HomeScreen
import com.example.fittrack.ui.screens.home.AdminHomeScreen
import com.example.fittrack.ui.screens.profile.ProfileScreen
import com.example.fittrack.ui.screens.schedule.ScheduleScreen
import com.example.fittrack.ui.screens.target.TargetScreen
import com.example.fittrack.ui.screens.statistics.StatisticsScreen
import com.example.fittrack.ui.screens.history.HistoryScreen

// VIEWMODELS
import com.example.fittrack.viewmodel.ActivityViewModel
import com.example.fittrack.viewmodel.AuthViewModel
import com.example.fittrack.viewmodel.ProfileViewModel
import com.example.fittrack.viewmodel.ScheduleViewModel
import com.example.fittrack.viewmodel.TargetViewModel
import com.example.fittrack.viewmodel.StatisticsViewModel
import com.example.fittrack.viewmodel.AdminMasterViewModel
import com.example.fittrack.viewmodel.HistoryViewModel
import com.example.fittrack.viewmodel.SessionStatus

// ==========================================
// FITTRACK ROUTES
// ==========================================

object FitTrackRoute {

    const val SPLASH = "splash"
    const val LOGIN = "login"
    const val REGISTER = "register"
    const val SESSION_ERROR = "session_error"

    const val ADMIN_HOME = "admin_home"
    const val USER_HOME = "user_home"

    const val ACTIVITIES = "activities"
    const val SCHEDULES = "schedules"
    const val TARGETS = "targets"
    const val STATISTICS = "statistics"
    const val PROFILE = "profile"
    const val HISTORY = "history"

    const val USERS_MANAGEMENT = "users_management"
    const val CATEGORIES_MANAGEMENT = "categories_management"
    const val SPORTS_MANAGEMENT = "sports_management"
}

// ==========================================
// DASHBOARD ROUTE BASED ON ROLE
// ==========================================

private fun getDashboardRoute(role: String?): String {
    return when (role?.trim()?.lowercase()) {
        "admin" -> FitTrackRoute.ADMIN_HOME
        "user" -> FitTrackRoute.USER_HOME
        else -> FitTrackRoute.LOGIN
    }
}

// ==========================================
// NAVIGATION GRAPH
// ==========================================

@Composable
fun FitTrackNavGraph() {

    val navController = rememberNavController()

    val activity = LocalContext.current as? ComponentActivity
        ?: return

    // ======================================
    // SHARED VIEWMODELS
    // ======================================

    val authViewModel: AuthViewModel = viewModel(
        viewModelStoreOwner = activity
    )

    val activityViewModel: ActivityViewModel = viewModel(
        viewModelStoreOwner = activity
    )

    val scheduleViewModel: ScheduleViewModel = viewModel(
        viewModelStoreOwner = activity
    )

    val targetViewModel: TargetViewModel = viewModel(
        viewModelStoreOwner = activity
    )

    val statisticsViewModel: StatisticsViewModel = viewModel(
        viewModelStoreOwner = activity
    )

    val profileViewModel: ProfileViewModel = viewModel(
        viewModelStoreOwner = activity
    )

    val adminMasterViewModel: AdminMasterViewModel = viewModel(
        viewModelStoreOwner = activity
    )

    val historyViewModel: HistoryViewModel = viewModel(
        viewModelStoreOwner = activity
    )

    // ======================================
    // NAV HOST
    // ======================================

    NavHost(
        navController = navController,
        startDestination = FitTrackRoute.SPLASH
    ) {

        // ==================================
        // HISTORY
        // ==================================

        composable(FitTrackRoute.HISTORY) {
            HistoryScreen(
                viewModel = historyViewModel,
                onBack = {
                    navController.popBackStack()
                }
            )
        }

        // ==================================
        // SPLASH
        // ==================================

        composable(FitTrackRoute.SPLASH) {

            SplashScreen(
                onTimeout = {

                    authViewModel.validateSession { status, user ->

                        val destination = when (status) {

                            SessionStatus.VALID ->
                                getDashboardRoute(user?.role)

                            SessionStatus.INVALID ->
                                FitTrackRoute.LOGIN

                            SessionStatus.NETWORK_ERROR ->
                                FitTrackRoute.SESSION_ERROR
                        }

                        navController.navigate(destination) {
                            popUpTo(FitTrackRoute.SPLASH) {
                                inclusive = true
                            }
                            launchSingleTop = true
                        }
                    }
                }
            )
        }

        // ==================================
        // LOGIN
        // ==================================

        composable(FitTrackRoute.LOGIN) {

            LoginScreen(
                authViewModel = authViewModel,

                onNavigateRegister = {
                    navController.navigate(
                        FitTrackRoute.REGISTER
                    )
                },

                onLoginSuccess = {

                    val destination = getDashboardRoute(
                        authViewModel.uiState.user?.role
                    )

                    navController.navigate(destination) {
                        popUpTo(FitTrackRoute.LOGIN) {
                            inclusive = true
                        }
                        launchSingleTop = true
                    }
                }
            )
        }

        // ==================================
        // REGISTER
        // ==================================

        composable(FitTrackRoute.REGISTER) {

            RegisterScreen(
                authViewModel = authViewModel,

                onNavigateLogin = {
                    navController.popBackStack()
                },

                onRegisterSuccess = {

                    val destination = getDashboardRoute(
                        authViewModel.uiState.user?.role
                    )

                    navController.navigate(destination) {
                        popUpTo(FitTrackRoute.REGISTER) {
                            inclusive = true
                        }
                        launchSingleTop = true
                    }
                }
            )
        }

        // ==================================
        // ADMIN DASHBOARD
        // ==================================

        composable(FitTrackRoute.ADMIN_HOME) {

            LaunchedEffect(Unit) {
                profileViewModel.loadUsersList()
                activityViewModel.loadData()
            }

            AdminHomeScreen(
                user = authViewModel.uiState.user,

                sportsCount = activityViewModel.uiState.sports.size,

                usersCount = profileViewModel.uiState.value.usersList.size,

                onOpenActivities = {
                    navController.navigate(
                        FitTrackRoute.CATEGORIES_MANAGEMENT
                    )
                },

                onOpenSchedules = {
                    navController.navigate(
                        FitTrackRoute.SPORTS_MANAGEMENT
                    )
                },

                onOpenProfile = {
                    navController.navigate(
                        FitTrackRoute.PROFILE
                    )
                },

                onOpenUsersManagement = {
                    navController.navigate(
                        FitTrackRoute.USERS_MANAGEMENT
                    )
                },

                onLogout = {

                    authViewModel.logout()

                    navController.navigate(FitTrackRoute.LOGIN) {
                        popUpTo(FitTrackRoute.ADMIN_HOME) {
                            inclusive = true
                        }
                        launchSingleTop = true
                    }
                }
            )
        }

        // ==================================
        // USER DASHBOARD
        // ==================================

        composable(FitTrackRoute.USER_HOME) {

            HomeScreen(
                user = authViewModel.uiState.user,

                activityViewModel = activityViewModel,

                targetViewModel = targetViewModel,

                onOpenActivities = {
                    navController.navigate(
                        FitTrackRoute.ACTIVITIES
                    )
                },

                onOpenSchedules = {
                    navController.navigate(
                        FitTrackRoute.SCHEDULES
                    )
                },

                onOpenTargets = {
                    navController.navigate(
                        FitTrackRoute.TARGETS
                    )
                },

                onOpenStatistics = {
                    navController.navigate(
                        FitTrackRoute.STATISTICS
                    )
                },

                onOpenProfile = {
                    navController.navigate(
                        FitTrackRoute.PROFILE
                    )
                },

                onOpenHistory = {
                    navController.navigate(
                        FitTrackRoute.HISTORY
                    )
                },

                onLogout = {

                    authViewModel.logout()

                    navController.navigate(FitTrackRoute.LOGIN) {
                        popUpTo(FitTrackRoute.USER_HOME) {
                            inclusive = true
                        }
                        launchSingleTop = true
                    }
                }
            )
        }

        // ==================================
        // ACTIVITIES
        // ==================================

        composable(FitTrackRoute.ACTIVITIES) {

            ActivityListScreen(
                viewModel = activityViewModel,
                onBack = {
                    navController.popBackStack()
                }
            )
        }

        // ==================================
        // SCHEDULES
        // ==================================

        composable(FitTrackRoute.SCHEDULES) {

            ScheduleScreen(
                viewModel = scheduleViewModel,
                onBack = {
                    navController.popBackStack()
                }
            )
        }

        // ==================================
        // TARGETS
        // ==================================

        composable(FitTrackRoute.TARGETS) {

            TargetScreen(
                viewModel = targetViewModel,
                onBack = {
                    navController.popBackStack()
                }
            )
        }

        // ==================================
        // STATISTICS
        // ==================================

        composable(FitTrackRoute.STATISTICS) {

            StatisticsScreen(
                viewModel = statisticsViewModel,
                onBack = {
                    navController.popBackStack()
                }
            )
        }

        // ==================================
        // PROFILE
        // ==================================

        composable(FitTrackRoute.PROFILE) {

            ProfileScreen(
                user = authViewModel.uiState.user,

                viewModel = profileViewModel,

                onBack = {
                    navController.popBackStack()
                },

                onProfileUpdated = { updatedUser ->

                    authViewModel.updateCurrentUser(updatedUser)
                    authViewModel.refreshProfile()
                }
            )
        }

        // ==================================
        // USERS MANAGEMENT
        // ==================================

        composable(FitTrackRoute.USERS_MANAGEMENT) {

            val currentUser = authViewModel.uiState.user

            if (
                currentUser?.role
                    ?.trim()
                    ?.equals("admin", ignoreCase = true) == true
            ) {

                UserManagementScreen(
                    viewModel = profileViewModel,
                    onBack = {
                        navController.popBackStack()
                    }
                )

            } else {

                LaunchedEffect(Unit) {
                    navController.popBackStack()
                }
            }
        }

        // ==================================
        // CATEGORY MANAGEMENT
        // ==================================

        composable(FitTrackRoute.CATEGORIES_MANAGEMENT) {

            val currentUser = authViewModel.uiState.user

            if (
                currentUser?.role
                    ?.trim()
                    ?.equals("admin", ignoreCase = true) == true
            ) {

                CategoryManagementScreen(
                    onBack = {
                        navController.popBackStack()
                    },
                    adminMasterViewModel = adminMasterViewModel
                )

            } else {

                LaunchedEffect(Unit) {
                    navController.popBackStack()
                }
            }
        }

        // ==================================
        // SPORTS MANAGEMENT
        // ==================================

        composable(FitTrackRoute.SPORTS_MANAGEMENT) {

            val currentUser = authViewModel.uiState.user

            if (
                currentUser?.role
                    ?.trim()
                    ?.equals("admin", ignoreCase = true) == true
            ) {

                SportsManagementScreen(
                    onBack = {
                        navController.popBackStack()
                    },
                    adminMasterViewModel = adminMasterViewModel
                )

            } else {

                LaunchedEffect(Unit) {
                    navController.popBackStack()
                }
            }
        }

        // ==================================
        // SESSION ERROR
        // ==================================

        composable(FitTrackRoute.SESSION_ERROR) {

            SessionErrorScreen(
                onRetry = {

                    navController.navigate(FitTrackRoute.SPLASH) {
                        popUpTo(FitTrackRoute.SESSION_ERROR) {
                            inclusive = true
                        }
                    }
                },

                onLogin = {

                    authViewModel.logout()

                    navController.navigate(FitTrackRoute.LOGIN) {
                        popUpTo(FitTrackRoute.SESSION_ERROR) {
                            inclusive = true
                        }
                        launchSingleTop = true
                    }
                }
            )
        }
    }
}

// ==========================================
// SESSION ERROR SCREEN
// ==========================================

@Composable
private fun SessionErrorScreen(
    onRetry: () -> Unit,
    onLogin: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Text(
            text = "Koneksi Bermasalah",
            style = MaterialTheme.typography.headlineSmall
        )

        Text(
            text = "FitTrack tidak dapat menghubungi server. " +
                    "Periksa koneksi internet dan pastikan backend berjalan.",
            modifier = Modifier.padding(vertical = 16.dp)
        )

        Button(onClick = onRetry) {
            Text("Coba Lagi")
        }

        Button(onClick = onLogin) {
            Text("Kembali ke Login")
        }
    }
}
