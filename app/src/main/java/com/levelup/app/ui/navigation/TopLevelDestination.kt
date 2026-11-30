package com.levelup.app.ui.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Checklist
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.ui.graphics.vector.ImageVector

data class TopLevelDestination(
    val route: String,
    val label: String,
    val icon: ImageVector,
)

val topLevelDestinations = listOf(
    TopLevelDestination("dashboard", "Home", Icons.Filled.Home),
    TopLevelDestination("tasks", "Tasks", Icons.Filled.Checklist),
    TopLevelDestination("profile", "Profile", Icons.Filled.Person),
)
