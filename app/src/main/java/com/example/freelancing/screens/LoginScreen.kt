package com.example.freelancing.screens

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
import com.example.freelancing.network.RetrofitInstance
import com.example.freelancing.session.SessionManager
import com.google.firebase.auth.FirebaseAuth
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@Composable
fun LoginScreen(
    navController: NavController
) {

    var email by remember {
        mutableStateOf("")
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
            )

        ) {

            Column(

                modifier = Modifier.padding(24.dp),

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
                    modifier = Modifier.height(8.dp)
                )

                Text(

                    text = "Connect. Build. Grow.",

                    color = Color.Gray

                )

                Spacer(
                    modifier = Modifier.height(30.dp)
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

                    shape = RoundedCornerShape(14.dp)

                )

                Spacer(
                    modifier = Modifier.height(26.dp)
                )

                Button(

                    onClick = {

                        if (email.isBlank()) {

                            Toast.makeText(

                                context,

                                "Please enter email",

                                Toast.LENGTH_SHORT

                            ).show()

                            return@Button
                        }

                        SessionManager.clearSession(context)

                        val auth =
                            FirebaseAuth.getInstance()

                        auth.signInWithEmailAndPassword(

                            email.trim(),

                            "123456"

                        ).addOnCompleteListener { task ->

                            if(task.isSuccessful) {

                                val firebaseUser =
                                    auth.currentUser

                                if (

                                    firebaseUser != null &&

                                    firebaseUser.isEmailVerified

                                ) {

                                    CoroutineScope(
                                        Dispatchers.IO
                                    ).launch {

                                        try {

                                            val user =

                                                RetrofitInstance
                                                    .api
                                                    .login(email)

                                            SessionManager.saveSession(

                                                context,

                                                user.id ?: 0,

                                                user.role,

                                                user.name

                                            )

                                            launch(
                                                Dispatchers.Main
                                            ) {

                                                Toast.makeText(

                                                    context,

                                                    "Welcome ${user.name}",

                                                    Toast.LENGTH_SHORT

                                                ).show()

                                                if (

                                                    user.role == "CLIENT"

                                                ) {

                                                    navController.navigate(

                                                        "clientMain"

                                                    )

                                                } else {

                                                    navController.navigate(

                                                        "freelancerMain"

                                                    )

                                                }

                                            }

                                        } catch (e: Exception) {

                                            launch(
                                                Dispatchers.Main
                                            ) {

                                                Toast.makeText(

                                                    context,

                                                    "User not found",

                                                    Toast.LENGTH_SHORT

                                                ).show()

                                            }

                                        }

                                    }

                                } else {

                                    auth.signOut()

                                    Toast.makeText(

                                        context,

                                        "Please verify your email first",

                                        Toast.LENGTH_LONG

                                    ).show()

                                }

                            } else {

                                Toast.makeText(

                                    context,

                                    "Invalid email or account not created",

                                    Toast.LENGTH_LONG

                                ).show()

                            }

                        }

                    },

                    modifier = Modifier
                        .fillMaxWidth()
                        .height(55.dp),

                    shape = RoundedCornerShape(16.dp)

                ) {

                    Text(

                        "Login",

                        fontSize = 18.sp

                    )

                }

                Spacer(
                    modifier = Modifier.height(12.dp)
                )

                TextButton(

                    onClick = {

                        navController.navigate(
                            "signup"
                        )

                    }

                ) {

                    Text(
                        "Create Account"
                    )

                }

            }

        }

    }

}