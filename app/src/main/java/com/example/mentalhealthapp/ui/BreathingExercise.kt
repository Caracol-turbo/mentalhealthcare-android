package com.example.mentalhealthapp.ui

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import kotlinx.coroutines.delay

private const val PHASE_MILLIS = 4000

@Composable
fun BreathingExercise(navController: NavHostController) {
    var isRunning by rememberSaveable { mutableStateOf(false) }
    var inhaling by rememberSaveable { mutableStateOf(true) }
    var completedCycles by rememberSaveable { mutableIntStateOf(0) }

    LaunchedEffect(isRunning) {
        while (isRunning) {
            delay(PHASE_MILLIS.toLong())
            if (inhaling) {
                inhaling = false
            } else {
                inhaling = true
                completedCycles += 1
            }
        }
    }

    val targetScale = when {
        !isRunning -> 0.72f
        inhaling -> 1f
        else -> 0.55f
    }
    val scale by animateFloatAsState(
        targetValue = targetScale,
        animationSpec = tween(durationMillis = PHASE_MILLIS, easing = LinearEasing),
        label = "breathingScale"
    )

    ScreenLayout(title = "Respiración guiada", onBack = { navController.popBackStack() }) {
        Text(
            text = "Sigue el círculo con una respiración cómoda. No hace falta llenar los pulmones ni aguantar el aire.",
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(250.dp),
            contentAlignment = Alignment.Center
        ) {
            Box(modifier = Modifier.size(210.dp), contentAlignment = Alignment.Center) {
                Box(
                    modifier = Modifier
                        .size(190.dp)
                        .graphicsLayer {
                            scaleX = scale
                            scaleY = scale
                        }
                        .background(
                            color = if (inhaling) MaterialTheme.colorScheme.primary
                            else MaterialTheme.colorScheme.secondary,
                            shape = CircleShape
                        )
                )
            }
        }
        Text(
            text = when {
                !isRunning -> "A tu ritmo"
                inhaling -> "INHALA suavemente"
                else -> "EXHALA despacio"
            },
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold,
            color = if (inhaling) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.secondary
        )
        Text(
            text = "${completedCycles} ciclos completos",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(top = 6.dp)
        )
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 18.dp),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Button(
                onClick = { isRunning = !isRunning },
                modifier = Modifier.weight(1f)
            ) {
                Text(if (isRunning) "Pausar" else "Empezar")
            }
            OutlinedButton(
                onClick = {
                    isRunning = false
                    inhaling = true
                    completedCycles = 0
                },
                modifier = Modifier.weight(1f)
            ) {
                Text("Reiniciar")
            }
        }
        Text(
            "Si te mareas o te incomoda, pausa y respira con normalidad.",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(top = 12.dp)
        )
    }
}
