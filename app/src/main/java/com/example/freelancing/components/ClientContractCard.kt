package com.example.freelancing.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.WorkOutline
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.freelancing.model.ClientContract

@Composable
fun ClientContractCard(

    contract: ClientContract,

    onClick: () -> Unit,

    onProfileClick: () -> Unit

) {

    ElevatedCard(

        modifier = Modifier
            .fillMaxWidth()
            .clickable {

                //onClick()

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

            // 🔥 PROFILE SECTION
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {

                Surface(

                    shape = CircleShape,

                    color = Color(0xFFE8F0FF),

                    modifier = Modifier.clickable {

                        onProfileClick()

                    }

                ) {

                    Box(
                        modifier = Modifier.padding(12.dp)
                    ) {

                        Icon(

                            Icons.Default.Person,

                            contentDescription = null,

                            tint = Color(0xFF2563EB)

                        )

                    }

                }

                Spacer(modifier = Modifier.width(12.dp))

                Column {

                    Text(

                        text = contract.freelancerName,

                        style =
                            MaterialTheme
                                .typography
                                .titleMedium

                    )

                    Spacer(
                        modifier = Modifier.height(4.dp)
                    )

                    Text(
                        "Freelancer",
                        color = Color.Gray
                    )

                }

            }

            Spacer(modifier = Modifier.height(18.dp))

            // 🔥 PROJECT
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {

                Icon(

                    Icons.Default.WorkOutline,

                    contentDescription = null,

                    tint = Color(0xFF7C3AED)

                )

                Spacer(modifier = Modifier.width(8.dp))

                Text(

                    text = contract.projectTitle,

                    style =
                        MaterialTheme
                            .typography
                            .titleMedium

                )

            }

            Spacer(modifier = Modifier.height(16.dp))

            // 🔥 BID AMOUNT
            Text(

                text = "Contract Amount",

                style = MaterialTheme.typography.labelMedium,

                color = Color.Gray

            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(

                text = contract.bidAmount,

                style =
                    MaterialTheme
                        .typography
                        .headlineSmall,

                color = Color(0xFF2563EB)

            )

            Spacer(modifier = Modifier.height(16.dp))

            // 🔥 STATUS CHIP
            Surface(

                color = when (contract.status) {

                    "IN_PROGRESS" ->
                        Color(0xFFE8F0FF)

                    "SUBMITTED" ->
                        Color(0xFFFFF3E0)

                    "COMPLETED" ->
                        Color(0xFFE8F5E9)

                    else ->
                        Color(0xFFF3F4F6)

                },

                shape = RoundedCornerShape(50)

            ) {

                Text(

                    text = contract.status,

                    modifier = Modifier.padding(
                        horizontal = 14.dp,
                        vertical = 8.dp
                    ),

                    color = when (contract.status) {

                        "IN_PROGRESS" ->
                            Color(0xFF2563EB)

                        "SUBMITTED" ->
                            Color(0xFFEF6C00)

                        "COMPLETED" ->
                            Color(0xFF2E7D32)

                        else ->
                            Color.DarkGray

                    }

                )

            }

        }

    }

}