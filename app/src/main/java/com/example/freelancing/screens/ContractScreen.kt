package com.example.freelancing.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AssignmentTurnedIn
import androidx.compose.material.icons.filled.BugReport
import androidx.compose.material.icons.filled.PendingActions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.freelancing.model.Submission
import com.example.freelancing.session.SessionManager
import com.example.freelancing.viewmodel.BidViewModel
import com.example.freelancing.viewmodel.JobViewModel
import com.example.freelancing.viewmodel.SubmissionViewModel

@Composable
fun ContractScreen(

    navController: NavController,

    bidViewModel: BidViewModel = viewModel(),

    jobViewModel: JobViewModel = viewModel(),

    submissionViewModel: SubmissionViewModel = viewModel()

) {

    val bids by bidViewModel.bids.collectAsState()

    val jobs by jobViewModel.jobs.collectAsState()

    LaunchedEffect(Unit) {

        bidViewModel.fetchFreelancerBids(
            SessionManager.userId
        )

        jobViewModel.fetchJobs()

    }

    val contracts = bids.filter {
        it.status == "ACCEPTED"
    }

    if (contracts.isEmpty()) {

        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {

            Text(
                "No contracts yet",
                style = MaterialTheme.typography.titleLarge
            )

        }

        return

    }

    Column(

        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF5F7FB))

    ) {

        // 🔥 HEADER
        Box(

            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            Color(0xFF2563EB),
                            Color(0xFF1E40AF)
                        )
                    )
                )
                .padding(24.dp)

        ) {

            Column {

                Text(

                    text = "My Contracts",

                    style = MaterialTheme.typography.headlineMedium,

                    color = Color.White

                )

                Spacer(modifier = Modifier.height(6.dp))

                Text(

                    text = "Track your accepted freelance work",

                    color = Color.White.copy(alpha = 0.8f)

                )

            }

        }

        Spacer(modifier = Modifier.height(12.dp))

        LazyColumn(

            contentPadding = PaddingValues(
                start = 16.dp,
                end = 16.dp,
                bottom = 30.dp
            ),

            verticalArrangement = Arrangement.spacedBy(14.dp)

        ) {

            items(contracts) { bid ->

                val projectTitle = jobs
                    .firstOrNull {
                        it.id == bid.projectId
                    }?.title ?: ""

                var submission by remember {

                    mutableStateOf<Submission?>(null)

                }

                LaunchedEffect(Unit) {

                    submission =
                        submissionViewModel
                            .getLatestSubmission(
                                bid.projectId
                            )

                }

                val submissionStatus = when (submission?.status) {

                    null ->
                        "Submission Pending"

                    "SUBMITTED" ->
                        "Waiting For Approval"

                    "ACCEPTED" ->
                        "Accepted"

                    "BUG" ->
                        "Bug Reported"

                    else ->
                        submission?.status ?: ""

                }

                ElevatedCard(

                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable {

                            navController.navigate(
                                "contractDetails/${bid.projectId}"
                            )

                        },

                    shape = RoundedCornerShape(24.dp),

                    elevation = CardDefaults.elevatedCardElevation(
                        defaultElevation = 5.dp
                    )

                ) {

                    Column(
                        modifier = Modifier.padding(20.dp)
                    ) {

                        Text(

                            text = projectTitle,

                            style = MaterialTheme.typography.titleLarge

                        )

                        Spacer(modifier = Modifier.height(14.dp))

                        Surface(

                            color = Color(0xFFE8F0FF),

                            shape = RoundedCornerShape(50)

                        ) {

                            Text(

                                text = "₹${bid.bidAmount}",

                                modifier = Modifier.padding(
                                    horizontal = 14.dp,
                                    vertical = 8.dp
                                ),

                                color = Color(0xFF2563EB)

                            )

                        }

                        Spacer(modifier = Modifier.height(16.dp))

                        Row(
                            verticalAlignment = Alignment.CenterVertically
                        ) {

                            Icon(

                                imageVector = when (submission?.status) {

                                    "ACCEPTED" ->
                                        Icons.Default.AssignmentTurnedIn

                                    "BUG" ->
                                        Icons.Default.BugReport

                                    else ->
                                        Icons.Default.PendingActions

                                },

                                contentDescription = null,

                                tint = when (submission?.status) {

                                    "ACCEPTED" ->
                                        Color(0xFF2E7D32)

                                    "BUG" ->
                                        Color(0xFFC62828)

                                    else ->
                                        Color(0xFFFF9800)

                                }

                            )

                            Spacer(modifier = Modifier.width(10.dp))

                            Text(
                                text = submissionStatus
                            )

                        }

                    }

                }

            }

        }

    }

}