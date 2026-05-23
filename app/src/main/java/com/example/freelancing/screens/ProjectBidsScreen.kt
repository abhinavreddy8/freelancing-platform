package com.example.freelancing.screens

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Groups
import androidx.compose.material.icons.filled.Sort
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.freelancing.components.BidItemCard
import com.example.freelancing.viewmodel.BidViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProjectBidsScreen(

    projectId: Int,

    navController: NavController,

    viewModel: BidViewModel = viewModel()

) {

    val bids by viewModel.projectBids.collectAsState()

    val generatedTeams by
    viewModel.generatedTeams.collectAsState()

    var selectedFilter by remember {

        mutableStateOf("Default")

    }

    var expanded by remember {

        mutableStateOf(false)

    }

    var teamSize by remember {

        mutableStateOf("")

    }

    val context =
        androidx.compose.ui.platform.LocalContext.current

    LaunchedEffect(projectId) {

        viewModel.fetchBidsByProject(projectId)

    }

    val filteredBids = when (

        selectedFilter

    ) {

        "Sort on Bids" -> {

            bids.sortedBy {
                it.bidAmount
            }

        }

        else -> {

            bids.sortedBy {
                it.id
            }

        }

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

                    text = "Manage freelancers and AI teams",

                    color = Color.White.copy(alpha = 0.8f)

                )

            }

        }

        Spacer(modifier = Modifier.height(14.dp))

        // 🔥 FILTER SECTION
        Row(

            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),

            horizontalArrangement =
                Arrangement.SpaceBetween,

            verticalAlignment = Alignment.CenterVertically

        ) {

            Text(
                text = "Filter Options",
                style = MaterialTheme.typography.titleMedium
            )

            Box {

                FilledTonalButton(

                    onClick = {
                        expanded = true
                    },

                    shape = MaterialTheme.shapes.large

                ) {

                    Icon(
                        Icons.Default.Tune,
                        contentDescription = null
                    )

                    Spacer(modifier = Modifier.width(6.dp))

                    Text(selectedFilter)

                }

                DropdownMenu(

                    expanded = expanded,

                    onDismissRequest = {

                        expanded = false

                    }

                ) {

                    DropdownMenuItem(

                        text = {
                            Text("Default")
                        },

                        onClick = {

                            selectedFilter =
                                "Default"

                            expanded = false

                        }

                    )

                    DropdownMenuItem(

                        text = {
                            Text("Sort on Bids")
                        },

                        onClick = {

                            selectedFilter =
                                "Sort on Bids"

                            expanded = false

                        }

                    )

                    DropdownMenuItem(

                        text = {
                            Text("AI Recommended")
                        },

                        onClick = {

                            selectedFilter =
                                "AI Recommended"

                            expanded = false

                        }

                    )

                    DropdownMenuItem(

                        text = {
                            Text("Team Formation")
                        },

                        onClick = {

                            selectedFilter =
                                "Team Formation"

                            expanded = false

                        }

                    )

                }

            }

        }

        Spacer(modifier = Modifier.height(16.dp))

        // 🔥 TEAM GENERATION
        if (selectedFilter == "Team Formation") {

            ElevatedCard(

                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),

                elevation = CardDefaults.elevatedCardElevation(
                    defaultElevation = 5.dp
                )

            ) {

                Column(
                    modifier = Modifier.padding(18.dp)
                ) {

                    Row(
                        verticalAlignment =
                            Alignment.CenterVertically
                    ) {

                        Icon(
                            Icons.Default.Groups,
                            contentDescription = null,
                            tint = Color(0xFF2563EB)
                        )

                        Spacer(modifier = Modifier.width(8.dp))

                        Text(
                            text = "AI Team Generator",
                            style = MaterialTheme.typography.titleMedium
                        )

                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    OutlinedTextField(

                        value = teamSize,

                        onValueChange = {
                            teamSize = it
                        },

                        label = {
                            Text("Enter Team Size")
                        },

                        modifier = Modifier.fillMaxWidth()

                    )

                    Spacer(modifier = Modifier.height(14.dp))

                    Button(

                        onClick = {

                            val size =
                                teamSize.toIntOrNull() ?: 0

                            if (size > 0) {

                                viewModel.generateTeams(
                                    projectId,
                                    size
                                )

                            }

                        },

                        modifier = Modifier
                            .fillMaxWidth()
                            .height(54.dp),

                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(0xFF2563EB)
                        )

                    ) {

                        Text("Generate Teams")

                    }

                }

            }

            Spacer(modifier = Modifier.height(16.dp))

        }

        // 🔥 LIST
        LazyColumn(

            contentPadding = PaddingValues(
                start = 16.dp,
                end = 16.dp,
                bottom = 30.dp
            ),

            verticalArrangement = Arrangement.spacedBy(14.dp)

        ) {

            if (selectedFilter == "Team Formation") {

                generatedTeams.forEachIndexed {

                        index,
                        team ->

                    item {

                        ElevatedCard {

                            Row(

                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(16.dp),

                                verticalAlignment =
                                    Alignment.CenterVertically

                            ) {

                                Icon(
                                    Icons.Default.Groups,
                                    contentDescription = null,
                                    tint = Color(0xFF2563EB)
                                )

                                Spacer(modifier = Modifier.width(10.dp))

                                Text(
                                    text = team.team_name,
                                    style = MaterialTheme.typography.titleLarge
                                )

                            }

                        }

                    }

                    items(
                        items = team.members,
                        key = {
                            "${index}_${it.bid_id}"
                        }
                    ) { member ->

                        val bid = bids.find {
                            it.id == member.bid_id
                        }

                        if (bid != null) {

                            BidItemCard(

                                bid = bid,

                                projectTitle =
                                    "Project $projectId",

                                skillMatch = 95,

                                onProfileClick = {

                                    navController.navigate(
                                        "freelancerProfile/${bid.freelancerId}"
                                    )

                                },

                                onClick = {},

                                onAccept = {

                                    viewModel.acceptBid(
                                        projectId,
                                        bid
                                    )

                                    Toast.makeText(
                                        context,
                                        "Accepted ✅",
                                        Toast.LENGTH_SHORT
                                    ).show()

                                },

                                onReject = {

                                    viewModel.rejectBid(
                                        projectId,
                                        bid.id
                                    )

                                    Toast.makeText(
                                        context,
                                        "Rejected ❌",
                                        Toast.LENGTH_SHORT
                                    ).show()

                                }

                            )

                        }

                    }

                }

            } else {

                items(
                    items = filteredBids,
                    key = { it.id }
                ) { bid ->

                    BidItemCard(

                        bid = bid,

                        projectTitle =
                            "Project $projectId",

                        skillMatch = 80,

                        onProfileClick = {

                            navController.navigate(
                                "freelancerProfile/${bid.freelancerId}"
                            )

                        },

                        onClick = {},

                        onAccept = {

                            viewModel.acceptBid(
                                projectId,
                                bid
                            )

                            Toast.makeText(
                                context,
                                "Accepted ✅",
                                Toast.LENGTH_SHORT
                            ).show()

                        },

                        onReject = {

                            viewModel.rejectBid(
                                projectId,
                                bid.id
                            )

                            Toast.makeText(
                                context,
                                "Rejected ❌",
                                Toast.LENGTH_SHORT
                            ).show()

                        }

                    )

                }

            }

        }

    }

}