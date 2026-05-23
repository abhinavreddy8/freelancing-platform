package com.example.freelancing.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CloudUpload
import androidx.compose.material.icons.filled.Link
import androidx.compose.material.icons.filled.UploadFile
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SubmitWorkDialog(

    onDismiss: () -> Unit,

    onSubmit: (String, String) -> Unit

) {

    var fileUrl by remember {

        mutableStateOf("")

    }

    var referenceUrl by remember {

        mutableStateOf("")

    }

    AlertDialog(

        onDismissRequest = onDismiss,

        shape = RoundedCornerShape(30.dp),

        containerColor = Color.White,

        title = {

            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {

                Surface(

                    shape = RoundedCornerShape(16.dp),

                    color = Color(0xFFE8F5E9)

                ) {

                    Box(
                        modifier = Modifier.padding(10.dp)
                    ) {

                        Icon(

                            Icons.Default.UploadFile,

                            contentDescription = null,

                            tint = Color(0xFF2E7D32)

                        )

                    }

                }

                Spacer(modifier = Modifier.width(12.dp))

                Column {

                    Text(

                        text = "Submit Project Work",

                        style =
                            MaterialTheme
                                .typography
                                .titleLarge

                    )

                    Spacer(modifier = Modifier.height(2.dp))

                    Text(
                        text = "Upload your completed work",
                        color = Color.Gray,
                        style =
                            MaterialTheme
                                .typography
                                .bodySmall
                    )

                }

            }

        },

        text = {

            Column {

                // 🔥 FILE URL FIELD
                OutlinedTextField(

                    value = fileUrl,

                    onValueChange = {

                        fileUrl = it

                    },

                    label = {

                        Text("Project File URL")

                    },

                    placeholder = {

                        Text(
                            "Drive / GitHub / ZIP link"
                        )

                    },

                    leadingIcon = {

                        Icon(
                            Icons.Default.CloudUpload,
                            contentDescription = null
                        )

                    },

                    modifier = Modifier.fillMaxWidth(),

                    shape = RoundedCornerShape(18.dp),

                    colors =
                        OutlinedTextFieldDefaults.colors(

                            focusedBorderColor =
                                Color(0xFF2E7D32),

                            unfocusedBorderColor =
                                Color.LightGray

                        )

                )

                Spacer(modifier = Modifier.height(16.dp))

                // 🔥 REFERENCE FIELD
                OutlinedTextField(

                    value = referenceUrl,

                    onValueChange = {

                        referenceUrl = it

                    },

                    label = {

                        Text("Reference URL")

                    },

                    placeholder = {

                        Text(
                            "Live demo / portfolio / docs"
                        )

                    },

                    leadingIcon = {

                        Icon(
                            Icons.Default.Link,
                            contentDescription = null
                        )

                    },

                    modifier = Modifier.fillMaxWidth(),

                    shape = RoundedCornerShape(18.dp),

                    colors =
                        OutlinedTextFieldDefaults.colors(

                            focusedBorderColor =
                                Color(0xFF2E7D32),

                            unfocusedBorderColor =
                                Color.LightGray

                        )

                )

                Spacer(modifier = Modifier.height(18.dp))

                // 🔥 INFO CARD
                Surface(

                    color = Color(0xFFF8FAFC),

                    shape = RoundedCornerShape(18.dp)

                ) {

                    Column(
                        modifier = Modifier.padding(14.dp)
                    ) {

                        Text(

                            text = "Submission Tips",

                            style =
                                MaterialTheme
                                    .typography
                                    .titleSmall,

                            color = Color(0xFF2E7D32)

                        )

                        Spacer(
                            modifier = Modifier.height(6.dp)
                        )

                        Text(
                            text =
                                "• Upload final files only\n" +
                                        "• Include working links\n" +
                                        "• Make sure permissions are public",

                            color = Color.Gray,

                            style =
                                MaterialTheme
                                    .typography
                                    .bodySmall
                        )

                    }

                }

            }

        },

        confirmButton = {

            Button(

                onClick = {

                    if (fileUrl.isNotBlank()) {

                        onSubmit(
                            fileUrl,
                            referenceUrl
                        )

                    }

                },

                modifier = Modifier.height(52.dp),

                shape = RoundedCornerShape(16.dp),

                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF2E7D32)
                )

            ) {

                Icon(
                    Icons.Default.UploadFile,
                    contentDescription = null
                )

                Spacer(modifier = Modifier.width(8.dp))

                Text("Submit Work")

            }

        },

        dismissButton = {

            TextButton(

                onClick = onDismiss

            ) {

                Text(
                    "Cancel",
                    color = Color.Gray
                )

            }

        }

    )

}