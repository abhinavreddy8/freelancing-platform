package com.example.freelancing.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.ui.graphics.vector.ImageVector

data class NavItem(
    val route: String,
    val icon: ImageVector,
    val title: String
)

val navItems = listOf(

    NavItem("jobs", Icons.Default.Work, "Jobs"),
    NavItem("contracts", Icons.Default.Description, "Contracts"),
    NavItem("bids", Icons.Default.Gavel, "Bids"),
    NavItem("alerts", Icons.Default.Notifications, "Alerts")

)