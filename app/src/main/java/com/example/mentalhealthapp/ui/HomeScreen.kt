package com.example.mentalhealthapp.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Info
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState
import com.example.mentalhealthapp.ui.theme.SoftLavender
import com.example.mentalhealthapp.ui.theme.SoftMint
import com.example.mentalhealthapp.ui.theme.SoftPeach

@Composable
fun HomeScreen(navController: NavHostController) {
    val currentBackStackEntry by navController.currentBackStackEntryAsState()
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 20.dp, vertical = 24.dp)
    ) {
        Text(
            text = "Un espacio para ti",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold
        )
        Text(
            text = "No tienes que resolverlo todo ahora. Empieza por lo que necesitas hoy.",
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(top = 6.dp, bottom = 20.dp)
        )

        QuickCheckInCard(navController, currentBackStackEntry?.id)
        Spacer(Modifier.height(16.dp))

        SupportCard()

        Text(
            text = "¿Qué te ayudaría ahora?",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.SemiBold,
            modifier = Modifier.padding(top = 28.dp, bottom = 12.dp)
        )

        FeatureCard(
            title = "Hablar con alguien",
            subtitle = "Tus personas de confianza, a mano",
            icon = Icons.Filled.Call,
            tint = SoftPeach
        ) { navController.navigate(Routes.EMERGENCY_CONTACTS) }
        FeatureCard(
            title = "Respirar un momento",
            subtitle = "Un ejercicio breve para bajar el ritmo",
            icon = Icons.Filled.Favorite,
            tint = SoftMint
        ) { navController.navigate(Routes.BREATHING) }
        FeatureCard(
            title = "Volver al presente",
            subtitle = "Prueba la técnica de los sentidos 5-4-3-2-1",
            icon = Icons.Filled.CheckCircle,
            tint = SoftLavender
        ) { navController.navigate(Routes.GROUNDING) }
        FeatureCard(
            title = "Regular mis emociones",
            subtitle = "Prueba ejercicios cortos y elige el que te sirva",
            icon = Icons.Filled.CheckCircle,
            tint = SoftPeach
        ) { navController.navigate(Routes.REGULATION) }
        FeatureCard(
            title = "Ponerlo en palabras",
            subtitle = "Anota cómo te sientes, sin juzgarte",
            icon = Icons.Filled.Edit,
            tint = SoftMint
        ) { navController.navigate(Routes.MOOD_JOURNAL) }
        FeatureCard(
            title = "Explorar recursos",
            subtitle = "Ideas y apoyos para seguir adelante",
            icon = Icons.Filled.Info,
            tint = SoftLavender
        ) { navController.navigate(Routes.RESOURCES) }
    }
}

@Composable
private fun QuickCheckInCard(navController: NavHostController, refreshKey: String?) {
    val context = LocalContext.current
    val storedMood = remember(context) { moodEntryForToday(context)?.moodId }
    var selectedMoodId by rememberSaveable { mutableStateOf(storedMood) }
    LaunchedEffect(refreshKey) {
        selectedMoodId = moodEntryForToday(context)?.moodId
    }
    val selectedMood = moodOptions.firstOrNull { it.id == selectedMoodId }

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
    ) {
        Column(Modifier.padding(16.dp)) {
            Text(
                "¿Cómo estás ahora?",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.SemiBold
            )
            Text(
                "Elige lo que más se acerque. Al tocarlo, se guarda en el diario de hoy; puedes cambiarlo cuando quieras.",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(top = 4.dp, bottom = 10.dp)
            )
            MoodSelector(selectedMoodId = selectedMoodId) { moodId ->
                val existingNotes = moodEntryForToday(context)?.notes.orEmpty()
                saveMoodEntry(context, MoodEntry(todayDateMillis(), moodId, existingNotes))
                selectedMoodId = moodId
            }
            if (selectedMood != null) {
                val action = when (selectedMood.id) {
                    "great", "good" -> "Guardar algo de este momento" to Routes.MOOD_JOURNAL
                    "okay" -> "Probar la técnica de los sentidos" to Routes.GROUNDING
                    "overwhelmed" -> "Elegir un ejercicio breve" to Routes.REGULATION
                    else -> "Probar un ejercicio amable" to Routes.REGULATION
                }
                Text(
                    "Gracias por hacer una pausa. No tienes que cambiar cómo te sientes.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(top = 10.dp)
                )
                Button(
                    onClick = { navController.navigate(action.second) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 8.dp),
                    shape = RoundedCornerShape(14.dp)
                ) {
                    Text(action.first)
                }
            }
        }
    }
}

@Composable
private fun SupportCard() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primary)
    ) {
        Column(Modifier.padding(20.dp)) {
            Text(
                text = "Un paso cada vez",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onPrimary
            )
            Text(
                text = "Pedir apoyo también es una forma de cuidarte.",
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.9f),
                modifier = Modifier.padding(top = 6.dp)
            )
        }
    }
}

@Composable
private fun FeatureCard(
    title: String,
    subtitle: String,
    icon: ImageVector,
    tint: Color,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 5.dp)
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Surface(shape = CircleShape, color = tint, modifier = Modifier.size(48.dp)) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = icon,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(23.dp)
                    )
                }
            }
            Column(Modifier.weight(1f)) {
                Text(title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
                Spacer(Modifier.height(3.dp))
                Text(
                    subtitle,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}
