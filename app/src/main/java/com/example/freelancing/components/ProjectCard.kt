package com.example.freelancing.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.Work
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.freelancing.model.Project

@Composable
fun ProjectCard(

    project: Project,

    onClick: () -> Unit

) {

    ElevatedCard(

        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 12.dp, vertical = 8.dp)
            .clickable {

                onClick()

            },

        shape = RoundedCornerShape(24.dp),

        elevation =
            CardDefaults.elevatedCardElevation(
                defaultElevation = 6.dp
            )

    ) {

        Column(

            modifier = Modifier.padding(20.dp)

        ) {

            // 🔥 TOP ROW
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {

                Surface(

                    shape = RoundedCornerShape(16.dp),

                    color = Color(0xFFE8F0FF)

                ) {

                    Box(
                        modifier = Modifier.padding(12.dp)
                    ) {

                        Icon(

                            Icons.Default.Work,

                            contentDescription = null,

                            tint = Color(0xFF2563EB)

                        )

                    }

                }

                Spacer(modifier = Modifier.width(14.dp))

                Column(
                    modifier = Modifier.weight(1f)
                ) {

                    Text(

                        text =
                            project.title
                                ?: "Untitled Project",

                        style =
                            MaterialTheme
                                .typography
                                .titleLarge

                    )

                    Spacer(
                        modifier = Modifier.height(4.dp)
                    )

                    Text(
                        text = "Active Project",
                        color = Color.Gray
                    )

                }

                Icon(

                    Icons.Default.KeyboardArrowRight,

                    contentDescription = null,

                    tint = Color.Gray

                )

            }

            Spacer(modifier = Modifier.height(18.dp))

            // 🔥 DESCRIPTION
            Text(

                text =
                    project.description
                        ?: "No description available",

                style =
                    MaterialTheme
                        .typography
                        .bodyMedium,

                color = Color.DarkGray

            )

            Spacer(modifier = Modifier.height(18.dp))

            // 🔥 BUDGET
            Text(

                text = "Project Budget",

                style = MaterialTheme.typography.labelMedium,

                color = Color.Gray

            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(

                text = "₹${project.budget}",

                style =
                    MaterialTheme
                        .typography
                        .headlineSmall,

                color = Color(0xFF2563EB)

            )

            Spacer(modifier = Modifier.height(16.dp))

            // 🔥 DEADLINE
            Surface(

                color = Color(0xFFFFF3E0),

                shape = RoundedCornerShape(50)

            ) {

                Text(

                    text =
                        "Deadline: ${
                            project.deadline
                                ?: "Not set"
                        }",

                    modifier = Modifier.padding(
                        horizontal = 14.dp,
                        vertical = 8.dp
                    ),

                    color = Color(0xFFEF6C00)

                )

            }

            Spacer(modifier = Modifier.height(18.dp))

            // 🔥 SKILLS
            val skills = project.skills ?: emptyList()

            if (skills.isNotEmpty()) {

                Text(

                    text = "Required Skills",

                    style =
                        MaterialTheme
                            .typography
                            .titleMedium

                )

                Spacer(modifier = Modifier.height(10.dp))

                LazyRow {

                    items(skills) { skill ->

                        SkillChip(
                            skill ?: ""
                        )

                        Spacer(
                            modifier = Modifier.width(8.dp)
                        )

                    }

                }

            }

        }

    }

}