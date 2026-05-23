package com.example.freelancing.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Groups
import androidx.compose.material.icons.filled.KeyboardArrowRight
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
import com.example.freelancing.session.SessionManager
import com.example.freelancing.viewmodel.BidViewModel
import com.example.freelancing.viewmodel.JobViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ClientBidsScreen(

    navController: NavController,

    bidViewModel: BidViewModel = viewModel(),

    jobViewModel: JobViewModel = viewModel()

) {

    val bids by bidViewModel.bids.collectAsState()

    val jobs by jobViewModel.jobs.collectAsState()

    var searchQuery by remember {

        mutableStateOf("")

    }

    LaunchedEffect(Unit) {

        bidViewModel.fetchClientBids(
            SessionManager.userId
        )

        jobViewModel.fetchJobs()

    }

    val projectIds = bids.map {
        it.projectId
    }.distinct()

    val filteredProjectIds = projectIds.filter { projectId ->

        val title = jobs.firstOrNull {

            it.id == projectId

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
                            Color(0xFF2563EB),
                            Color(0xFF1E40AF)
                        )
                    )
                )
                .padding(24.dp)

        ) {

            Column {

                Text(

                    text = "Project Bids",

                    style = MaterialTheme.typography.headlineMedium,

                    color = Color.White

                )

                Spacer(modifier = Modifier.height(6.dp))

                Text(

                    text = "Manage all freelancer bids",

                    color = Color.White.copy(alpha = 0.8f)

                )

            }

        }

        Spacer(modifier = Modifier.height(16.dp))

        // 🔍 SEARCH
        OutlinedTextField(

            value = searchQuery,

            onValueChange = {

                searchQuery = it

            },

            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),

            placeholder = {

                Text("Search projects...")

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

                focusedBorderColor = Color(0xFF2563EB),

                unfocusedBorderColor = Color.LightGray

            )

        )

        Spacer(modifier = Modifier.height(16.dp))

        if (filteredProjectIds.isEmpty()) {

            Box(

                modifier = Modifier.fillMaxSize(),

                contentAlignment = Alignment.Center

            ) {

                Text(
                    "No projects found",
                    style = MaterialTheme.typography.titleMedium
                )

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

            items(filteredProjectIds) { projectId ->

                val projectTitle =
                    jobs.firstOrNull {

                        it.id == projectId

                    }?.title ?: ""

                ElevatedCard(

                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable {

                            navController.navigate(
                                "projectBids/$projectId"
                            )

                        },

                    shape = RoundedCornerShape(24.dp),

                    elevation =
                        CardDefaults.elevatedCardElevation(
                            defaultElevation = 5.dp
                        )

                ) {

                    Row(

                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(20.dp),

                        verticalAlignment = Alignment.CenterVertically

                    ) {

                        Surface(

                            shape = RoundedCornerShape(18.dp),

                            color = Color(0xFFE8F0FF)

                        ) {

                            Box(
                                modifier = Modifier.padding(14.dp)
                            ) {

                                Icon(
                                    Icons.Default.Groups,
                                    contentDescription = null,
                                    tint = Color(0xFF2563EB)
                                )

                            }

                        }

                        Spacer(modifier = Modifier.width(16.dp))

                        Column(
                            modifier = Modifier.weight(1f)
                        ) {

                            Text(

                                text = projectTitle,

                                style =
                                    MaterialTheme
                                        .typography
                                        .titleMedium

                            )

                            Spacer(
                                modifier = Modifier.height(4.dp)
                            )

                            Text(
                                "Tap to view freelancer bids",
                                color = Color.Gray
                            )

                        }

                        Icon(
                            Icons.Default.KeyboardArrowRight,
                            contentDescription = null,
                            tint = Color.Gray
                        )

                    }

                }

            }

        }

    }

}