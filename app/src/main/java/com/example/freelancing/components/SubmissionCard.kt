package com.example.freelancing.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.freelancing.model.Submission

@Composable
fun SubmissionCard(

    submission: Submission,

    onClick: () -> Unit,

    onProfileClick: (Int) -> Unit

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

            // 👤 Freelancer
            Row(

                modifier = Modifier
                    .fillMaxWidth()
                    .clickable {

                        onProfileClick(
                            submission.freelancerId
                        )

                    }

            ) {

                Text(text = "👤")

                Spacer(
                    modifier = Modifier.width(10.dp)
                )

                Text(

                    text =
                        "Freelancer ID: ${
                            submission.freelancerId
                        }",

                    style =
                        MaterialTheme
                            .typography
                            .titleMedium

                )

            }

            Spacer(
                modifier = Modifier.height(16.dp)
            )

            // 📁 PROJECT ID
            Text(

                text =
                    "Project ID: ${
                        submission.projectId
                    }",

                style =
                    MaterialTheme
                        .typography
                        .bodyLarge

            )

            Spacer(
                modifier = Modifier.height(10.dp)
            )

            // 📊 STATUS
            Surface(

                color = Color(0xFFE8F5E9),

                shape = RoundedCornerShape(50)

            ) {

                Text(

                    text =
                        "Status: ${
                            submission.status
                                ?: "PENDING"
                        }",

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