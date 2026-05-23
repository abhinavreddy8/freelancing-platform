package com.example.freelancing

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.freelancing.navigation.AppNavigation
import com.example.freelancing.session.SessionManager
import com.example.freelancing.ui.theme.FreelancingTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        // 🔥 LOAD SESSION HERE
        SessionManager.loadSession(this)

        setContent {

            FreelancingTheme {

                AppNavigation()

            }
        }
    }
}