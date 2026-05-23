package com.example.freelancing.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun ReviewSection() {

    var expanded by remember {

        mutableStateOf(false)

    }

    ElevatedCard(

        shape = RoundedCornerShape(24.dp),

        elevation =
            CardDefaults.elevatedCardElevation(
                defaultElevation = 5.dp
            )

    ) {

        Column(

            modifier = Modifier.padding(20.dp)

        ) {

            // 🔥 HEADER
            Row(

                modifier = Modifier.fillMaxWidth(),

                verticalAlignment = Alignment.CenterVertically

            ) {

                Icon(

                    Icons.Default.Star,

                    contentDescription = null,

                    tint = Color(0xFFFFB300)

                )

                Spacer(modifier = Modifier.width(8.dp))

                Text(

                    text = "Client Reviews",

                    style =
                        MaterialTheme
                            .typography
                            .titleLarge

                )

                Spacer(modifier = Modifier.weight(1f))

                IconButton(

                    onClick = {

                        expanded = !expanded

                    }

                ) {

                    Icon(

                        imageVector =
                            if (expanded)
                                Icons.Default.KeyboardArrowUp
                            else
                                Icons.Default.KeyboardArrowDown,

                        contentDescription = null,

                        tint = Color.Gray

                    )

                }

            }

            AnimatedVisibility(expanded) {

                Column {

                    Spacer(modifier = Modifier.height(12.dp))

                    ReviewItem(
                        rating = "5",
                        text =
                            "Great client with clear project requirements and fast communication."
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    ReviewItem(
                        rating = "4",
                        text =
                            "Very professional and cooperative during project execution."
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    ReviewItem(
                        rating = "5",
                        text =
                            "Payment released on time. Excellent experience."
                    )

                }

            }

        }

    }

}

@Composable
fun ReviewItem(

    rating: String,

    text: String

) {

    Surface(

        color = Color(0xFFF8FAFC),

        shape = RoundedCornerShape(18.dp)

    ) {

        Column(

            modifier = Modifier.padding(16.dp)

        ) {

            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {

                Icon(

                    Icons.Default.Star,

                    contentDescription = null,

                    tint = Color(0xFFFFB300)

                )

                Spacer(modifier = Modifier.width(6.dp))

                Text(

                    text = "$rating / 5",

                    style =
                        MaterialTheme
                            .typography
                            .titleMedium

                )

            }

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = text,
                color = Color.Gray
            )

        }

    }

}