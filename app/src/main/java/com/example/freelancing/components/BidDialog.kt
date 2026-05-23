package com.example.freelancing.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Gavel
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BidDialog(

    onDismiss: () -> Unit,

    onSubmit: (Double, String) -> Unit

) {

    var amount by remember {

        mutableStateOf("")

    }

    var proposal by remember {

        mutableStateOf("")

    }

    AlertDialog(

        onDismissRequest = onDismiss,

        shape = RoundedCornerShape(28.dp),

        containerColor = Color.White,

        title = {

            Row {

                Icon(

                    Icons.Default.Gavel,

                    contentDescription = null,

                    tint = Color(0xFF2563EB)

                )

                Spacer(modifier = Modifier.width(8.dp))

                Text("Place Bid")

            }

        },

        text = {

            Column {

                OutlinedTextField(

                    value = amount,

                    onValueChange = {

                        amount = it

                    },

                    label = {

                        Text("Bid Amount")

                    },

                    modifier = Modifier.fillMaxWidth(),

                    shape = RoundedCornerShape(18.dp),

                    colors = OutlinedTextFieldDefaults.colors(

                        focusedBorderColor =
                            Color(0xFF2563EB)

                    )

                )

                Spacer(modifier = Modifier.height(14.dp))

                OutlinedTextField(

                    value = proposal,

                    onValueChange = {

                        proposal = it

                    },

                    label = {

                        Text("Proposal")

                    },

                    modifier = Modifier.fillMaxWidth(),

                    minLines = 4,

                    shape = RoundedCornerShape(18.dp),

                    colors = OutlinedTextFieldDefaults.colors(

                        focusedBorderColor =
                            Color(0xFF2563EB)

                    )

                )

            }

        },

        confirmButton = {

            Button(

                onClick = {

                    if (amount.isNotEmpty()) {

                        onSubmit(
                            amount.toDouble(),
                            proposal
                        )

                    }

                },

                shape = RoundedCornerShape(16.dp),

                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF2563EB)
                )

            ) {

                Text("Submit Bid")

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