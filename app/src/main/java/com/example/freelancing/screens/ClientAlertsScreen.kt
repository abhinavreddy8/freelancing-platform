package com.example.freelancing.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.MonetizationOn
import androidx.compose.material.icons.filled.NotificationsActive
import androidx.compose.material.icons.filled.UploadFile
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.freelancing.viewmodel.NotificationViewModel

@Composable
fun ClientAlertsScreen(
    navController: NavController,
    userId: Int,
    viewModel: NotificationViewModel  // ✅ Pass shared ViewModel, don't create new one
) {

    LaunchedEffect(userId) {
        viewModel.loadNotifications(userId)
    }

    // ✅ Client alert types — all types a client would care about
    val clientAlerts by remember {
        derivedStateOf {
            viewModel.notifications.filter { n ->
                n.type == "SUBMISSION_DONE" ||
                        n.type == "PROJECT_COMPLETED" ||
                        n.type == "NEW_BID"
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
                            Color(0xFF7C3AED),
                            Color(0xFF5B21B6)
                        )
                    )
                )
                .padding(24.dp)
        ) {
            Column {
                Text(
                    text = "Client Alerts",
                    style = MaterialTheme.typography.headlineMedium,
                    color = Color.White
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = "Track freelancer submissions instantly",
                    color = Color.White.copy(alpha = 0.8f)
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // EMPTY STATE
        if (clientAlerts.isEmpty()) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Icon(
                        Icons.Default.NotificationsActive,
                        contentDescription = null,
                        tint = Color.Gray,
                        modifier = Modifier.size(50.dp)
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    Text(
                        "No alerts yet",
                        style = MaterialTheme.typography.titleMedium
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
                items = clientAlerts,
                key = { it.id } // ✅ Stable keys
            ) { n ->

                ElevatedCard(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable {
                            viewModel.markAsRead(n.id)
                            n.referenceId?.let { projectId ->
                                when (n.type) {
                                    "SUBMISSION_DONE" -> {
                                        navController.navigate("submissions/$projectId")
                                    }
                                    "NEW_BID" -> {
                                        navController.navigate("projectBids/$projectId")
                                    }
                                    "PROJECT_COMPLETED" -> {
                                        navController.navigate("clientProjects")
                                    }
                                }
                            }
                        },
                    shape = RoundedCornerShape(24.dp),
                    elevation = CardDefaults.elevatedCardElevation(defaultElevation = 5.dp)
                ) {

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            // ✅ Highlight unread
                            .background(
                                if (!n.isRead) Color(0xFFF5F0FF)
                                else Color.Transparent
                            )
                            .padding(18.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {

                        Surface(
                            shape = RoundedCornerShape(18.dp),
                            color = when (n.type) {
                                "SUBMISSION_DONE"    -> Color(0xFFEDE7F6)
                                "NEW_BID"            -> Color(0xFFE8F5E9)
                                "PROJECT_COMPLETED"  -> Color(0xFFE3F2FD)
                                else                 -> Color(0xFFEDE7F6)
                            }
                        ) {
                            Box(modifier = Modifier.padding(14.dp)) {
                                Icon(
                                    imageVector = when (n.type) {
                                        "SUBMISSION_DONE"    -> Icons.Default.UploadFile
                                        "NEW_BID"            -> Icons.Default.MonetizationOn
                                        "PROJECT_COMPLETED"  -> Icons.Default.CheckCircle
                                        else                 -> Icons.Default.UploadFile
                                    },
                                    contentDescription = null,
                                    tint = when (n.type) {
                                        "SUBMISSION_DONE"    -> Color(0xFF7C3AED)
                                        "NEW_BID"            -> Color(0xFF2E7D32)
                                        "PROJECT_COMPLETED"  -> Color(0xFF1565C0)
                                        else                 -> Color(0xFF7C3AED)
                                    }
                                )
                            }
                        }

                        Spacer(modifier = Modifier.width(16.dp))

                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = n.title,
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = if (!n.isRead) FontWeight.Bold else FontWeight.Normal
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
                                color = Color(0xFF7C3AED),
                                modifier = Modifier.size(10.dp)
                            ) {}
                        }
                    }
                }
            }
        }
    }
}