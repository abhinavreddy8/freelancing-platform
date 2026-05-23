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
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.freelancing.components.JobCard
import com.example.freelancing.viewmodel.JobViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun JobsScreen(

    navController: NavController,

    viewModel: JobViewModel =
        androidx.lifecycle.viewmodel.compose.viewModel()

) {

    var searchQuery by remember {

        mutableStateOf("")

    }

    val jobs by viewModel.jobs.collectAsState()

    val filteredJobs = jobs.filter { job ->

        val titleMatch =
            job.title.contains(
                searchQuery,
                ignoreCase = true
            )

        val descriptionMatch =
            job.description.contains(
                searchQuery,
                ignoreCase = true
            )

        val skillsMatch =
            job.skills.any { skill ->

                skill.contains(
                    searchQuery,
                    ignoreCase = true
                )

            }

        titleMatch ||
                descriptionMatch ||
                skillsMatch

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

                    text = "Find Jobs",

                    style = MaterialTheme.typography.headlineMedium,

                    color = Color.White

                )

                Spacer(modifier = Modifier.height(6.dp))

                Text(

                    text = "Explore freelance opportunities",

                    color = Color.White.copy(alpha = 0.8f)

                )

            }

        }

        Spacer(modifier = Modifier.height(14.dp))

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

                Text(
                    "Search jobs or skills..."
                )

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

        Spacer(modifier = Modifier.height(14.dp))

        // 🔥 JOB LIST
        LazyColumn(

            contentPadding = PaddingValues(
                start = 16.dp,
                end = 16.dp,
                bottom = 30.dp
            ),

            verticalArrangement = Arrangement.spacedBy(14.dp)

        ) {

            items(filteredJobs) { job ->

                JobCard(

                    job = job,

                    onClick = {

                        navController.navigate(
                            "jobDetails/${job.id}"
                        )

                    }

                )

            }

        }

    }

}