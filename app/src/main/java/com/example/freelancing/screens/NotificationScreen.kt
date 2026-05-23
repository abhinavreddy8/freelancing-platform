package com.example.freelancing.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.BugReport
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.freelancing.viewmodel.NotificationViewModel

@Composable
fun NotificationScreen(
    navController: NavController,
    viewModel: NotificationViewModel,
    userId: Int
) {

    LaunchedEffect(userId) {
        viewModel.loadNotifications(userId)
    }

    // ✅ FREELANCER notifications only
    // Excludes SUBMISSION_DONE and NEW_BID (those are client-side alerts)
    val freelancerNotifications by remember {
        derivedStateOf {
            viewModel.notifications.filter { n ->
                n.type == "BID_ACCEPTED" ||
                        n.type == "SUBMISSION_ACCEPTED" ||
                        n.type == "BUG_REPORTED" ||
                        n.type == "PROJECT_COMPLETED"
            }
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF5F7FB))
    ) {

        // HEADER
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            Color(0xFF2563EB),
                            Color(0xFF1E40AF)
                        )
                    )
                )
                .padding(24.dp)
        ) {
            Column {
                Text(
                    text = "Notifications",
                    style = MaterialTheme.typography.headlineMedium,
                    color = Color.White
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = "Track all updates and activities",
                    color = Color.White.copy(alpha = 0.8f)
                )
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        // EMPTY STATE
        if (freelancerNotifications.isEmpty()) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Icon(
                        Icons.Default.Notifications,
                        contentDescription = null,
                        tint = Color.Gray,
                        modifier = Modifier.size(50.dp)
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    Text(
                        text = "No notifications yet",
                        style = MaterialTheme.typography.titleMedium,
                        color = Color.Gray
                    )
                }
            }
            return@Column
        }

        // LIST
        LazyColumn(
            contentPadding = PaddingValues(start = 16.dp, end = 16.dp, bottom = 30.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            items(
                items = freelancerNotifications,
                key = { it.id } // ✅ Stable keys prevent recomposition bugs
            ) { n ->

                ElevatedCard(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable {
                            viewModel.markAsRead(n.id)
                            when (n.type) {
                                "BID_ACCEPTED" -> {
                                    navController.navigate("contracts")
                                }
                                "SUBMISSION_ACCEPTED" -> {
                                    navController.navigate("contracts")
                                }
                                "BUG_REPORTED" -> {
                                    n.referenceId?.let {
                                        navController.navigate("bugs/$it")
                                    }
                                }
                                "PROJECT_COMPLETED" -> {
                                    navController.navigate("contracts")
                                }
                            }
                        },
                    shape = RoundedCornerShape(22.dp),
                    elevation = CardDefaults.elevatedCardElevation(defaultElevation = 5.dp)
                ) {

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            // ✅ Highlight unread notifications
                            .background(
                                if (!n.isRead) Color(0xFFF3F0FF)
                                else Color.Transparent
                            )
                            .padding(18.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {

                        Surface(
                            shape = RoundedCornerShape(16.dp),
                            color = when (n.type) {
                                "BID_ACCEPTED"       -> Color(0xFFE8F5E9)
                                "SUBMISSION_ACCEPTED" -> Color(0xFFEDE7F6)
                                "BUG_REPORTED"       -> Color(0xFFFFEBEE)
                                "PROJECT_COMPLETED"  -> Color(0xFFE3F2FD)
                                else                 -> Color.LightGray
                            }
                        ) {
                            Box(modifier = Modifier.padding(12.dp)) {
                                Icon(
                                    imageVector = when (n.type) {
                                        "BID_ACCEPTED"       -> Icons.Default.CheckCircle
                                        "SUBMISSION_ACCEPTED" -> Icons.Default.CheckCircle
                                        "BUG_REPORTED"       -> Icons.Default.BugReport
                                        else                 -> Icons.Default.Notifications
                                    },
                                    contentDescription = null,
                                    tint = when (n.type) {
                                        "BID_ACCEPTED"       -> Color(0xFF2E7D32)
                                        "SUBMISSION_ACCEPTED" -> Color(0xFF6A1B9A)
                                        "BUG_REPORTED"       -> Color(0xFFC62828)
                                        "PROJECT_COMPLETED"  -> Color(0xFF1565C0)
                                        else                 -> Color.DarkGray
                                    }
                                )
                            }
                        }

                        Spacer(modifier = Modifier.width(16.dp))

                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = n.title,
                                style = MaterialTheme.typography.titleMedium,
                                // ✅ Bold unread titles
                                fontWeight = if (!n.isRead)
                                    androidx.compose.ui.text.font.FontWeight.Bold
                                else
                                    androidx.compose.ui.text.font.FontWeight.Normal
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = n.message,
                                color = Color.Gray
                            )
                        }

                        // ✅ Unread dot indicator
                        if (!n.isRead) {
                            Spacer(modifier = Modifier.width(8.dp))
                            Surface(
                                shape = RoundedCornerShape(50),
                                color = Color(0xFF2563EB),
                                modifier = Modifier.size(10.dp)
                            ) {}
                        }
                    }
                }
            }
        }
    }
}