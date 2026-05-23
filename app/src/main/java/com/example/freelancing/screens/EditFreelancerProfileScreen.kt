package com.example.freelancing.screens

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Code
import androidx.compose.material.icons.filled.Save
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.freelancing.model.FreelancerProfile
import com.example.freelancing.viewmodel.FreelancerProfileViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditFreelancerProfileScreen(

    userId: Int,

    navController: NavController,

    viewModel: FreelancerProfileViewModel = viewModel()

) {

    val context = LocalContext.current

    val profile = viewModel.profile.value

    var profession by remember { mutableStateOf("") }
    var bio by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var address by remember { mutableStateOf("") }
    var linkedin by remember { mutableStateOf("") }
    var github by remember { mutableStateOf("") }
    var skills by remember { mutableStateOf("") }
    var experience by remember { mutableStateOf("") }

    LaunchedEffect(Unit) {

        viewModel.loadProfile(userId)

    }

    LaunchedEffect(profile) {

        profile?.let {

            profession = it.profession
            bio = it.bio
            phone = it.phone
            address = it.address
            linkedin = it.linkedinUrl
            github = it.githubUrl
            skills = it.profilePhoto
            experience = it.experience.toString()

        }

    }

    Column(

        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF5F7FB))
            .verticalScroll(rememberScrollState())

    ) {

        // 🔥 HEADER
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

            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {

                Icon(
                    Icons.Default.Code,
                    contentDescription = null,
                    tint = Color.White
                )

                Spacer(modifier = Modifier.width(12.dp))

                Column {

                    Text(

                        text =
                            if (profile == null)
                                "Create Freelancer Profile"
                            else
                                "Edit Freelancer Profile",

                        style = MaterialTheme.typography.headlineSmall,

                        color = Color.White

                    )

                    Spacer(modifier = Modifier.height(4.dp))

                    Text(

                        text = "Showcase your professional skills",

                        color = Color.White.copy(alpha = 0.8f)

                    )

                }

            }

        }

        Spacer(modifier = Modifier.height(18.dp))

        Column(
            modifier = Modifier.padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {

            ModernTextField(
                value = profession,
                onValueChange = { profession = it },
                label = "Profession"
            )

            ModernTextField(
                value = skills,
                onValueChange = { skills = it },
                label = "Skills (comma separated)"
            )

            ModernTextField(
                value = experience,
                onValueChange = { experience = it },
                label = "Experience (Years)"
            )

            ModernTextField(
                value = bio,
                onValueChange = { bio = it },
                label = "Bio",
                minLines = 4
            )

            ModernTextField(
                value = phone,
                onValueChange = { phone = it },
                label = "Phone"
            )

            ModernTextField(
                value = address,
                onValueChange = { address = it },
                label = "Address"
            )

            ModernTextField(
                value = linkedin,
                onValueChange = { linkedin = it },
                label = "LinkedIn URL"
            )

            ModernTextField(
                value = github,
                onValueChange = { github = it },
                label = "GitHub URL"
            )

            Spacer(modifier = Modifier.height(10.dp))

            Button(

                onClick = {

                    viewModel.updateProfile(

                        FreelancerProfile(

                            id = profile?.id,

                            userId = userId,

                            profession = profession,

                            bio = bio,

                            experience =
                                experience.toIntOrNull()
                                    ?: 0,

                            phone = phone,

                            address = address,

                            linkedinUrl = linkedin,

                            githubUrl = github,

                            otherProfileUrl =
                                profile?.otherProfileUrl
                                    ?: "",

                            resumeUrl =
                                profile?.resumeUrl
                                    ?: "",

                            portfolioUrl =
                                profile?.portfolioUrl
                                    ?: "",

                            profilePhoto = skills

                        )

                    )

                    Toast.makeText(
                        context,
                        "Profile Saved",
                        Toast.LENGTH_SHORT
                    ).show()

                    navController.popBackStack()

                },

                modifier = Modifier
                    .fillMaxWidth()
                    .height(58.dp),

                shape = RoundedCornerShape(18.dp),

                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF2563EB)
                )

            ) {

                Icon(
                    Icons.Default.Save,
                    contentDescription = null
                )

                Spacer(modifier = Modifier.width(8.dp))

                Text("Save Profile")

            }

            Spacer(modifier = Modifier.height(30.dp))

        }

    }

}