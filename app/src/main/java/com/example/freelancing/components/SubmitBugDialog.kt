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
fun SubmitBugDialog(

    onDismiss: () -> Unit,

    onSubmit: (String, String) -> Unit

) {

    var fileUrl by remember {

        mutableStateOf("")

    }

    var refUrl by remember {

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

                Text("Submit Bug Fix")

            }

        },

        text = {

            Column(

                verticalArrangement =
                    Arrangement.spacedBy(14.dp)

            ) {

                OutlinedTextField(

                    value = fileUrl,

                    onValueChange = {

                        fileUrl = it

                    },

                    label = {

                        Text("File URL")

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

                    value = refUrl,

                    onValueChange = {

                        refUrl = it

                    },

                    label = {

                        Text("Reference URL")

                    },

                    modifier = Modifier.fillMaxWidth(),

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
                        fileUrl,
                        refUrl
                    )

                },

                shape = RoundedCornerShape(16.dp),

                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFFD32F2F)
                )

            ) {

                Text("Submit Fix")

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