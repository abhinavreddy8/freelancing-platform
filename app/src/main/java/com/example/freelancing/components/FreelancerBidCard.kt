package com.example.freelancing.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Gavel
import androidx.compose.material.icons.filled.KeyboardArrowRight
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.freelancing.model.Bid

@Composable
fun FreelancerBidCard(

    bid: Bid,

    projectTitle: String,

    onClick: () -> Unit

) {

    ElevatedCard(

        modifier = Modifier
            .fillMaxWidth()
            .clickable {

                onClick()

            },

        shape = RoundedCornerShape(24.dp),

        elevation =
            CardDefaults.elevatedCardElevation(
                defaultElevation = 6.dp
            )

    ) {

        Row(

            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),

            verticalAlignment = Alignment.CenterVertically

        ) {

            // 🔥 ICON
            Surface(

                shape = RoundedCornerShape(18.dp),

                color = Color(0xFFEDE7F6)

            ) {

                Box(
                    modifier = Modifier.padding(14.dp)
                ) {

                    Icon(

                        Icons.Default.Gavel,

                        contentDescription = null,

                        tint = Color(0xFF7C3AED)

                    )

                }

            }

            Spacer(modifier = Modifier.width(16.dp))

            // 🔥 CONTENT
            Column(
                modifier = Modifier.weight(1f)
            ) {

                Text(

                    text = projectTitle,

                    style =
                        MaterialTheme
                            .typography
                            .titleMedium

                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(

                    text = "₹${bid.bidAmount}",

                    style =
                        MaterialTheme
                            .typography
                            .headlineSmall,

                    color = Color(0xFF2563EB)

                )

                Spacer(modifier = Modifier.height(10.dp))

                Surface(

                    color = when (bid.status) {

                        "ACCEPTED" ->
                            Color(0xFFE8F5E9)

                        "REJECTED" ->
                            Color(0xFFFFEBEE)

                        else ->
                            Color(0xFFFFF3E0)

                    },

                    shape = RoundedCornerShape(50)

                ) {

                    Text(

                        text = bid.status,

                        modifier = Modifier.padding(
                            horizontal = 14.dp,
                            vertical = 8.dp
                        ),

                        color = when (bid.status) {

                            "ACCEPTED" ->
                                Color(0xFF2E7D32)

                            "REJECTED" ->
                                Color(0xFFD32F2F)

                            else ->
                                Color(0xFFEF6C00)

                        }

                    )

                }

            }

            // 🔥 ARROW
            Icon(

                Icons.Default.KeyboardArrowRight,

                contentDescription = null,

                tint = Color.Gray

            )

        }

    }

}