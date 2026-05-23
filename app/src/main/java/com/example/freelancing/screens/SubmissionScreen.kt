package com.example.freelancing.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Assignment
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.freelancing.components.SubmissionCard
import com.example.freelancing.viewmodel.SubmissionViewModel

@Composable
fun SubmissionsScreen(
    navController: NavController,
    projectId: Int,
    viewModel: SubmissionViewModel = viewModel()
) {

    val submissions by viewModel
        .submissions.collectAsState()

    LaunchedEffect(projectId) {

        viewModel.fetchSubmissions(projectId)

    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(

                Brush.verticalGradient(

                    listOf(
                        Color(0xFF0F172A),
                        Color(0xFF1E293B)
                    )
                )
            )
    ) {

        Column(
            modifier = Modifier.fillMaxSize()
        ) {

            // 🔥 HEADER
            Card(

                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),

                colors = CardDefaults.cardColors(
                    containerColor = Color.White
                ),

                elevation = CardDefaults.cardElevation(
                    defaultElevation = 8.dp
                )

            ) {

                Row(
                    modifier = Modifier
                        .padding(20.dp),

                    verticalAlignment = Alignment.CenterVertically
                ) {

                    Icon(
                        imageVector = Icons.Default.Assignment,
                        contentDescription = null,
                        tint = Color(0xFF2563EB)
                    )

                    Spacer(
                        modifier = Modifier.width(12.dp)
                    )

                    Column {

                        Text(
                            text = "TalentNest",
                            fontSize = 24.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF2563EB)
                        )

                        Spacer(
                            modifier = Modifier.height(4.dp)
                        )

                        Text(
                            text = "Project Submissions",
                            color = Color.Gray
                        )

                    }

                }

            }

            // 🔥 EMPTY STATE
            if (submissions.isEmpty()) {

                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {

                    Card(

                        modifier = Modifier
                            .padding(24.dp),

                        colors = CardDefaults.cardColors(
                            containerColor = Color.White
                        )

                    ) {

                        Column(
                            modifier = Modifier
                                .padding(24.dp),

                            horizontalAlignment =
                                Alignment.CenterHorizontally
                        ) {

                            Text(
                                text = "📂",
                                fontSize = 50.sp
                            )

                            Spacer(
                                modifier = Modifier.height(12.dp)
                            )

                            Text(
                                text = "No submissions yet",
                                style = MaterialTheme
                                    .typography.titleLarge
                            )

                            Spacer(
                                modifier = Modifier.height(6.dp)
                            )

                            Text(
                                text =
                                    "Freelancer submissions will appear here",
                                color = Color.Gray
                            )

                        }

                    }

                }

            } else {

                // 🔥 SUBMISSIONS LIST
                LazyColumn(

                    modifier = Modifier.fillMaxSize(),

                    contentPadding = PaddingValues(
                        start = 12.dp,
                        end = 12.dp,
                        bottom = 20.dp
                    )

                ) {

                    items(

                        submissions.sortedByDescending {
                            it.id
                        }

                    ) { submission ->

                        Card(

                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 8.dp),

                            colors = CardDefaults.cardColors(
                                containerColor = Color.White
                            ),

                            elevation = CardDefaults.cardElevation(
                                defaultElevation = 6.dp
                            )

                        ) {

                            SubmissionCard(

                                submission = submission,

                                onClick = {

                                    navController.navigate(

                                        "submissionDetails/" +
                                                "${submission.id}/" +
                                                projectId
                                    )

                                },

                                onProfileClick = {

                                    // future
                                }

                            )

                        }

                    }

                }

            }

        }

    }

}