package com.example.freelancing.components

import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.freelancing.model.Bid

@Composable
fun BidItemCard(

    bid: Bid,

    projectTitle: String,

    skillMatch: Int,

    onProfileClick: () -> Unit,

    onClick: () -> Unit,

    onAccept: () -> Unit,

    onReject: () -> Unit

) {

    var expanded by remember {

        mutableStateOf(false)

    }

    ElevatedCard(

        modifier = Modifier
            .fillMaxWidth()
            .padding(12.dp)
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

            modifier = Modifier
                .padding(20.dp)
                .animateContentSize()

        ) {

            Text(

                text = projectTitle,

                style = MaterialTheme.typography.titleLarge

            )

            Spacer(modifier = Modifier.height(14.dp))

            // 🔥 FREELANCER
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {

                Surface(

                    shape = RoundedCornerShape(14.dp),

                    color = Color(0xFFE8F0FF),

                    modifier = Modifier.clickable {

                        onProfileClick()

                    }

                ) {

                    Row(
                        modifier = Modifier.padding(
                            horizontal = 12.dp,
                            vertical = 8.dp
                        ),

                        verticalAlignment =
                            Alignment.CenterVertically
                    ) {

                        Icon(

                            Icons.Default.Person,

                            contentDescription = null,

                            tint = Color(0xFF2563EB)

                        )

                        Spacer(
                            modifier = Modifier.width(6.dp)
                        )

                        Text(
                            "Freelancer ${bid.freelancerId}"
                        )

                    }

                }



            }

            Spacer(modifier = Modifier.height(16.dp))

            // 🔥 BID
            Text(

                text = "Bid Amount",

                style = MaterialTheme.typography.labelMedium,

                color = Color.Gray

            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(

                text = "₹${bid.bidAmount}",

                style = MaterialTheme.typography.headlineSmall,

                color = Color(0xFF2563EB)

            )

            Spacer(modifier = Modifier.height(16.dp))

            // 🔥 PROPOSAL
            Text(

                text = "Proposal",

                style = MaterialTheme.typography.titleMedium

            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(

                text = bid.proposal.toString(),

                maxLines =
                    if (expanded)
                        Int.MAX_VALUE
                    else
                        3,

                color = Color.Gray

            )

            Text(

                text =
                    if (expanded)
                        "Show Less"
                    else
                        "Show More",

                color = Color(0xFF2563EB),

                modifier = Modifier
                    .clickable {

                        expanded = !expanded

                    }
                    .padding(top = 6.dp)

            )

            Spacer(modifier = Modifier.height(16.dp))

            // 🔥 STATUS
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

            Spacer(modifier = Modifier.height(20.dp))

            // 🔥 ACTION BUTTONS
            Row(

                modifier = Modifier.fillMaxWidth(),

                horizontalArrangement =
                    Arrangement.spacedBy(12.dp)

            ) {

                Button(

                    onClick = onAccept,

                    modifier = Modifier.weight(1f),

                    shape = RoundedCornerShape(16.dp),

                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF2E7D32)
                    )

                ) {

                    Text("Accept")

                }

                Button(

                    onClick = onReject,

                    modifier = Modifier.weight(1f),

                    shape = RoundedCornerShape(16.dp),

                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFFD32F2F)
                    )

                ) {

                    Text("Reject")

                }

            }

        }

    }

}