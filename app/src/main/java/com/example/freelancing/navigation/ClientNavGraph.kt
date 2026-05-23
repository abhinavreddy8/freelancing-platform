package com.example.freelancing.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.*
import com.example.freelancing.screens.*
import com.example.freelancing.session.SessionManager
import com.example.freelancing.viewmodel.NotificationViewModel

@Composable
fun ClientNavGraph(
    navController: NavHostController,
    modifier: Modifier = Modifier
) {

    NavHost(
        navController = navController,
        startDestination = "projects",
        modifier = modifier
    ) {

        composable("projects") {
            ProjectsScreen(navController)
        }

        composable("bids") {
            ClientBidsScreen(navController)
        }

        composable("contracts") {
            ClientContractsScreen(navController)
        }

        composable("submissions/{projectId}") { backStackEntry ->
            val projectId = backStackEntry.arguments
                ?.getString("projectId")?.toInt() ?: 0

            SubmissionsScreen(
                navController = navController,
                projectId = projectId
            )
        }

        composable("alerts") {

            val viewModel: NotificationViewModel = viewModel()
            val userId = SessionManager.userId

            ClientAlertsScreen(
                navController = navController,
                userId = userId,
                viewModel = viewModel
            )
        }

        // ✅ FIXED PROJECT DETAILS
        composable("projectDetails/{id}") { backStackEntry ->

            val id = backStackEntry.arguments
                ?.getString("id")
                ?.toInt() ?: 0

            ProjectDetailScreen(
                projectId = id,
                navController = navController
            )
        }

        composable("projectBids/{index}") { backStackEntry ->

            val index = backStackEntry.arguments
                ?.getString("index")
                ?.toInt() ?: 0

            ProjectBidsScreen(index, navController)
        }

        composable("submissionDetails/{submissionId}/{projectId}") { backStackEntry ->
            val submissionId = backStackEntry.arguments?.getString("submissionId")?.toInt() ?: 0
            val projectId = backStackEntry.arguments?.getString("projectId")?.toInt() ?: 0

            SubmissionDetailsScreen(
                submissionId = submissionId,
                projectId = projectId,
                navController = navController
            )
        }
        composable("projectBids/{projectId}") { backStackEntry ->
            val projectId = backStackEntry.arguments
                ?.getString("projectId")?.toInt() ?: 0

            ProjectBidsScreen(projectId, navController)
        }
        composable("freelancerProfile/{userId}") {

            val userId =
                it.arguments?.getString("userId")!!.toInt()

            FreelancerProfileScreen(userId,navController = navController)

        }
        composable(
            "editClientProfile/{userId}"
        ) {

            val userId =
                it.arguments
                    ?.getString("userId")
                    ?.toInt() ?: 0

            EditClientProfileScreen(
                userId = userId,
                navController = navController
            )
        }
        composable("clientProfile/{userId}") {

            val userId =
                it.arguments?.getString("userId")!!.toInt()

            ClientProfileScreen(userId)

        }
        composable("reviews/{userId}") {

            val userId =
                it.arguments
                    ?.getString("userId")
                    ?.toInt() ?: 0

            ReviewsScreen(userId)

        }

    }
}