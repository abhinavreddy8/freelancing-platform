package com.example.freelancing

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.rememberNavController
import com.example.freelancing.components.ClientBottomNavBar
import com.example.freelancing.components.TopBar
import com.example.freelancing.navigation.ClientNavGraph

@Composable
fun ClientMainScreen() {

    val navController = rememberNavController()

    // 🔥 TEMP TEST VALUES

    val userId = 1

    val isFreelancer = false

    Scaffold(

        topBar = {

            TopBar(

                navController = navController,

                userId = userId,

                isFreelancer = isFreelancer

            )
        },

        bottomBar = {

            ClientBottomNavBar(navController)

        }

    ) { padding ->

        ClientNavGraph(

            navController = navController,

            modifier = Modifier.padding(padding)

        )

    }
}