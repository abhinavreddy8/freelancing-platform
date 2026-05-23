package com.example.freelancing.screens

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.BusinessCenter
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Send
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.freelancing.components.BidDialog
import com.example.freelancing.components.SkillChip
import com.example.freelancing.viewmodel.JobViewModel

@Composable
fun JobDetailsScreen(

    navController: NavController,

    jobId: Int,

    viewModel: JobViewModel =
        androidx.lifecycle.viewmodel.compose.viewModel()

) {

    val job by viewModel.selectedJob.collectAsState()

    var showDialog by remember {

        mutableStateOf(false)

    }

    val bidSuccess by
    viewModel.bidSuccess.collectAsState()

    val bidError by
    viewModel.bidError.collectAsState()

    val context = LocalContext.current

    LaunchedEffect(Unit) {

        viewModel.fetchJobById(jobId)

    }

    LaunchedEffect(bidSuccess) {

        if (bidSuccess) {

            showDialog = false

            Toast.makeText(
                context,
                "Bid placed successfully",
                Toast.LENGTH_SHORT
            ).show()

        }

    }

    LaunchedEffect(bidError) {

        bidError?.let {

            Toast.makeText(
                context,
                it,
                Toast.LENGTH_LONG
            ).show()

        }

    }

    job?.let {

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

                        text = it.title,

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

                                text = "₹${it.budget}",

                                modifier = Modifier.padding(
                                    horizontal = 14.dp,
                                    vertical = 8.dp
                                ),

                                color = Color.White

                            )

                        }

                        Spacer(modifier = Modifier.width(10.dp))

                        Surface(

                            color = Color.White.copy(alpha = 0.2f),

                            shape = RoundedCornerShape(50)

                        ) {

                            Text(

                                text = it.status,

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

                    Row {

                        Icon(
                            Icons.Default.BusinessCenter,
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
                        text = it.description,
                        color = Color.Gray
                    )

                    Spacer(modifier = Modifier.height(18.dp))

                    Text(
                        text = "Deadline: ${it.deadline}",
                        style = MaterialTheme.typography.titleMedium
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
                        text = "Skills Required",
                        style = MaterialTheme.typography.titleMedium
                    )

                    Spacer(modifier = Modifier.height(14.dp))

                    LazyRow {

                        items(it.skills) { skill ->

                            SkillChip(skill)

                            Spacer(
                                modifier = Modifier.width(8.dp)
                            )

                        }

                    }

                }

            }

            Spacer(modifier = Modifier.height(18.dp))

            // 🔥 CLIENT BUTTON
            OutlinedButton(

                onClick = {

                    navController.navigate(
                        "clientProfile/${it.clientId}"
                    )

                },

                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
                    .height(56.dp),

                shape = RoundedCornerShape(18.dp)

            ) {

                Icon(
                    Icons.Default.Person,
                    contentDescription = null
                )

                Spacer(modifier = Modifier.width(8.dp))

                Text("View Client Profile")

            }

            Spacer(modifier = Modifier.height(14.dp))

            // 🔥 PLACE BID BUTTON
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
                    containerColor = Color(0xFF7C3AED)
                )

            ) {

                Icon(
                    Icons.Default.Send,
                    contentDescription = null
                )

                Spacer(modifier = Modifier.width(8.dp))

                Text("Place Bid")

            }

            Spacer(modifier = Modifier.height(30.dp))

        }

        // 🔥 BID DIALOG
        if (showDialog) {

            BidDialog(

                onDismiss = {
                    showDialog = false
                },

                onSubmit = { amount, proposal ->

                    viewModel.placeBid(

                        projectId = it.id,

                        amount = amount,

                        proposal = proposal

                    )

                }

            )

        }

    }

}