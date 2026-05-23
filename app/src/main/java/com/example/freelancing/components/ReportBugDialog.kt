package com.example.freelancing.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.BugReport
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ReportBugDialog(

    onDismiss: () -> Unit,

    onSubmit: (String, String) -> Unit

) {

    var title by remember {

        mutableStateOf("")

    }

    var description by remember {

        mutableStateOf("")

    }

    AlertDialog(

        onDismissRequest = onDismiss,

        shape = RoundedCornerShape(28.dp),

        containerColor = Color.White,

        title = {

            Row {

                Icon(

                    Icons.Default.BugReport,

                    contentDescription = null,

                    tint = Color(0xFFD32F2F)

                )

                Spacer(modifier = Modifier.width(8.dp))

                Text("Report Bug")

            }

        },

        text = {

            Column(

                verticalArrangement =
                    Arrangement.spacedBy(14.dp)

            ) {

                OutlinedTextField(

                    value = title,

                    onValueChange = {

                        title = it

                    },

                    label = {

                        Text("Bug Title")

                    },

                    modifier = Modifier.fillMaxWidth(),

                    shape = RoundedCornerShape(18.dp),

                    colors =
                        OutlinedTextFieldDefaults.colors(

                            focusedBorderColor =
                                Color(0xFFD32F2F)

                        )

                )

                OutlinedTextField(

                    value = description,

                    onValueChange = {

                        description = it

                    },

                    label = {

                        Text("Bug Description")

                    },

                    modifier = Modifier.fillMaxWidth(),

                    minLines = 4,

                    shape = RoundedCornerShape(18.dp),

                    colors =
                        OutlinedTextFieldDefaults.colors(

                            focusedBorderColor =
                                Color(0xFFD32F2F)

                        )

                )

            }

        },

        confirmButton = {

            Button(

                onClick = {

                    onSubmit(
                        title,
                        description
                    )

                },

                shape = RoundedCornerShape(16.dp),

                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFFD32F2F)
                )

            ) {

                Text("Send Report")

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