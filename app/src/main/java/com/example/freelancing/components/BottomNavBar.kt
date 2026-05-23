package com.example.freelancing.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.currentBackStackEntryAsState
import com.example.freelancing.navigation.navItems

@Composable
fun BottomNavBar(

    navController: NavController

) {

    val navBackStackEntry by
    navController.currentBackStackEntryAsState()

    val currentRoute =
        navBackStackEntry?.destination?.route

    Surface(

        tonalElevation = 12.dp,

        shadowElevation = 12.dp,

        color = Color.White

    ) {

        NavigationBar(

            modifier = Modifier.height(82.dp),

            containerColor = Color.White

        ) {

            navItems.forEach { item ->

                val selected =
                    currentRoute == item.route

                NavigationBarItem(

                    selected = selected,

                    onClick = {

                        navController.navigate(item.route) {

                            popUpTo(
                                navController.graph.startDestinationId
                            )

                            launchSingleTop = true

                        }

                    },

                    icon = {

                        Icon(

                            imageVector = item.icon,

                            contentDescription = item.title,

                            tint =
                                if (selected)
                                    Color(0xFF2563EB)
                                else
                                    Color.Gray

                        )

                    },

                    label = {

                        Text(

                            text = item.title,

                            color =
                                if (selected)
                                    Color(0xFF2563EB)
                                else
                                    Color.Gray

                        )

                    },

                    colors = NavigationBarItemDefaults.colors(

                        indicatorColor =
                            Color(0xFFE8F0FF)

                    )

                )

            }

        }

    }

}