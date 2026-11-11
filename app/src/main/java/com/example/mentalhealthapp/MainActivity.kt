package com.example.mentalhealthapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.mentalhealthapp.ui.BreathingExercise
import com.example.mentalhealthapp.ui.EmergencyContacts
import com.example.mentalhealthapp.ui.GroundingTechnique
import com.example.mentalhealthapp.ui.HomeScreen
import com.example.mentalhealthapp.ui.MentalHealthResources
import com.example.mentalhealthapp.ui.MoodJournal
import com.example.mentalhealthapp.ui.SupportChats
import com.example.mentalhealthapp.ui.Routes
import com.example.mentalhealthapp.ui.RegulationExercises
import com.example.mentalhealthapp.ui.theme.MentalHealthAppTheme
import kotlinx.coroutines.delay

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MentalHealthAppTheme {
                val navController = rememberNavController()
                var showSplash by remember { mutableStateOf(true) }
                LaunchedEffect(Unit) {
                    delay(1400L)
                    showSplash = false
                }
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    if (showSplash) {
                        LaunchSplash()
                    } else {
                        NavHost(
                            navController = navController,
                            startDestination = Routes.HOME
                        ) {
                            composable(Routes.HOME) { HomeScreen(navController) }
                            composable(Routes.EMERGENCY_CONTACTS) { EmergencyContacts(navController) }
                            composable(Routes.SUPPORT_CHATS) { SupportChats(navController) }
                            composable(Routes.BREATHING) { BreathingExercise(navController) }
                            composable(Routes.GROUNDING) { GroundingTechnique(navController) }
                            composable(Routes.REGULATION) { RegulationExercises(navController) }
                            composable(Routes.MOOD_JOURNAL) { MoodJournal(navController) }
                            composable(Routes.RESOURCES) { MentalHealthResources(navController) }
                        }
                    }
                }
            }
        }
    }
}
