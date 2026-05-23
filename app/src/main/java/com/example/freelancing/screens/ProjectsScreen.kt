package com.example.freelancing.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.freelancing.components.AddEditProjectDialog
import com.example.freelancing.session.SessionManager
import com.example.freelancing.viewmodel.ProjectViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProjectsScreen(navController: NavController) {

    val viewModel: ProjectViewModel = viewModel()

    var searchQuery by remember { mutableStateOf("") }

    var showDialog by remember { mutableStateOf(false) }

    val projects by viewModel.projects

    LaunchedEffect(Unit) {

        viewModel.loadProjects(
            SessionManager.userId
        )

    }

    val filteredProjects = projects.filter {

        it.title.contains(
            searchQuery,
            ignoreCase = true
        )

    }

    Scaffold(

        containerColor = Color(0xFFF5F7FB),

        floatingActionButton = {

            ExtendedFloatingActionButton(

                onClick = {
                    showDialog = true
                },

                containerColor = Color(0xFF2563EB),

                contentColor = Color.White,

                shape = RoundedCornerShape(18.dp)

            ) {

                Icon(
                    Icons.Default.Add,
                    contentDescription = null
                )

                Spacer(modifier = Modifier.width(6.dp))

                Text("New Project")

            }

        }

    ) { padding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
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
                    .padding(22.dp)
            ) {

                Column {

                    Text(
                        text = "My Projects",
                        style = MaterialTheme.typography.headlineMedium,
                        color = Color.White
                    )

                    Spacer(modifier = Modifier.height(6.dp))

                    Text(
                        text = "Manage your freelance projects easily",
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

            // 🔥 PROJECT LIST
            LazyColumn(

                contentPadding = PaddingValues(
                    start = 16.dp,
                    end = 16.dp,
                    bottom = 100.dp
                ),

                verticalArrangement = Arrangement.spacedBy(14.dp)

            ) {

                items(filteredProjects) { project ->

                    ElevatedCard(

                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable {

                                navController.navigate(
                                    "projectDetails/${project.id}"
                                )

                            },

                        shape = RoundedCornerShape(22.dp),

                        elevation = CardDefaults.elevatedCardElevation(
                            defaultElevation = 5.dp
                        )

                    ) {

                        Column(
                            modifier = Modifier.padding(18.dp)
                        ) {

                            Text(
                                text = project.title,
                                style = MaterialTheme.typography.titleLarge
                            )

                            Spacer(modifier = Modifier.height(8.dp))

                            Text(
                                text = project.description,
                                color = Color.Gray,
                                maxLines = 2
                            )

                            Spacer(modifier = Modifier.height(18.dp))

                            Row(
                                modifier = Modifier.fillMaxWidth(),

                                horizontalArrangement =
                                    Arrangement.SpaceBetween

                            ) {

                                Surface(

                                    color = Color(0xFFE0ECFF),

                                    shape = RoundedCornerShape(12.dp)

                                ) {

                                    Text(

                                        text = "₹${project.budget}",

                                        modifier = Modifier.padding(
                                            horizontal = 14.dp,
                                            vertical = 8.dp
                                        ),

                                        color = Color(0xFF2563EB)

                                    )

                                }

                                Text(
                                    text = project.deadline,
                                    color = Color.Gray
                                )

                            }

                        }

                    }

                }

            }

        }

    }

    // 🔥 ADD PROJECT DIALOG
    if (showDialog) {

        AddEditProjectDialog(

            onDismiss = {
                showDialog = false
            },

            onSubmit = { newProject ->

                viewModel.addProject(

                    newProject,

                    SessionManager.userId

                )

                showDialog = false

            }

        )

    }

}