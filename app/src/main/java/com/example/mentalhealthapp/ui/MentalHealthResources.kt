package com.example.mentalhealthapp.ui

import android.content.ActivityNotFoundException
import android.content.Intent
import android.net.Uri
import android.widget.Toast
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController

private data class MentalHealthResource(
    val title: String,
    val description: String,
    val url: String
)

private val mentalHealthResources = listOf(
    MentalHealthResource(
        title = "Salud mental y adolescencia",
        description = "UNICEF explica el bienestar adolescente y cómo el estigma puede dificultar pedir apoyo.",
        url = "https://www.unicef.es/publicacion/la-salud-mental-si-es-cosa-de-adolescentes-hablemos-de-bienestar-y-estigma"
    ),
    MentalHealthResource(
        title = "Emociones y salud mental",
        description = "Actividades y materiales educativos de UNICEF sobre emociones, inclusión y hábitos saludables.",
        url = "https://www.unicef.es/educa/salud-mental"
    ),
    MentalHealthResource(
        title = "Bienestar emocional en la escuela",
        description = "Recursos del Ministerio de Sanidad para promover el bienestar emocional en centros educativos.",
        url = "https://www.sanidad.gob.es/areas/promocionPrevencion/entornosSaludables/escuela/comoTrabajartemasespecificos/bienestarEmocional.htm"
    ),
    MentalHealthResource(
        title = "Ideas para cuidar la salud mental",
        description = "Consejos de UNICEF sobre apoyo social, ansiedad y actividades que ayudan a desconectar.",
        url = "https://www.unicef.es/blog/salud-mental/como-mejorar-la-salud-mental"
    )
)

@Composable
fun MentalHealthResources(navController: NavHostController) {
    val context = LocalContext.current
    ScreenLayout(
        title = "Explorar recursos",
        onBack = { navController.popBackStack() }
    ) {
        Text(
            "Lecturas y prácticas para entender mejor lo que sientes y encontrar pequeños pasos que te ayuden.",
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Text(
            "Para leer y aprender",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.SemiBold,
            modifier = Modifier.padding(top = 22.dp, bottom = 8.dp)
        )
        mentalHealthResources.forEach { resource ->
            ResourceCard(resource) {
                try {
                    context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(resource.url)))
                } catch (_: ActivityNotFoundException) {
                    Toast.makeText(context, "No se encontró un navegador para abrir el recurso.", Toast.LENGTH_SHORT).show()
                }
            }
        }

        Text(
            "Probar en la app",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.SemiBold,
            modifier = Modifier.padding(top = 24.dp, bottom = 8.dp)
        )
        Button(
            onClick = { navController.navigate(Routes.REGULATION) },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp)
        ) { Text("Ejercicios de regulación emocional") }
        Button(
            onClick = { navController.navigate(Routes.GROUNDING) },
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 8.dp),
            shape = RoundedCornerShape(16.dp)
        ) { Text("Técnica de los sentidos 5-4-3-2-1") }
        Button(
            onClick = { navController.navigate(Routes.BREATHING) },
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 8.dp),
            shape = RoundedCornerShape(16.dp)
        ) { Text("Respiración guiada") }

        Text(
            "Si quieres hablar con alguien, encontrarás los teléfonos de apoyo y tus personas de confianza en «Hablar con alguien».",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(top = 20.dp)
        )
    }
}

@Composable
private fun ResourceCard(resource: MentalHealthResource, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 5.dp)
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Column(Modifier.weight(1f)) {
                Text(resource.title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
                Text(
                    resource.description,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(top = 4.dp)
                )
            }
            androidx.compose.material3.Icon(
                imageVector = Icons.Filled.ArrowForward,
                contentDescription = "Abrir ${resource.title}",
                tint = MaterialTheme.colorScheme.primary
            )
        }
    }
}
