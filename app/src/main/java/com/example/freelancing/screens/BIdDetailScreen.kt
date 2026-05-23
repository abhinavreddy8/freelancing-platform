package com.example.freelancing.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Gavel
import androidx.compose.material.icons.filled.WorkOutline
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.freelancing.components.SkillChip
import com.example.freelancing.session.SessionManager
import com.example.freelancing.viewmodel.BidViewModel
import com.example.freelancing.viewmodel.JobViewModel

@Composable
fun BidDetailsScreen(

    bidId: Int,

    projectId: Int,

    navController: NavController,

    viewModel: BidViewModel = viewModel(),

    jobViewModel: JobViewModel = viewModel()

) {

    val bids by viewModel.bids.collectAsState()

    val job by jobViewModel.selectedJob.collectAsState()

    LaunchedEffect(Unit) {

        viewModel.fetchFreelancerBids(
            SessionManager.userId
        )

        jobViewModel.fetchJobById(projectId)

    }

    val bid = bids.find {

        it.id == bidId

    }

    if (bid == null || job == null) {

        Box(

            modifier = Modifier.fillMaxSize(),

            contentAlignment = Alignment.Center

        ) {

            CircularProgressIndicator()

        }

        return

    }

    val statusColor = when (bid.status) {

        "ACCEPTED" ->
            Color(0xFF2E7D32)

        "REJECTED" ->
            Color(0xFFD32F2F)

        else ->
            Color(0xFFFF9800)

    }

    Column(

        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF5F7FB))
            .verticalScroll(rememberScrollState())

    ) {

        // 🔥 HEADER
        Box(

            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            Color(0xFF7C3AED),
                            Color(0xFF5B21B6)
                        )
                    )
                )
                .padding(24.dp)

        ) {

            Column {

                Text(

                    text = job!!.title,

                    style = MaterialTheme.typography.headlineMedium,

                    color = Color.White

                )

                Spacer(modifier = Modifier.height(10.dp))

                Row {

                    Surface(

                        color = Color.White.copy(alpha = 0.2f),

                        shape = RoundedCornerShape(50)

                    ) {

                        Text(

                            text = "₹${bid.bidAmount}",

                            modifier = Modifier.padding(
                                horizontal = 14.dp,
                                vertical = 8.dp
                            ),

                            color = Color.White

                        )

                    }

                    Spacer(modifier = Modifier.width(10.dp))

                    Surface(

                        color = statusColor,

                        shape = RoundedCornerShape(50)

                    ) {

                        Text(

                            text = bid.status,

                            modifier = Modifier.padding(
                                horizontal = 14.dp,
                                vertical = 8.dp
                            ),

                            color = Color.White

                        )

                    }

                }

            }

        }

        Spacer(modifier = Modifier.height(18.dp))

        // 🔥 PROJECT CARD
        ElevatedCard(

            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),

            shape = RoundedCornerShape(24.dp)

        ) {

            Column(
                modifier = Modifier.padding(20.dp)
            ) {

                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    Icon(
                        Icons.Default.WorkOutline,
                        contentDescription = null,
                        tint = Color(0xFF7C3AED)
                    )

                    Spacer(modifier = Modifier.width(8.dp))

                    Text(
                        "Project Details",
                        style = MaterialTheme.typography.titleMedium
                    )

                }

                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = job!!.description,
                    color = Color.Gray
                )

                Spacer(modifier = Modifier.height(18.dp))

                Text(
                    text = "Budget: ₹${job!!.budget}"
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "Deadline: ${job!!.deadline}"
                )

            }

        }

        Spacer(modifier = Modifier.height(18.dp))

        // 🔥 SKILLS CARD
        ElevatedCard(

            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),

            shape = RoundedCornerShape(24.dp)

        ) {

            Column(
                modifier = Modifier.padding(20.dp)
            ) {

                Text(
                    "Skills Required",
                    style = MaterialTheme.typography.titleMedium
                )

                Spacer(modifier = Modifier.height(12.dp))

                LazyRow {

                    items(job!!.skills) { skill ->

                        SkillChip(skill)

                        Spacer(
                            modifier = Modifier.width(8.dp)
                        )

                    }

                }

            }

        }

        Spacer(modifier = Modifier.height(24.dp))

        // 🔥 DELETE BUTTON
        Button(

            onClick = {

                viewModel.deleteBid(bid.id)

                navController.navigate("jobs") {

                    popUpTo("jobs") {

                        inclusive = true

                    }

                }

            },

            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
                .height(58.dp),

            shape = RoundedCornerShape(18.dp),

            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFFD32F2F)
            )

        ) {

            Icon(
                Icons.Default.Delete,
                contentDescription = null
            )

            Spacer(modifier = Modifier.width(8.dp))

            Text("Delete Bid")

        }

        Spacer(modifier = Modifier.height(30.dp))

    }

}