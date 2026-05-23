package com.example.freelancing.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.*
import androidx.navigation.NavType
import androidx.navigation.navArgument
import com.example.freelancing.ClientMainScreen
import com.example.freelancing.MainScreen
import com.example.freelancing.screens.*
import com.example.freelancing.session.SessionManager
import com.example.freelancing.viewmodel.BugViewModel
import com.example.freelancing.viewmodel.NotificationViewModel

@Composable
fun NavGraph(navController: NavHostController, modifier: Modifier = Modifier) {

    NavHost(
        navController = navController,
        startDestination = "login",
        modifier = modifier
    ) {

        composable("jobs") {
            JobsScreen(navController)
        }

        composable("contracts") {
            ContractScreen(navController)
        }

        composable("bids") {
            BidsScreen(navController)
        }

        composable("alerts") { navBackStackEntry ->

            val viewModel: NotificationViewModel = viewModel()

            val userId = SessionManager.userId
            NotificationScreen(
                navController = navController,
                viewModel = viewModel,
                userId = userId
            )
        }

        composable("jobDetails/{jobId}",
            arguments = listOf(navArgument("jobId") { type = NavType.IntType })
        ) { backStackEntry ->
            val jobId = backStackEntry.arguments?.getInt("jobId") ?: 0
            JobDetailsScreen(navController = navController, jobId = jobId)
        }

        composable("bidDetails/{bidId}/{projectId}",
            arguments = listOf(
                navArgument("bidId") { type = NavType.IntType },
                navArgument("projectId") { type = NavType.IntType }
            )
        ) { backStackEntry ->
            val bidId = backStackEntry.arguments?.getInt("bidId") ?: 0
            val projectId = backStackEntry.arguments?.getInt("projectId") ?: 0
            BidDetailsScreen(bidId = bidId, projectId = projectId, navController = navController)
        }

        composable("contractDetails/{projectId}",
            arguments = listOf(navArgument("projectId") { type = NavType.IntType })
        ) { backStackEntry ->
            val projectId = backStackEntry.arguments?.getInt("projectId") ?: 0
            ContractDetailsScreen(projectId = projectId, navController = navController)
        }

        // ✅ KEY FIX: BugsScreen gets its OWN backstack entry stored as "bugsEntry"
        composable("bugs/{projectId}",
            arguments = listOf(navArgument("projectId") { type = NavType.IntType })
        ) { backStackEntry ->
            val projectId = backStackEntry.arguments?.getInt("projectId") ?: 0

            // ✅ ViewModel is scoped to this backStackEntry
            val bugViewModel: BugViewModel = viewModel(backStackEntry)

            BugsScreen(
                navController = navController,
                projectId = projectId,
                viewModel = bugViewModel
            )
        }
        composable(
            route = "bugDetails/{bugId}/{projectId}",
            arguments = listOf(
                navArgument("bugId") { type = NavType.IntType },
                navArgument("projectId") { type = NavType.IntType }
            )
        ) { backStackEntry ->

            val bugId = backStackEntry.arguments?.getInt("bugId") ?: 0
            val projectId = backStackEntry.arguments?.getInt("projectId") ?: 0

            // ✅ FIXED: use route pattern, NOT actual value
            val bugsBackStackEntry = remember(backStackEntry) {
                navController.getBackStackEntry("bugs/{projectId}")
            }

            val bugViewModel: BugViewModel = viewModel(bugsBackStackEntry)

            BugDetailsScreen(
                bugId = bugId,
                projectId = projectId,
                navController = navController,
                bugViewModel = bugViewModel
            )
        }
        composable("clientProfile/{userId}") {

            val userId =
                it.arguments?.getString("userId")!!.toInt()

            ClientProfileScreen(userId)

        }
        composable(
            "editFreelancerProfile/{userId}"
        ) {

            val userId =
                it.arguments
                    ?.getString("userId")
                    ?.toInt() ?: 0

            EditFreelancerProfileScreen(
                userId = userId,
                navController = navController
            )
        }
        composable(
            "freelancerProfile/{userId}"
        ) {

            val userId =
                it.arguments
                    ?.getString("userId")
                    ?.toInt() ?: 0

            FreelancerProfileScreen(
                userId = userId,
                        navController = navController
            )
        }
        composable("login") {

            LoginScreen(
                navController = navController
            )
        }

        composable("signup") {

            SignupScreen(
                navController = navController
            )
        }

        composable("freelancerMain") {

            MainScreen()

        }

        composable("clientMain") {

            ClientMainScreen()

        }
        composable("reviews/{userId}") {

            val userId =
                it.arguments
                    ?.getString("userId")
                    ?.toInt() ?: 0

            ReviewsScreen(userId)

        }
}}