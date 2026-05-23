package com.example.freelancing

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.rememberNavController
import com.example.freelancing.components.BottomNavBar
import com.example.freelancing.components.TopBar
import com.example.freelancing.navigation.NavGraph


@Composable
fun MainScreen() {

    val navController = rememberNavController()

    // 🔥 TEMP TEST VALUES

    val userId = 2

    val isFreelancer = true

    Scaffold(

        topBar = {

            TopBar(

                navController = navController,

                userId = userId,

                isFreelancer = isFreelancer

            )
        },

        bottomBar = {

            BottomNavBar(navController)

        }

    ) { padding ->

        NavGraph(

            navController = navController,

            modifier = Modifier.padding(padding)

        )

    }
}