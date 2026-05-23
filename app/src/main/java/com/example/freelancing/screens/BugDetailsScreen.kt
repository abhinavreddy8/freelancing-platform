package com.example.freelancing.screens

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.BugReport
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Send
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.freelancing.viewmodel.BugViewModel
import com.example.freelancing.viewmodel.SubmissionViewModel

@Composable
fun BugDetailsScreen(

    bugId: Int,

    projectId: Int,

    navController: NavController,

    bugViewModel: BugViewModel = viewModel(),

    submissionViewModel: SubmissionViewModel = viewModel()

) {

    val bugs by bugViewModel.bugs.collectAsState()

    val submissions by submissionViewModel.submissions.collectAsState()

    val context = LocalContext.current

    var showDialog by remember {

        mutableStateOf(false)

    }

    LaunchedEffect(projectId) {

        bugViewModel.fetchBugs(projectId)

        submissionViewModel.fetchSubmissions(projectId)

    }

    val bug = bugs.find {

        it.id == bugId

    }

    if (bug == null) {

        Box(

            modifier = Modifier.fillMaxSize(),

            contentAlignment = Alignment.Center

        ) {

            CircularProgressIndicator()

        }

        return

    }

    val latestSubmission = submissions
        .filter {

            it.projectId == projectId &&
                    it.freelancerId == bug.freelancerId

        }
        .lastOrNull()

    val displayStatus =
        latestSubmission?.status ?: bug.status

    val statusColor = when (displayStatus) {

        "ACCEPTED" ->
            Color(0xFF2E7D32)

        "BUG" ->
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
                            Color(0xFFD32F2F),
                            Color(0xFFB71C1C)
                        )
                    )
                )
                .padding(24.dp)

        ) {

            Column {

                Text(

                    text = bug.title,

                    style = MaterialTheme.typography.headlineMedium,

                    color = Color.White

                )

                Spacer(modifier = Modifier.height(10.dp))

                Surface(

                    color = Color.White.copy(alpha = 0.2f),

                    shape = RoundedCornerShape(50)

                ) {

                    Text(

                        text = displayStatus,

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

        // 🔥 DESCRIPTION CARD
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

                    text = "Bug Description",

                    style = MaterialTheme.typography.titleMedium

                )

                Spacer(modifier = Modifier.height(12.dp))

                Text(
                    text = bug.description,
                    color = Color.Gray
                )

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

            Row(

                modifier = Modifier.padding(20.dp),

                verticalAlignment = Alignment.CenterVertically

            ) {

                Icon(

                    imageVector = if (
                        displayStatus == "ACCEPTED"
                    )
                        Icons.Default.CheckCircle
                    else
                        Icons.Default.BugReport,

                    contentDescription = null,

                    tint = statusColor

                )

                Spacer(modifier = Modifier.width(12.dp))

                Text(

                    text = "Current Status: $displayStatus",

                    color = statusColor,

                    style = MaterialTheme.typography.titleMedium

                )

            }

        }

        Spacer(modifier = Modifier.height(24.dp))

        // 🔥 SUBMIT FIX BUTTON
        if (displayStatus != "ACCEPTED") {

            Button(

                onClick = {

                    showDialog = true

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
                    Icons.Default.Send,
                    contentDescription = null
                )

                Spacer(modifier = Modifier.width(8.dp))

                Text("Submit Fix")

            }

        } else {

            ElevatedCard(

                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),

                colors = CardDefaults.elevatedCardColors(
                    containerColor = Color(0xFFE8F5E9)
                )

            ) {

                Row(

                    modifier = Modifier.padding(18.dp),

                    verticalAlignment = Alignment.CenterVertically

                ) {

                    Icon(
                        Icons.Default.CheckCircle,
                        contentDescription = null,
                        tint = Color(0xFF2E7D32)
                    )

                    Spacer(modifier = Modifier.width(10.dp))

                    Text(
                        "Fix accepted by client",
                        color = Color(0xFF2E7D32)
                    )

                }

            }

        }

        Spacer(modifier = Modifier.height(30.dp))

    }

    // 🔥 FIX SUBMISSION DIALOG
    if (showDialog) {

        var fileUrl by remember {

            mutableStateOf("")

        }

        var refLink by remember {

            mutableStateOf("")

        }

        AlertDialog(

            onDismissRequest = {

                showDialog = false

            },

            title = {

                Text("Submit Bug Fix")

            },

            text = {

                Column {

                    OutlinedTextField(

                        value = fileUrl,

                        onValueChange = {

                            fileUrl = it

                        },

                        label = {

                            Text("File URL")

                        },

                        modifier = Modifier.fillMaxWidth(),

                        shape = RoundedCornerShape(16.dp)

                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    OutlinedTextField(

                        value = refLink,

                        onValueChange = {

                            refLink = it

                        },

                        label = {

                            Text("Reference Link")

                        },

                        modifier = Modifier.fillMaxWidth(),

                        shape = RoundedCornerShape(16.dp)

                    )

                }

            },

            confirmButton = {

                Button(

                    onClick = {

                        if (fileUrl.isNotBlank()) {

                            bugViewModel.submitFixWithFiles(

                                bugId = bug.id,

                                projectId = projectId,

                                freelancerId = bug.freelancerId,

                                fileUrl = fileUrl,

                                referenceLink = refLink

                            )

                            Toast.makeText(

                                context,

                                "Fix submitted",

                                Toast.LENGTH_SHORT

                            ).show()

                            showDialog = false

                        }

                    }

                ) {

                    Text("Submit")

                }

            },

            dismissButton = {

                TextButton(

                    onClick = {

                        showDialog = false

                    }

                ) {

                    Text("Cancel")

                }

            }

        )

    }

}