package com.levelup.app.ui

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.levelup.app.ui.dashboard.DashboardScreen
import com.levelup.app.ui.dashboard.DashboardViewModel
import com.levelup.app.ui.navigation.topLevelDestinations
import com.levelup.app.ui.profile.ProfileScreen
import com.levelup.app.ui.tasks.TasksScreen

@Composable
fun LevelUpApp(dashboardViewModel: DashboardViewModel = viewModel()) {
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route

    Scaffold(
        bottomBar = {
            NavigationBar {
                topLevelDestinations.forEach { destination ->
                    NavigationBarItem(
                        selected = currentRoute == destination.route,
                        onClick = {
                            navController.navigate(destination.route) {
                                popUpTo(navController.graph.findStartDestination().id) {
                                    saveState = true
                                }
                                launchSingleTop = true
                                restoreState = true
                            }
                        },
                        icon = { Icon(destination.icon, contentDescription = destination.label) },
                        label = { Text(destination.label) },
                    )
                }
            }
        },
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = topLevelDestinations.first().route,
            modifier = Modifier.padding(innerPadding),
        ) {
            composable("dashboard") {
                DashboardScreen(
                    tasks = dashboardViewModel.tasks,
                    onTaskChecked = dashboardViewModel::toggleTask,
                    onOpenTasks = { navController.navigate("tasks") },
                )
            }
            composable("tasks") {
                TasksScreen(
                    tasks = dashboardViewModel.tasks,
                    onTaskChecked = dashboardViewModel::toggleTask,
                )
            }
            composable("profile") {
                ProfileScreen()
            }
        }
    }
}
