package com.example.freelancing.screens

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Business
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
import com.example.freelancing.model.ClientProfile
import com.example.freelancing.viewmodel.ClientProfileViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditClientProfileScreen(

    userId: Int,

    navController: NavController,

    viewModel: ClientProfileViewModel = viewModel()

) {

    val profile = viewModel.profile.value

    val context = LocalContext.current

    var companyName by remember { mutableStateOf("") }
    var companyDescription by remember { mutableStateOf("") }
    var profession by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var address by remember { mutableStateOf("") }
    var website by remember { mutableStateOf("") }
    var linkedin by remember { mutableStateOf("") }
    var github by remember { mutableStateOf("") }
    var otherProfile by remember { mutableStateOf("") }
    var totalProjectsPosted by remember { mutableStateOf("") }
    var totalSpent by remember { mutableStateOf("") }

    LaunchedEffect(Unit) {

        viewModel.loadProfile(userId)

    }

    LaunchedEffect(profile) {

        profile?.let {

            companyName = it.companyName
            companyDescription = it.companyDescription
            profession = it.profession
            phone = it.phone
            address = it.address
            website = it.website
            linkedin = it.linkedinUrl
            github = it.githubUrl
            otherProfile = it.otherProfileUrl
            totalProjectsPosted =
                it.totalProjectsPosted.toString()

            totalSpent =
                it.totalSpent.toString()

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
                            Color(0xFF7C3AED),
                            Color(0xFF5B21B6)
                        )
                    )
                )
                .padding(24.dp)

        ) {

            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {

                Icon(
                    Icons.Default.Business,
                    contentDescription = null,
                    tint = Color.White
                )

                Spacer(modifier = Modifier.width(12.dp))

                Column {

                    Text(

                        text =
                            if (profile == null)
                                "Create Company Profile"
                            else
                                "Edit Company Profile",

                        style = MaterialTheme.typography.headlineSmall,

                        color = Color.White

                    )

                    Spacer(modifier = Modifier.height(4.dp))

                    Text(

                        text = "Build a professional client presence",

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
                value = companyName,
                onValueChange = { companyName = it },
                label = "Company Name"
            )

            ModernTextField(
                value = companyDescription,
                onValueChange = { companyDescription = it },
                label = "Company Description",
                minLines = 4
            )

            ModernTextField(
                value = profession,
                onValueChange = { profession = it },
                label = "Profession"
            )

            ModernTextField(
                value = totalProjectsPosted,
                onValueChange = { totalProjectsPosted = it },
                label = "Total Projects Posted"
            )

            ModernTextField(
                value = totalSpent,
                onValueChange = { totalSpent = it },
                label = "Total Spent"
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
                value = website,
                onValueChange = { website = it },
                label = "Website"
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

            ModernTextField(
                value = otherProfile,
                onValueChange = { otherProfile = it },
                label = "Other Profile URL"
            )

            Spacer(modifier = Modifier.height(10.dp))

            Button(

                onClick = {

                    viewModel.updateProfile(

                        ClientProfile(

                            id = profile?.id,

                            userId = userId,

                            companyName = companyName,

                            companyDescription =
                                companyDescription,

                            website = website,

                            profilePhoto =
                                profile?.profilePhoto ?: "",

                            profession = profession,

                            phone = phone,

                            address = address,

                            linkedinUrl = linkedin,

                            githubUrl = github,

                            otherProfileUrl =
                                otherProfile,

                            totalProjectsPosted =
                                totalProjectsPosted
                                    .toIntOrNull() ?: 0,

                            totalSpent =
                                totalSpent
                                    .toDoubleOrNull() ?: 0.0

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
                    containerColor = Color(0xFF7C3AED)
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

@Composable
fun ModernTextField(

    value: String,

    onValueChange: (String) -> Unit,

    label: String,

    minLines: Int = 1

) {

    OutlinedTextField(

        value = value,

        onValueChange = onValueChange,

        label = {
            Text(label)
        },

        modifier = Modifier.fillMaxWidth(),

        shape = RoundedCornerShape(18.dp),

        minLines = minLines,

        colors = OutlinedTextFieldDefaults.colors(

            focusedBorderColor = Color(0xFF7C3AED),

            unfocusedBorderColor = Color.LightGray

        )

    )

}