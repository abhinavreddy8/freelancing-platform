package com.example.freelancing.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.freelancing.ClientMainScreen
import com.example.freelancing.MainScreen
import com.example.freelancing.screens.LoginScreen
import com.example.freelancing.screens.SignupScreen

@Composable
fun AppNavigation() {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "login"
    ) {

        composable("login") {

            LoginScreen(navController)

        }

        composable("signup") {

            SignupScreen(navController)

        }

        composable("clientMain") {

            ClientMainScreen()

        }

        composable("freelancerMain") {

            MainScreen()

        }
    }
}