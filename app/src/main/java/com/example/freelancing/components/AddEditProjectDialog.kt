package com.example.freelancing.components

import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.example.freelancing.model.Project
import com.example.freelancing.session.SessionManager

@Composable
fun AddEditProjectDialog(

    project: Project? = null,

    onDismiss: () -> Unit,

    onSubmit: (Project) -> Unit

) {

    val context = LocalContext.current

    var title by remember {
        mutableStateOf(project?.title ?: "")
    }

    var description by remember {
        mutableStateOf(project?.description ?: "")
    }

    var budget by remember {
        mutableStateOf(
            project?.budget?.toString() ?: ""
        )
    }

    var deadline by remember {
        mutableStateOf(project?.deadline ?: "")
    }

    var skillsInput by remember {

        mutableStateOf(

            project?.skills
                ?.joinToString(", ")
                ?: ""

        )
    }

    AlertDialog(

        onDismissRequest = onDismiss,

        title = {

            Text(

                if(project == null)
                    "Add Project"
                else
                    "Edit Project"

            )

        },

        text = {

            Column {

                // 🔥 TITLE
                OutlinedTextField(

                    value = title,

                    onValueChange = {
                        title = it
                    },

                    label = {
                        Text("Project Title")
                    },

                    modifier = Modifier.fillMaxWidth(),

                    shape = RoundedCornerShape(14.dp),

                    singleLine = true
                )

                Spacer(
                    modifier = Modifier.height(12.dp)
                )

                // 🔥 DESCRIPTION
                OutlinedTextField(

                    value = description,

                    onValueChange = {
                        description = it
                    },

                    label = {
                        Text("Description")
                    },

                    modifier = Modifier.fillMaxWidth(),

                    shape = RoundedCornerShape(14.dp)

                )

                Spacer(
                    modifier = Modifier.height(12.dp)
                )

                // 🔥 BUDGET
                OutlinedTextField(

                    value = budget,

                    onValueChange = {
                        budget = it
                    },

                    label = {
                        Text("Budget")
                    },

                    modifier = Modifier.fillMaxWidth(),

                    shape = RoundedCornerShape(14.dp),

                    singleLine = true
                )

                Spacer(
                    modifier = Modifier.height(12.dp)
                )

                // 🔥 DEADLINE
                OutlinedTextField(

                    value = deadline,

                    onValueChange = {
                        deadline = it
                    },

                    label = {
                        Text("Deadline (YYYY-MM-DD)")
                    },

                    modifier = Modifier.fillMaxWidth(),

                    shape = RoundedCornerShape(14.dp),

                    singleLine = true
                )

                Spacer(
                    modifier = Modifier.height(12.dp)
                )

                // 🔥 SKILLS
                OutlinedTextField(

                    value = skillsInput,

                    onValueChange = {
                        skillsInput = it
                    },

                    label = {
                        Text(
                            "Skills (comma separated)"
                        )
                    },

                    modifier = Modifier.fillMaxWidth(),

                    shape = RoundedCornerShape(14.dp)

                )

            }

        },

        confirmButton = {

            Button(

                onClick = {

                    // ✅ VALIDATION

                    if(title.isBlank()) {

                        Toast.makeText(
                            context,
                            "Enter project title",
                            Toast.LENGTH_SHORT
                        ).show()

                        return@Button
                    }

                    if(description.isBlank()) {

                        Toast.makeText(
                            context,
                            "Enter description",
                            Toast.LENGTH_SHORT
                        ).show()

                        return@Button
                    }

                    if(budget.isBlank()) {

                        Toast.makeText(
                            context,
                            "Enter budget",
                            Toast.LENGTH_SHORT
                        ).show()

                        return@Button
                    }

                    if(deadline.isBlank()) {

                        Toast.makeText(
                            context,
                            "Enter deadline",
                            Toast.LENGTH_SHORT
                        ).show()

                        return@Button
                    }

                    // ✅ STRICT DATE FORMAT
                    val regex =
                        Regex("^\\d{4}-\\d{2}-\\d{2}$")

                    if(!regex.matches(deadline)) {

                        Toast.makeText(
                            context,
                            "Use YYYY-MM-DD format",
                            Toast.LENGTH_SHORT
                        ).show()

                        return@Button
                    }

                    if(skillsInput.isBlank()) {

                        Toast.makeText(
                            context,
                            "Enter skills",
                            Toast.LENGTH_SHORT
                        ).show()

                        return@Button
                    }

                    val skillsList = skillsInput

                        .split(",")

                        .map {
                            it.trim()
                        }

                        .filter {
                            it.isNotEmpty()
                        }

                    val newProject = Project(

                        clientId =
                            SessionManager.userId,

                        title = title,

                        description = description,

                        budget =
                            budget.toDoubleOrNull()
                                ?: 0.0,

                        deadline = deadline,

                        status = "OPEN",

                        selectedFreelancer = null,

                        skills = skillsList

                    )

                    onSubmit(newProject)

                },

                shape = RoundedCornerShape(14.dp)

            ) {

                Text("Save")

            }

        },

        dismissButton = {

            TextButton(
                onClick = onDismiss
            ) {

                Text("Cancel")

            }

        }

    )

}