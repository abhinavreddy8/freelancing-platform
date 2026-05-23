package com.example.freelancing.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Gavel
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.freelancing.components.FreelancerBidCard
import com.example.freelancing.session.SessionManager
import com.example.freelancing.viewmodel.BidViewModel
import com.example.freelancing.viewmodel.JobViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BidsScreen(

    navController: NavController,

    viewModel: BidViewModel = viewModel(),

    jobViewModel: JobViewModel = viewModel()

) {

    val bids by viewModel.bids.collectAsState()

    val jobs by jobViewModel.jobs.collectAsState()

    var searchQuery by remember {

        mutableStateOf("")

    }

    LaunchedEffect(Unit) {

        viewModel.fetchFreelancerBids(
            SessionManager.userId
        )

        jobViewModel.fetchJobs()

    }

    val filteredBids = bids.filter { bid ->

        val title = jobs.firstOrNull {

            it.id == bid.projectId

        }?.title ?: ""

        title.contains(
            searchQuery,
            ignoreCase = true
        )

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
                            Color(0xFF7C3AED),
                            Color(0xFF5B21B6)
                        )
                    )
                )
                .padding(24.dp)

        ) {

            Column {

                Text(

                    text = "My Bids",

                    style = MaterialTheme.typography.headlineMedium,

                    color = Color.White

                )

                Spacer(modifier = Modifier.height(6.dp))

                Text(

                    text = "Track all your submitted proposals",

                    color = Color.White.copy(alpha = 0.8f)

                )

            }

        }

        Spacer(modifier = Modifier.height(16.dp))

        // 🔍 SEARCH BAR
        OutlinedTextField(

            value = searchQuery,

            onValueChange = {

                searchQuery = it

            },

            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),

            placeholder = {

                Text("Search bids...")

            },

            leadingIcon = {

                Icon(
                    Icons.Default.Search,
                    contentDescription = null
                )

            },

            singleLine = true,

            shape = RoundedCornerShape(18.dp),

            colors = OutlinedTextFieldDefaults.colors(

                focusedBorderColor = Color(0xFF7C3AED),

                unfocusedBorderColor = Color.LightGray

            )

        )

        Spacer(modifier = Modifier.height(16.dp))

        if (filteredBids.isEmpty()) {

            Box(

                modifier = Modifier.fillMaxSize(),

                contentAlignment = Alignment.Center

            ) {

                Column(
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {

                    Icon(

                        Icons.Default.Gavel,

                        contentDescription = null,

                        tint = Color.Gray,

                        modifier = Modifier.size(55.dp)

                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    Text(
                        "No bids found",
                        style = MaterialTheme.typography.titleMedium
                    )

                }

            }

            return@Column

        }

        LazyColumn(

            contentPadding = PaddingValues(
                start = 16.dp,
                end = 16.dp,
                bottom = 30.dp
            ),

            verticalArrangement = Arrangement.spacedBy(14.dp)

        ) {

            items(filteredBids) { bid ->

                val projectTitle =
                    jobs.firstOrNull {

                        it.id == bid.projectId

                    }?.title ?: ""

                ElevatedCard(

                    shape = RoundedCornerShape(24.dp),

                    elevation =
                        CardDefaults.elevatedCardElevation(
                            defaultElevation = 5.dp
                        )

                ) {

                    FreelancerBidCard(

                        bid = bid,

                        projectTitle = projectTitle,

                        onClick = {

                            navController.navigate(
                                "bidDetails/${bid.id}/${bid.projectId}"
                            )

                        }

                    )

                }

            }

        }

    }

}