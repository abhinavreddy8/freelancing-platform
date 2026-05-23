package com.example.freelancing.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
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
import com.example.freelancing.components.ClientContractCard
import com.example.freelancing.model.ClientContract
import com.example.freelancing.session.SessionManager
import com.example.freelancing.viewmodel.BidViewModel
import com.example.freelancing.viewmodel.JobViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ClientContractsScreen(

    navController: NavController,

    bidViewModel: BidViewModel = viewModel(),

    jobViewModel: JobViewModel = viewModel()

) {

    val bids by bidViewModel.contracts.collectAsState()

    val jobs by jobViewModel.jobs.collectAsState()

    var searchQuery by remember {

        mutableStateOf("")

    }

    LaunchedEffect(Unit) {

        bidViewModel.fetchClientContracts(
            SessionManager.userId
        )

        jobViewModel.fetchJobs()

    }

    // 🔥 FILTER CONTRACTS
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

        // 🔥 TOP HEADER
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

                    text = "Client Contracts",

                    style = MaterialTheme.typography.headlineMedium,

                    color = Color.White

                )

                Spacer(modifier = Modifier.height(6.dp))

                Text(

                    text = "Manage all active freelancer contracts",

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

                Text("Search contracts...")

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

        // 🔥 EMPTY STATE
        if (filteredBids.isEmpty()) {

            Box(

                modifier = Modifier.fillMaxSize(),

                contentAlignment = Alignment.Center

            ) {

                Column(
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {

                    Text(
                        text = "No contracts found",
                        style = MaterialTheme.typography.titleLarge
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = "Accepted freelancer contracts will appear here",
                        color = Color.Gray
                    )

                }

            }

            return@Column

        }

        // 🔥 CONTRACT LIST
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

                val contract = ClientContract(

                    id = bid.id,

                    projectTitle = projectTitle,

                    freelancerName =
                        "Freelancer ${bid.freelancerId}",

                    bidAmount = "₹${bid.bidAmount}",

                    status = bid.status

                )

                ElevatedCard(

                    shape = RoundedCornerShape(24.dp),

                    elevation =
                        CardDefaults.elevatedCardElevation(
                            defaultElevation = 5.dp
                        )

                ) {

                    ClientContractCard(

                        contract = contract,

                        onClick = {

                            navController.navigate(
                                "contractDetails/${bid.projectId}"
                            )

                        },

                        onProfileClick = {

                            navController.navigate(
                                "freelancerProfile/${bid.freelancerId}"
                            )

                        }

                    )

                }

            }

        }

    }

}