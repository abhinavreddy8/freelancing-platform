package com.example.freelancing.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.freelancing.viewmodel.ReviewViewModel

@Composable
fun ReviewsScreen(

    userId: Int

) {

    val viewModel: ReviewViewModel =
        viewModel()

    val reviews = viewModel.reviews

    LaunchedEffect(userId) {

        viewModel.fetchReviews(userId)

    }

    Column(

        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF5F7FB))

    ) {

        Text(

            text = "Reviews",

            style = MaterialTheme.typography.headlineMedium,

            fontWeight = FontWeight.Bold,

            modifier = Modifier.padding(16.dp)

        )

        if (reviews.size==0) {

            Box(
                modifier = Modifier.fillMaxSize()
            ) {

                Text(
                    text = "No Reviews Yet",
                    modifier = Modifier.padding(20.dp)
                )

            }

        } else {

            LazyColumn(

                contentPadding = PaddingValues(16.dp),

                verticalArrangement = Arrangement.spacedBy(12.dp)

            ) {

                items(reviews) { review ->

                    ElevatedCard(

                        modifier = Modifier.fillMaxWidth()

                    ) {

                        Column(
                            modifier = Modifier.padding(16.dp)
                        ) {

                            Row {

                                repeat(review.rating) {

                                    Icon(

                                        Icons.Default.Star,

                                        contentDescription = null,

                                        tint = Color(0xFFFFB800)

                                    )

                                }

                            }

                            Spacer(
                                modifier = Modifier.height(8.dp)
                            )

                            Text(
                                text = review.comment
                            )

                            Spacer(
                                modifier = Modifier.height(6.dp)
                            )

                            Text(

                                text =
                                    review.createdAt
                                        ?: "Recently",

                                color = Color.Gray,

                                style =
                                    MaterialTheme
                                        .typography
                                        .bodySmall

                            )

                        }

                    }

                }

            }

        }

    }

}