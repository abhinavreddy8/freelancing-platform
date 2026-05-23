package com.example.freelancing.screens

import android.util.Patterns
import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.freelancing.model.User
import com.example.freelancing.network.RetrofitInstance
import com.google.firebase.auth.FirebaseAuth
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@Composable
fun SignupScreen(
    navController: NavController
) {

    var name by remember {
        mutableStateOf("")
    }

    var email by remember {
        mutableStateOf("")
    }

    var role by remember {
        mutableStateOf("FREELANCER")
    }

    var isLoading by remember {
        mutableStateOf(false)
    }

    val context = LocalContext.current

    Box(

        modifier = Modifier
            .fillMaxSize()
            .background(

                Brush.verticalGradient(

                    listOf(
                        Color(0xFF0F172A),
                        Color(0xFF1E293B)
                    )

                )

            )

    ) {

        Card(

            modifier = Modifier
                .fillMaxWidth()
                .padding(24.dp)
                .align(Alignment.Center),

            shape = RoundedCornerShape(28.dp),

            colors = CardDefaults.cardColors(
                containerColor = Color.White
            ),

            elevation = CardDefaults.cardElevation(
                defaultElevation = 10.dp
            )

        ) {

            Column(

                modifier = Modifier
                    .padding(24.dp),

                horizontalAlignment =
                    Alignment.CenterHorizontally

            ) {

                Text(

                    text = "TalentNest",

                    fontSize = 34.sp,

                    fontWeight = FontWeight.Bold,

                    color = Color(0xFF2563EB)

                )

                Spacer(
                    modifier = Modifier.height(6.dp)
                )

                Text(

                    text = "Create your account",

                    color = Color.Gray

                )

                Spacer(
                    modifier = Modifier.height(28.dp)
                )

                OutlinedTextField(

                    value = name,

                    onValueChange = {
                        name = it
                    },

                    label = {
                        Text("Full Name")
                    },

                    modifier = Modifier.fillMaxWidth(),

                    singleLine = true,

                    shape = RoundedCornerShape(14.dp)

                )

                Spacer(
                    modifier = Modifier.height(16.dp)
                )

                OutlinedTextField(

                    value = email,

                    onValueChange = {
                        email = it
                    },

                    label = {
                        Text("Email")
                    },

                    modifier = Modifier.fillMaxWidth(),

                    singleLine = true,

                    shape = RoundedCornerShape(14.dp)

                )

                Spacer(
                    modifier = Modifier.height(24.dp)
                )

                Text(

                    text = "Select Role",

                    style = MaterialTheme.typography.titleMedium

                )

                Spacer(
                    modifier = Modifier.height(14.dp)
                )

                Row(

                    modifier = Modifier.fillMaxWidth(),

                    horizontalArrangement =
                        Arrangement.spacedBy(12.dp)

                ) {

                    FilterChip(

                        selected =
                            role == "FREELANCER",

                        onClick = {
                            role = "FREELANCER"
                        },

                        label = {
                            Text("Freelancer")
                        },

                        modifier = Modifier.weight(1f)

                    )

                    FilterChip(

                        selected =
                            role == "CLIENT",

                        onClick = {
                            role = "CLIENT"
                        },

                        label = {
                            Text("Client")
                        },

                        modifier = Modifier.weight(1f)

                    )

                }

                Spacer(
                    modifier = Modifier.height(30.dp)
                )

                Button(

                    onClick = {

                        if (name.isBlank()) {

                            Toast.makeText(

                                context,

                                "Please enter your name",

                                Toast.LENGTH_SHORT

                            ).show()

                            return@Button
                        }

                        if (email.isBlank()) {

                            Toast.makeText(

                                context,

                                "Please enter your email",

                                Toast.LENGTH_SHORT

                            ).show()

                            return@Button
                        }

                        if (

                            !Patterns.EMAIL_ADDRESS
                                .matcher(email)
                                .matches()

                        ) {

                            Toast.makeText(

                                context,

                                "Please enter a valid email address",

                                Toast.LENGTH_SHORT

                            ).show()

                            return@Button
                        }

                        isLoading = true

                        val auth =
                            FirebaseAuth.getInstance()

                        auth.createUserWithEmailAndPassword(

                            email.trim(),

                            "123456"

                        ).addOnCompleteListener { task ->

                            if(task.isSuccessful) {

                                auth.currentUser
                                    ?.sendEmailVerification()

                                auth.signOut()

                                CoroutineScope(
                                    Dispatchers.IO
                                ).launch {

                                    try {

                                        RetrofitInstance
                                            .api
                                            .register(

                                                User(

                                                    name = name.trim(),

                                                    email = email.trim(),

                                                    password = "",

                                                    role = role

                                                )

                                            )

                                        launch(Dispatchers.Main) {

                                            isLoading = false

                                            Toast.makeText(

                                                context,

                                                "Verification email sent successfully",

                                                Toast.LENGTH_LONG

                                            ).show()

                                            navController.popBackStack()
                                        }

                                    } catch (e: Exception) {

                                        launch(Dispatchers.Main) {

                                            isLoading = false

                                            Toast.makeText(

                                                context,

                                                "Account created but check your mail to verify",

                                                Toast.LENGTH_LONG

                                            ).show()
                                        }
                                    }
                                }

                            } else {

                                isLoading = false

                                Toast.makeText(

                                    context,

                                    task.exception?.message
                                        ?: "Signup failed",

                                    Toast.LENGTH_LONG

                                ).show()
                            }
                        }

                    },

                    enabled = !isLoading,

                    modifier = Modifier
                        .fillMaxWidth()
                        .height(55.dp),

                    shape = RoundedCornerShape(16.dp)

                ) {

                    if (isLoading) {

                        CircularProgressIndicator(

                            color = Color.White,

                            strokeWidth = 2.dp,

                            modifier = Modifier.size(22.dp)

                        )

                    } else {

                        Text(

                            text = "Create Account",

                            fontSize = 18.sp

                        )
                    }

                }

                Spacer(
                    modifier = Modifier.height(14.dp)
                )

                TextButton(

                    onClick = {

                        navController.popBackStack()

                    }

                ) {

                    Text(
                        "Already have an account? Login"
                    )

                }

            }

        }

    }

}