package com.example.freelancing.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

@Composable
fun TopBar(

    navController: NavController,

    userId: Int,

    isFreelancer: Boolean

) {

    var expanded by remember {

        mutableStateOf(false)

    }

    Surface(

        shadowElevation = 10.dp,

        color = Color.White

    ) {

        Row(

            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Brush.horizontalGradient(
                        colors = listOf(
                            Color(0xFF2563EB),
                            Color(0xFF7C3AED)
                        )
                    )
                )
                .padding(
                    horizontal = 18.dp,
                    vertical = 16.dp
                ),

            verticalAlignment = Alignment.CenterVertically

        ) {

            // 🔥 LOGO
            Surface(

                shape = CircleShape,

                color = Color.White.copy(alpha = 0.18f)

            ) {

                Box(
                    modifier = Modifier.padding(12.dp)
                ) {

                    Text(

                        text = "TN",

                        color = Color.White,

                        fontSize = 18.sp

                    )

                }

            }

            Spacer(modifier = Modifier.width(14.dp))

            // 🔥 APP TITLE
            Column(
                modifier = Modifier.weight(1f)
            ) {

                Text(

                    text = "TalentNest",

                    style = MaterialTheme.typography.headlineSmall,

                    color = Color.White

                )

                Spacer(modifier = Modifier.height(2.dp))

                Text(

                    text =
                        if (isFreelancer)
                            "Freelancer Workspace"
                        else
                            "Client Workspace",

                    style = MaterialTheme.typography.bodySmall,

                    color = Color.White.copy(alpha = 0.8f)

                )

            }

            // 🔥 PROFILE MENU
            Box {

                Icon(

                    imageVector =
                        Icons.Default.AccountCircle,

                    contentDescription = "Profile",

                    tint = Color.White,

                    modifier = Modifier
                        .size(42.dp)
                        .clip(CircleShape)
                        .clickable {

                            expanded = true

                        }

                )

                DropdownMenu(

                    expanded = expanded,

                    onDismissRequest = {

                        expanded = false

                    },

                    shape = RoundedCornerShape(18.dp),

                    containerColor = Color.White

                ) {

                    DropdownMenuItem(

                        text = {

                            Text("View Profile")

                        },

                        onClick = {

                            expanded = false

                            if (isFreelancer) {

                                navController.navigate(
                                    "freelancerProfile/$userId"
                                )

                            } else {

                                navController.navigate(
                                    "clientProfile/$userId"
                                )

                            }

                        }

                    )

                    DropdownMenuItem(

                        text = {

                            Text("Edit Profile")

                        },

                        leadingIcon = {

                            Icon(

                                imageVector =
                                    Icons.Default.Edit,

                                contentDescription = null,

                                tint = Color(0xFF2563EB)

                            )

                        },

                        onClick = {

                            expanded = false

                            if (isFreelancer) {

                                navController.navigate(
                                    "editFreelancerProfile/$userId"
                                )

                            } else {

                                navController.navigate(
                                    "editClientProfile/$userId"
                                )

                            }

                        }

                    )

                }

            }

        }

    }

}