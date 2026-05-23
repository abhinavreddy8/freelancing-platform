package com.example.freelancing.screens

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Business
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Work
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.freelancing.viewmodel.ClientProfileViewModel
import com.example.freelancing.viewmodel.ReviewViewModel

@Composable
fun ClientProfileScreen(

    userId: Int,

    viewModel: ClientProfileViewModel = viewModel(),

    reviewViewModel: ReviewViewModel = viewModel()

) {

    val profile = viewModel.profile.value

    val reviews = reviewViewModel.reviews

    val context = LocalContext.current

    var showMoreReviews by remember {

        mutableStateOf(false)

    }

    LaunchedEffect(userId) {

        viewModel.loadProfile(userId)

        reviewViewModel.fetchReviews(userId)

    }

    Column(

        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF5F7FB))
            .verticalScroll(rememberScrollState())

    ) {

        if (profile == null) {

            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {

                Text(
                    "Profile Not Created Yet",
                    style = MaterialTheme.typography.headlineSmall
                )

            }

        } else {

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

                    Surface(
                        shape = CircleShape,
                        color = Color.White.copy(alpha = 0.2f)
                    ) {

                        Box(
                            modifier = Modifier.padding(20.dp)
                        ) {

                            Icon(
                                Icons.Default.Business,
                                contentDescription = null,
                                tint = Color.White
                            )

                        }

                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    Text(

                        text =
                            profile.companyName
                                ?: "Company",

                        style =
                            MaterialTheme
                                .typography
                                .headlineMedium,

                        color = Color.White

                    )

                    Spacer(
                        modifier = Modifier.height(6.dp)
                    )

                    Text(

                        text =
                            profile.profession
                                ?: "Client",

                        color = Color.White.copy(alpha = 0.9f)

                    )

                }

            }

            Spacer(modifier = Modifier.height(18.dp))

            // 🔥 INFO CARD
            ElevatedCard(

                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),

                shape = RoundedCornerShape(24.dp)

            ) {

                Column(
                    modifier = Modifier.padding(20.dp)
                ) {

                    ClientInfoRow(
                        icon = Icons.Default.Phone,
                        text = profile.phone
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    ClientInfoRow(
                        icon = Icons.Default.LocationOn,
                        text = profile.address
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    ClientInfoRow(
                        icon = Icons.Default.Work,
                        text =
                            "Projects Posted: ${
                                profile.totalProjectsPosted ?: 0
                            }"
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    ClientInfoRow(
                        icon = Icons.Default.Business,
                        text =
                            "Total Spent: ₹${
                                profile.totalSpent ?: 0
                            }"
                    )

                }

            }

            Spacer(modifier = Modifier.height(18.dp))

            // 🔥 COMPANY DESCRIPTION
            ElevatedCard(

                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),

                shape = RoundedCornerShape(24.dp)

            ) {

                Column(
                    modifier = Modifier.padding(20.dp)
                ) {

                    Text(
                        text = "About Company",
                        style = MaterialTheme.typography.titleMedium
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    Text(
                        text =
                            profile.companyDescription
                                ?: "No description added",

                        color = Color.Gray
                    )

                }

            }

            Spacer(modifier = Modifier.height(18.dp))

            // 🔥 WEBSITE BUTTON
            Button(

                onClick = {

                    if (!profile.website.isNullOrBlank()) {

                        context.startActivity(

                            Intent(
                                Intent.ACTION_VIEW,
                                Uri.parse(profile.website ?: "")
                            )

                        )

                    }

                },

                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
                    .height(56.dp),

                shape = RoundedCornerShape(18.dp),

                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF2563EB)
                )

            ) {

                Icon(
                    Icons.Default.Language,
                    contentDescription = null
                )

                Spacer(modifier = Modifier.width(10.dp))

                Text("Open Website")

            }

            Spacer(modifier = Modifier.height(12.dp))

            // 🔥 LINKEDIN BUTTON
            Button(

                onClick = {

                    if (!profile.linkedinUrl.isNullOrBlank()) {

                        context.startActivity(

                            Intent(
                                Intent.ACTION_VIEW,
                                Uri.parse(profile.linkedinUrl ?: "")
                            )

                        )

                    }

                },

                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
                    .height(56.dp),

                shape = RoundedCornerShape(18.dp),

                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF0A66C2)
                )

            ) {

                Text("Open LinkedIn")

            }

            Spacer(modifier = Modifier.height(12.dp))

            // 🔥 OTHER PROFILE BUTTON
            Button(

                onClick = {

                    if (!profile.otherProfileUrl.isNullOrBlank()) {

                        context.startActivity(

                            Intent(
                                Intent.ACTION_VIEW,
                                Uri.parse(
                                    profile.otherProfileUrl ?: ""
                                )
                            )

                        )

                    }

                },

                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
                    .height(56.dp),

                shape = RoundedCornerShape(18.dp)

            ) {

                Text("Other Profile")

            }

            Spacer(modifier = Modifier.height(24.dp))

            // 🔥 REVIEWS
            Text(

                text = "Reviews",

                style = MaterialTheme.typography.titleLarge,

                modifier = Modifier.padding(horizontal = 16.dp)

            )

            Spacer(modifier = Modifier.height(12.dp))

            Text(

                text = "Total Reviews: ${reviews.size}",

                modifier = Modifier.padding(horizontal = 16.dp),

                color = Color.Gray

            )

            Spacer(modifier = Modifier.height(10.dp))

            if (reviews.isEmpty()) {

                Text(
                    "No Reviews Yet",
                    modifier = Modifier.padding(horizontal = 16.dp)
                )

            } else {

                reviews.take(

                    if (showMoreReviews)
                        reviews.size
                    else
                        2

                ).forEach { review ->

                    ElevatedCard(

                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(
                                horizontal = 16.dp,
                                vertical = 6.dp
                            ),

                        shape = RoundedCornerShape(20.dp)

                    ) {

                        Column(
                            modifier = Modifier.padding(16.dp)
                        ) {

                            Text(
                                "⭐ ${review.rating}/5"
                            )

                            Spacer(
                                modifier = Modifier.height(6.dp)
                            )

                            Text(
                                review.comment ?: ""
                            )

                        }

                    }

                }

                if (reviews.size > 2) {

                    TextButton(

                        onClick = {

                            showMoreReviews =
                                !showMoreReviews

                        },

                        modifier = Modifier.padding(
                            horizontal = 16.dp
                        )

                    ) {

                        Text(

                            if (showMoreReviews)
                                "Show Less"
                            else
                                "Show More"

                        )

                    }

                }

            }

            Spacer(modifier = Modifier.height(30.dp))

        }

    }

}

@Composable
fun ClientInfoRow(

    icon: androidx.compose.ui.graphics.vector.ImageVector,

    text: String?

) {

    Row(
        verticalAlignment = Alignment.CenterVertically
    ) {

        Icon(
            icon,
            contentDescription = null,
            tint = Color(0xFF7C3AED)
        )

        Spacer(modifier = Modifier.width(12.dp))

        Text(
            text = text ?: "Not provided"
        )

    }

}