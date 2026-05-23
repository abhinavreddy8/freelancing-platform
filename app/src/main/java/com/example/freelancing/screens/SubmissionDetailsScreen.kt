package com.example.freelancing.screens

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.BugReport
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Link
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.freelancing.components.AddReviewDialog
import com.example.freelancing.model.Review
import com.example.freelancing.session.SessionManager
import com.example.freelancing.viewmodel.ReviewViewModel
import com.example.freelancing.viewmodel.SubmissionViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SubmissionDetailsScreen(

    submissionId: Int,

    projectId: Int,

    navController: NavController,

    viewModel: SubmissionViewModel = viewModel()

) {

    val submissions by viewModel.submissions.collectAsState()

    val reviewViewModel: ReviewViewModel = viewModel()

    val context = LocalContext.current

    var showBugDialog by remember { mutableStateOf(false) }

    var showReviewDialog by remember { mutableStateOf(false) }

    var reviewAdded by remember { mutableStateOf(false) }

    // 🔥 FETCH SUBMISSIONS
    LaunchedEffect(projectId) {

        viewModel.fetchSubmissions(projectId)

    }

    val submission = submissions.find {
        it.id == submissionId
    }

    Scaffold(

        containerColor = Color(0xFFF5F7FB),

        topBar = {

            TopAppBar(

                title = {

                    Text(
                        "Submission Details",
                        style = MaterialTheme.typography.titleLarge
                    )

                },

                navigationIcon = {

                    IconButton(
                        onClick = {
                            navController.popBackStack()
                        }
                    ) {

                        Icon(
                            Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = null
                        )

                    }

                },

                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.White
                )

            )

        }

    ) { padding ->

        if (submission == null) {

            Box(

                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding),

                contentAlignment = Alignment.Center

            ) {

                CircularProgressIndicator()

            }

        } else {

            val isAccepted = submission.status == "ACCEPTED"

            val isBug = submission.status == "BUG"

            Column(

                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .verticalScroll(rememberScrollState())
                    .background(Color(0xFFF5F7FB))
                    .padding(16.dp)

            ) {

                // 🔥 STATUS HEADER
                Box(

                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            brush = Brush.verticalGradient(
                                colors = listOf(
                                    Color(0xFF2563EB),
                                    Color(0xFF1E40AF)
                                )
                            ),
                            shape = RoundedCornerShape(26.dp)
                        )
                        .padding(24.dp)

                ) {

                    Column {

                        Text(

                            text = "Submission Status",

                            style = MaterialTheme.typography.titleMedium,

                            color = Color.White

                        )

                        Spacer(modifier = Modifier.height(10.dp))

                        Surface(

                            color = when {

                                isAccepted -> Color(0xFF4CAF50)

                                isBug -> Color(0xFFD32F2F)

                                else -> Color(0xFFFF9800)

                            },

                            shape = RoundedCornerShape(50)

                        ) {

                            Text(

                                text = submission.status,

                                modifier = Modifier.padding(
                                    horizontal = 18.dp,
                                    vertical = 8.dp
                                ),

                                color = Color.White

                            )

                        }

                    }

                }

                Spacer(modifier = Modifier.height(18.dp))

                // 🔥 DETAILS CARD
                ElevatedCard(

                    shape = RoundedCornerShape(24.dp),

                    elevation = CardDefaults.elevatedCardElevation(
                        defaultElevation = 5.dp
                    )

                ) {

                    Column(
                        modifier = Modifier.padding(20.dp)
                    ) {

                        Text(
                            text = "Submission Info",
                            style = MaterialTheme.typography.titleMedium
                        )

                        Spacer(modifier = Modifier.height(18.dp))

                        ModernDetailRow(
                            label = "Freelancer ID",
                            value = submission.freelancerId.toString()
                        )

                        Spacer(modifier = Modifier.height(14.dp))

                        ModernDetailRow(
                            label = "Project ID",
                            value = submission.projectId.toString()
                        )

                    }

                }

                Spacer(modifier = Modifier.height(18.dp))

                // 🔥 FILE CARD
                ElevatedCard(
                    shape = RoundedCornerShape(24.dp)
                ) {

                    Column(
                        modifier = Modifier.padding(20.dp)
                    ) {

                        Row(
                            verticalAlignment = Alignment.CenterVertically
                        ) {

                            Icon(
                                Icons.Default.Link,
                                contentDescription = null,
                                tint = Color(0xFF2563EB)
                            )

                            Spacer(modifier = Modifier.width(8.dp))

                            Text(
                                "Project File",
                                style = MaterialTheme.typography.titleMedium
                            )

                        }

                        Spacer(modifier = Modifier.height(14.dp))

                        val fileUrl = submission.fileUrl

                        if (!fileUrl.isNullOrBlank()) {

                            Surface(

                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable {

                                        val intent = Intent(
                                            Intent.ACTION_VIEW,
                                            Uri.parse(fileUrl)
                                        )

                                        context.startActivity(intent)

                                    },

                                shape = RoundedCornerShape(16.dp),

                                color = Color(0xFFEAF1FF)

                            ) {

                                Text(

                                    text = fileUrl,

                                    modifier = Modifier.padding(14.dp),

                                    color = Color(0xFF2563EB),

                                    maxLines = 2,

                                    overflow = TextOverflow.Ellipsis

                                )

                            }

                        } else {

                            Text(
                                "No file uploaded",
                                color = Color.Gray
                            )

                        }

                    }

                }

                Spacer(modifier = Modifier.height(18.dp))

                // 🔥 REFERENCE URL CARD
                ElevatedCard(
                    shape = RoundedCornerShape(24.dp)
                ) {

                    Column(
                        modifier = Modifier.padding(20.dp)
                    ) {

                        Text(
                            "Reference URL",
                            style = MaterialTheme.typography.titleMedium
                        )

                        Spacer(modifier = Modifier.height(14.dp))

                        val refUrl = submission.referenceUrl

                        if (!refUrl.isNullOrBlank()) {

                            Surface(

                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable {

                                        val intent = Intent(
                                            Intent.ACTION_VIEW,
                                            Uri.parse(refUrl)
                                        )

                                        context.startActivity(intent)

                                    },

                                shape = RoundedCornerShape(16.dp),

                                color = Color(0xFFEAF1FF)

                            ) {

                                Text(

                                    text = refUrl,

                                    modifier = Modifier.padding(14.dp),

                                    color = Color(0xFF2563EB),

                                    maxLines = 2,

                                    overflow = TextOverflow.Ellipsis

                                )

                            }

                        } else {

                            Text(
                                "No reference link provided",
                                color = Color.Gray
                            )

                        }

                    }

                }

                Spacer(modifier = Modifier.height(26.dp))

                // 🔥 ACCEPT BUTTON
                Button(

                    onClick = {

                        viewModel.acceptWork(submission.id)

                    },

                    enabled = !isAccepted && !isBug,

                    modifier = Modifier
                        .fillMaxWidth()
                        .height(58.dp),

                    shape = RoundedCornerShape(18.dp),

                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF2E7D32)
                    )

                ) {

                    Icon(
                        Icons.Default.CheckCircle,
                        contentDescription = null
                    )

                    Spacer(modifier = Modifier.width(8.dp))

                    Text(

                        if (isAccepted)
                            "Work Accepted"
                        else
                            "Accept Work"

                    )

                }

                Spacer(modifier = Modifier.height(14.dp))

                // 🔥 BUG BUTTON
                OutlinedButton(

                    onClick = {
                        showBugDialog = true
                    },

                    enabled = !isAccepted && !isBug,

                    modifier = Modifier
                        .fillMaxWidth()
                        .height(58.dp),

                    shape = RoundedCornerShape(18.dp)

                ) {

                    Icon(
                        Icons.Default.BugReport,
                        contentDescription = null
                    )

                    Spacer(modifier = Modifier.width(8.dp))

                    Text(

                        if (isBug)
                            "Bug Reported"
                        else
                            "Report Bug"

                    )

                }

                Spacer(modifier = Modifier.height(14.dp))

                // 🔥 REVIEW BUTTON
                Button(

                    onClick = {
                        showReviewDialog = true
                    },

                    enabled = isAccepted && !reviewAdded,

                    modifier = Modifier
                        .fillMaxWidth()
                        .height(58.dp),

                    shape = RoundedCornerShape(18.dp),

                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF7C3AED)
                    )

                ) {

                    Icon(
                        Icons.Default.Star,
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

            // 🔥 BUG DIALOG
            if (showBugDialog) {

                var title by remember { mutableStateOf("") }

                var description by remember { mutableStateOf("") }

                AlertDialog(

                    onDismissRequest = {
                        showBugDialog = false
                    },

                    title = {
                        Text("Report Bug")
                    },

                    text = {

                        Column {

                            OutlinedTextField(

                                value = title,

                                onValueChange = {
                                    title = it
                                },

                                label = {
                                    Text("Bug Title")
                                },

                                modifier = Modifier.fillMaxWidth(),

                                shape = RoundedCornerShape(16.dp)

                            )

                            Spacer(modifier = Modifier.height(12.dp))

                            OutlinedTextField(

                                value = description,

                                onValueChange = {
                                    description = it
                                },

                                label = {
                                    Text("Bug Description")
                                },

                                modifier = Modifier.fillMaxWidth(),

                                minLines = 4,

                                shape = RoundedCornerShape(16.dp)

                            )

                        }

                    },

                    confirmButton = {

                        Button(

                            onClick = {

                                if (
                                    title.isNotBlank() &&
                                    description.isNotBlank()
                                ) {

                                    viewModel.reportBug(

                                        submissionId = submission.id,

                                        projectId = submission.projectId,

                                        freelancerId = submission.freelancerId,

                                        title = title,

                                        description = description

                                    )

                                    showBugDialog = false

                                }

                            }

                        ) {

                            Text("Submit")

                        }

                    },

                    dismissButton = {

                        TextButton(

                            onClick = {
                                showBugDialog = false
                            }

                        ) {

                            Text("Cancel")

                        }

                    }

                )

            }

            // 🔥 REVIEW DIALOG
            if (showReviewDialog) {

                AddReviewDialog(

                    onDismiss = {
                        showReviewDialog = false
                    },

                    onSubmit = { rating, comment ->

                        val review = Review(

                            projectId = submission.projectId,

                            reviewerId = SessionManager.userId,

                            revieweeId = submission.freelancerId,

                            rating = rating,

                            comment = comment

                        )

                        reviewViewModel.addReview(review)

                        reviewAdded = true

                        showReviewDialog = false

                    }

                )

            }

        }

    }

}

@Composable
fun ModernDetailRow(

    label: String,

    value: String

) {

    Column {

        Text(
            text = label,
            color = Color.Gray,
            style = MaterialTheme.typography.bodyMedium
        )

        Spacer(modifier = Modifier.height(4.dp))

        Text(
            text = value,
            style = MaterialTheme.typography.titleMedium
        )

    }

}