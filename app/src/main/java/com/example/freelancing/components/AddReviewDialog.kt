package com.example.freelancing.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddReviewDialog(

    onDismiss: () -> Unit,

    onSubmit: (Int, String) -> Unit

) {

    var rating by remember {

        mutableStateOf("")

    }

    var comment by remember {

        mutableStateOf("")

    }

    AlertDialog(

        onDismissRequest = onDismiss,

        shape = RoundedCornerShape(28.dp),

        containerColor = Color.White,

        title = {

            Row {

                Icon(

                    Icons.Default.Star,

                    contentDescription = null,

                    tint = Color(0xFFFFB300)

                )

                Spacer(modifier = Modifier.width(8.dp))

                Text(
                    "Add Review"
                )

            }

        },

        text = {

            Column {

                OutlinedTextField(

                    value = rating,

                    onValueChange = {

                        rating = it

                    },

                    label = {

                        Text("Rating (1-5)")

                    },

                    modifier = Modifier.fillMaxWidth(),

                    shape = RoundedCornerShape(18.dp),

                    colors = OutlinedTextFieldDefaults.colors(

                        focusedBorderColor =
                            Color(0xFF7C3AED)

                    )

                )

                Spacer(modifier = Modifier.height(14.dp))

                OutlinedTextField(

                    value = comment,

                    onValueChange = {

                        comment = it

                    },

                    label = {

                        Text("Write your review")

                    },

                    modifier = Modifier.fillMaxWidth(),

                    minLines = 4,

                    shape = RoundedCornerShape(18.dp),

                    colors = OutlinedTextFieldDefaults.colors(

                        focusedBorderColor =
                            Color(0xFF7C3AED)

                    )

                )

            }

        },

        confirmButton = {

            Button(

                onClick = {

                    onSubmit(

                        rating.toIntOrNull() ?: 1,

                        comment

                    )

                },

                shape = RoundedCornerShape(16.dp),

                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF7C3AED)
                )

            ) {

                Text("Submit")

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