package com.example.freelancing.screens

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.BugReport
import androidx.compose.material.icons.filled.Reviews
import androidx.compose.material.icons.filled.Send
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.freelancing.components.AddReviewDialog
import com.example.freelancing.components.SkillChip
import com.example.freelancing.components.SubmitWorkDialog
import com.example.freelancing.model.Review
import com.example.freelancing.model.Submission
import com.example.freelancing.session.SessionManager
import com.example.freelancing.viewmodel.*

@Composable
fun ContractDetailsScreen(

    projectId: Int,

    navController: NavController,

    jobViewModel: JobViewModel = viewModel(),

    bidViewModel: BidViewModel = viewModel(),

    submissionViewModel: SubmissionViewModel = viewModel(),

    reviewViewModel: ReviewViewModel = viewModel()

) {

    val job by jobViewModel.selectedJob.collectAsState()

    val bids by bidViewModel.bids.collectAsState()

    var submission by remember {

        mutableStateOf<Submission?>(null)

    }

    var showSubmitDialog by remember {

        mutableStateOf(false)

    }

    var showReviewDialog by remember {

        mutableStateOf(false)

    }

    var reviewAdded by remember {

        mutableStateOf(false)

    }

    val context = LocalContext.current

    LaunchedEffect(Unit) {

        jobViewModel.fetchJobById(projectId)

        bidViewModel.fetchFreelancerBids(
            SessionManager.userId
        )

        submission =
            submissionViewModel
                .getLatestSubmission(projectId)

    }

    val bid = bids.find {

        it.projectId == projectId &&
                it.status == "ACCEPTED"

    }

    if (job == null || bid == null) {

        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = androidx.compose.ui.Alignment.Center
        ) {

            CircularProgressIndicator()

        }

        return

    }

    val statusColor = when (submission?.status) {

        "ACCEPTED" ->
            Color(0xFF2E7D32)

        "BUG" ->
            Color(0xFFC62828)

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
                            Color(0xFF2563EB),
                            Color(0xFF1E40AF)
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

            }

        }

        Spacer(modifier = Modifier.height(18.dp))

        // 🔥 STATUS CARD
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
                    "Submission Status",
                    style = MaterialTheme.typography.titleMedium
                )

                Spacer(modifier = Modifier.height(14.dp))

                Surface(
                    color = statusColor,
                    shape = RoundedCornerShape(50)
                ) {

                    Text(

                        text = submission?.status
                            ?: "PENDING",

                        modifier = Modifier.padding(
                            horizontal = 16.dp,
                            vertical = 8.dp
                        ),

                        color = Color.White

                    )

                }

            }

        }

        Spacer(modifier = Modifier.height(18.dp))

        // 🔥 DESCRIPTION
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
                    "Project Details",
                    style = MaterialTheme.typography.titleMedium
                )

                Spacer(modifier = Modifier.height(10.dp))

                Text(job!!.description)

                Spacer(modifier = Modifier.height(14.dp))

                Text(
                    "Deadline: ${job!!.deadline}"
                )

            }

        }

        Spacer(modifier = Modifier.height(18.dp))

        // 🔥 SKILLS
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

                    items(job!!.skills) {

                        SkillChip(it)

                        Spacer(
                            modifier = Modifier.width(8.dp)
                        )

                    }

                }

            }

        }

        Spacer(modifier = Modifier.height(22.dp))

        // 🔥 SUBMIT WORK
        if (submission == null) {

            Button(

                onClick = {

                    showSubmitDialog = true

                },

                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
                    .height(58.dp),

                shape = RoundedCornerShape(18.dp)

            ) {

                Icon(
                    Icons.Default.Send,
                    contentDescription = null
                )

                Spacer(modifier = Modifier.width(8.dp))

                Text("Submit Work")

            }

            Spacer(modifier = Modifier.height(14.dp))

        }

        // 🔥 VIEW BUGS
        OutlinedButton(

            onClick = {

                navController.navigate(
                    "bugs/$projectId"
                )

            },

            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
                .height(56.dp),

            shape = RoundedCornerShape(18.dp)

        ) {

            Icon(
                Icons.Default.BugReport,
                contentDescription = null
            )

            Spacer(modifier = Modifier.width(8.dp))

            Text("View Bugs")

        }

        Spacer(modifier = Modifier.height(14.dp))

        // 🔥 REVIEW
        Button(

            onClick = {

                showReviewDialog = true

            },

            enabled =
                submission?.status == "ACCEPTED"
                        && !reviewAdded,

            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
                .height(58.dp),

            shape = RoundedCornerShape(18.dp),

            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF7C3AED)
            )

        ) {

            Icon(
                Icons.Default.Reviews,
                contentDescription = null
            )

            Spacer(modifier = Modifier.width(8.dp))

            Text(

                if (reviewAdded)
                    "Review Added"
                else
                    "Add Review"

            )

        }

        Spacer(modifier = Modifier.height(30.dp))

    }

    // 🔥 SUBMIT DIALOG
    if (showSubmitDialog) {

        SubmitWorkDialog(

            onDismiss = {

                showSubmitDialog = false

            },

            onSubmit = { fileUrl, refUrl ->

                Toast.makeText(
                    context,
                    "Work submitted successfully",
                    Toast.LENGTH_SHORT
                ).show()

                bidViewModel.submitWork(
                    projectId = projectId,
                    fileUrl = fileUrl,
                    refUrl = refUrl
                )

                submission =
                    Submission(
                        id = -1,
                        projectId = projectId,
                        freelancerId =
                            SessionManager.userId,
                        fileUrl = fileUrl,
                        referenceUrl = refUrl,
                        status = "SUBMITTED"
                    )

                showSubmitDialog = false

            }

        )

    }

    // 🔥 REVIEW DIALOG
    if (showReviewDialog && submission != null) {

        AddReviewDialog(

            onDismiss = {

                showReviewDialog = false

            },

            onSubmit = { rating, comment ->

                val review = Review(

                    projectId = submission!!.projectId,

                    reviewerId =
                        SessionManager.userId,

                    revieweeId = job!!.clientId,

                    rating = rating,

                    comment = comment

                )

                reviewViewModel.addReview(review)

                reviewAdded = true

                showReviewDialog = false

                Toast.makeText(
                    context,
                    "Review Added",
                    Toast.LENGTH_SHORT
                ).show()

            }

        )

    }

}