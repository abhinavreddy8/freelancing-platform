package com.example.freelancing.navigation


import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.ui.graphics.vector.ImageVector

data class ClientNavItem(
    val route: String,
    val icon: ImageVector,
    val title: String
)

val clientNavItems = listOf(

    ClientNavItem("projects", Icons.Default.Work, "Projects"),
    ClientNavItem("bids", Icons.Default.Gavel, "Bids"),
    ClientNavItem("contracts", Icons.Default.Description, "Contracts"),
   // ClientNavItem("submissions", Icons.Default.Upload, "Submissions"),
    ClientNavItem("alerts", Icons.Default.Notifications, "Alerts")

)