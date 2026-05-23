package com.example.freelancing.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.freelancing.components.AddEditProjectDialog
import com.example.freelancing.session.SessionManager
import com.example.freelancing.viewmodel.ProjectViewModel

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ProjectDetailScreen(

    projectId: Int,

    navController: NavController,

    viewModel: ProjectViewModel = viewModel()

) {

    val project = viewModel.selectedProject.value

    var showEdit by remember { mutableStateOf(false) }

    var showDeleteDialog by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {

        viewModel.loadProjectById(projectId)

    }

    if (project == null) {

        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = androidx.compose.ui.Alignment.Center
        ) {

            CircularProgressIndicator()

        }

        return

    }

    val skills = project.skills ?: emptyList()

    LazyColumn(

        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF5F7FB))
            .padding(16.dp),

        verticalArrangement = Arrangement.spacedBy(16.dp)

    ) {

        // 🔥 MAIN CARD
        item {

            ElevatedCard(
                shape = RoundedCornerShape(24.dp)
            ) {

                Column(
                    modifier = Modifier.padding(20.dp)
                ) {

                    Text(
                        text = project.title,
                        style = MaterialTheme.typography.headlineSmall
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    Text(
                        text = project.description,
                        color = Color.Gray
                    )

                    Spacer(modifier = Modifier.height(20.dp))

                    Row(
                        horizontalArrangement =
                            Arrangement.spacedBy(10.dp)
                    ) {

                        Surface(
                            color = Color(0xFFE0ECFF),
                            shape = RoundedCornerShape(14.dp)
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

                        Surface(
                            color = Color(0xFFE8F5E9),
                            shape = RoundedCornerShape(14.dp)
                        ) {

                            Text(
                                text = project.deadline,

                                modifier = Modifier.padding(
                                    horizontal = 14.dp,
                                    vertical = 8.dp
                                ),

                                color = Color(0xFF2E7D32)
                            )

                        }

                    }

                }

            }

        }

        // 🔥 SKILLS CARD
        item {

            ElevatedCard(
                shape = RoundedCornerShape(24.dp)
            ) {

                Column(
                    modifier = Modifier.padding(18.dp)
                ) {

                    Text(
                        text = "Required Skills",
                        style = MaterialTheme.typography.titleMedium
                    )

                    Spacer(modifier = Modifier.height(14.dp))

                    FlowRow(

                        horizontalArrangement =
                            Arrangement.spacedBy(8.dp),

                        verticalArrangement =
                            Arrangement.spacedBy(8.dp)

                    ) {

                        skills.forEach { skill ->

                            Surface(

                                color = Color(0xFFEEF2FF),

                                shape = RoundedCornerShape(50)

                            ) {

                                Text(

                                    text = skill,

                                    modifier = Modifier.padding(
                                        horizontal = 14.dp,
                                        vertical = 8.dp
                                    ),

                                    color = Color(0xFF4338CA)

                                )

                            }

                        }

                    }

                }

            }

        }

        // 🔥 EDIT BUTTON
        item {

            Button(

                onClick = {
                    showEdit = true
                },

                modifier = Modifier
                    .fillMaxWidth()
                    .height(58.dp),

                shape = RoundedCornerShape(18.dp),

                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF2563EB)
                )

            ) {

                Text("Edit Project")

            }

        }

        // 🔥 DELETE BUTTON
        item {

            Button(

                onClick = {
                    showDeleteDialog = true
                },

                modifier = Modifier
                    .fillMaxWidth()
                    .height(58.dp),

                shape = RoundedCornerShape(18.dp),

                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFFD32F2F)
                )

            ) {

                Text("Delete Project")

            }

        }

        // 🔥 SUBMISSIONS BUTTON
        item {

            Button(

                onClick = {

                    navController.navigate(
                        "submissions/${project.id}"
                    )

                },

                modifier = Modifier
                    .fillMaxWidth()
                    .height(58.dp),

                shape = RoundedCornerShape(18.dp),

                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF7C3AED)
                )

            ) {

                Text("View Submissions")

            }

        }

    }

    // 🔥 EDIT DIALOG
    if (showEdit) {

        AddEditProjectDialog(

            project = project,

            onDismiss = {
                showEdit = false
            },

            onSubmit = { updatedProject ->

                viewModel.updateProject(

                    project.id!!,

                    updatedProject,

                    SessionManager.userId

                )

                showEdit = false

            }

        )

    }

    // 🔥 DELETE DIALOG
    if (showDeleteDialog) {

        AlertDialog(

            onDismissRequest = {
                showDeleteDialog = false
            },

            title = {
                Text("Delete Project")
            },

            text = {
                Text("Are you sure you want to delete this project?")
            },

            confirmButton = {

                Button(

                    onClick = {

                        viewModel.deleteProject(

                            project.id!!,

                            SessionManager.userId

                        ) {

                            showDeleteDialog = false

                            navController.popBackStack()

                        }

                    },

                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.Red
                    )

                ) {

                    Text("Delete")

                }

            },

            dismissButton = {

                TextButton(

                    onClick = {
                        showDeleteDialog = false
                    }

                ) {

                    Text("Cancel")

                }

            }

        )

    }

}