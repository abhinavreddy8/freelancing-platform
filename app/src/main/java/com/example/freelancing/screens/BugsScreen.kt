package com.example.freelancing.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.BugReport
import androidx.compose.material.icons.filled.ErrorOutline
import androidx.compose.material.icons.filled.KeyboardArrowRight
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.freelancing.viewmodel.BugViewModel

@Composable
fun BugsScreen(

    navController: NavController,

    projectId: Int,

    viewModel: BugViewModel = viewModel()

) {

    val bugs by viewModel.bugs.collectAsState()

    val isLoading by viewModel.isLoading.collectAsState()

    val error by viewModel.error.collectAsState()

    LaunchedEffect(projectId) {

        viewModel.fetchBugs(projectId)

    }

    when {

        isLoading -> {

            Box(

                modifier = Modifier.fillMaxSize(),

                contentAlignment = Alignment.Center

            ) {

                CircularProgressIndicator()

            }

        }

        error != null -> {

            Box(

                modifier = Modifier.fillMaxSize(),

                contentAlignment = Alignment.Center

            ) {

                Column(
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {

                    Icon(

                        Icons.Default.ErrorOutline,

                        contentDescription = null,

                        tint = Color.Red,

                        modifier = Modifier.size(50.dp)

                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    Text(
                        text = "Error: $error"
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    Button(

                        onClick = {

                            viewModel.fetchBugs(projectId)

                        }

                    ) {

                        Text("Retry")

                    }

                }

            }

        }

        bugs.isEmpty() -> {

            Box(

                modifier = Modifier.fillMaxSize(),

                contentAlignment = Alignment.Center

            ) {

                Column(
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {

                    Icon(

                        Icons.Default.BugReport,

                        contentDescription = null,

                        tint = Color.Gray,

                        modifier = Modifier.size(60.dp)

                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    Text(
                        text = "No bugs reported",
                        style = MaterialTheme.typography.titleMedium
                    )

                }

            }

        }

        else -> {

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
                                    Color(0xFFD32F2F),
                                    Color(0xFFB71C1C)
                                )
                            )
                        )
                        .padding(24.dp)

                ) {

                    Column {

                        Text(

                            text = "Bug Reports",

                            style = MaterialTheme.typography.headlineMedium,

                            color = Color.White

                        )

                        Spacer(modifier = Modifier.height(6.dp))

                        Text(

                            text = "Track all reported project issues",

                            color = Color.White.copy(alpha = 0.8f)

                        )

                    }

                }

                Spacer(modifier = Modifier.height(14.dp))

                LazyColumn(

                    contentPadding = PaddingValues(
                        start = 16.dp,
                        end = 16.dp,
                        bottom = 30.dp
                    ),

                    verticalArrangement = Arrangement.spacedBy(14.dp)

                ) {

                    items(bugs) { bug ->

                        ElevatedCard(

                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable {

                                    navController.navigate(
                                        "bugDetails/${bug.id}/$projectId"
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
                                    .padding(18.dp),

                                verticalAlignment =
                                    Alignment.CenterVertically

                            ) {

                                Surface(

                                    shape = RoundedCornerShape(18.dp),

                                    color = Color(0xFFFFEBEE)

                                ) {

                                    Box(
                                        modifier = Modifier.padding(14.dp)
                                    ) {

                                        Icon(

                                            Icons.Default.BugReport,

                                            contentDescription = null,

                                            tint = Color(0xFFD32F2F)

                                        )

                                    }

                                }

                                Spacer(modifier = Modifier.width(16.dp))

                                Column(
                                    modifier = Modifier.weight(1f)
                                ) {

                                    Text(

                                        text = bug.title,

                                        style =
                                            MaterialTheme
                                                .typography
                                                .titleMedium

                                    )

                                    Spacer(
                                        modifier = Modifier.height(6.dp)
                                    )

                                    Surface(

                                        color = when (bug.status) {

                                            "ACCEPTED" ->
                                                Color(0xFFE8F5E9)

                                            "BUG" ->
                                                Color(0xFFFFEBEE)

                                            else ->
                                                Color(0xFFFFF3E0)

                                        },

                                        shape = RoundedCornerShape(50)

                                    ) {

                                        Text(

                                            text = bug.status,

                                            modifier = Modifier.padding(
                                                horizontal = 12.dp,
                                                vertical = 6.dp
                                            ),

                                            color = when (bug.status) {

                                                "ACCEPTED" ->
                                                    Color(0xFF2E7D32)

                                                "BUG" ->
                                                    Color(0xFFD32F2F)

                                                else ->
                                                    Color(0xFFEF6C00)

                                            }

                                        )

                                    }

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

    }

}