package com.example.mentalhealthapp.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController

private data class RegulationExercise(
    val id: String,
    val title: String,
    val duration: String,
    val summary: String,
    val steps: List<String>
)

private val regulationExercises = listOf(
    RegulationExercise(
        id = "long_exhale",
        title = "Exhalar un poco más largo",
        duration = "1 minuto",
        summary = "Una respiración sencilla, sin aguantar el aire ni forzar el ritmo.",
        steps = listOf(
            "Apoya los pies y suelta un poco los hombros.",
            "Inhala suavemente por la nariz contando hasta 3, si te resulta cómodo.",
            "Exhala despacio contando hasta 5, sin vaciar los pulmones a la fuerza.",
            "Repite unas cuantas veces. Si te mareas o te incomoda, vuelve a respirar con normalidad."
        )
    ),
    RegulationExercise(
        id = "orient",
        title = "Orientarte con los sentidos",
        duration = "1–2 minutos",
        summary = "Lleva la atención a lo que está aquí y ahora, sin tener que cambiar nada.",
        steps = listOf(
            "Mira alrededor y nombra 3 cosas que ves.",
            "Nota 2 sensaciones de contacto: por ejemplo, los pies en el suelo o la ropa sobre la piel.",
            "Escucha 1 sonido cercano o lejano.",
            "Si quieres, repítelo más despacio y observa qué cambia."
        )
    ),
    RegulationExercise(
        id = "release",
        title = "Tensar y soltar",
        duration = "2 minutos",
        summary = "Nota la diferencia entre apretar y aflojar. Puedes saltarte cualquier paso.",
        steps = listOf(
            "Apoya las manos sobre las piernas y comprueba cómo están tus hombros.",
            "Aprieta suavemente las manos durante 3 segundos; después suéltalas durante 6.",
            "Repite con los hombros, elevándolos un poco y dejándolos caer.",
            "Termina respirando con naturalidad. No hagas ningún movimiento que cause dolor."
        )
    ),
    RegulationExercise(
        id = "name_it",
        title = "Poner nombre a lo que sientes",
        duration = "2–3 minutos",
        summary = "No hace falta encontrar la palabra perfecta ni solucionar nada ahora.",
        steps = listOf(
            "Completa mentalmente: «Ahora mismo noto…».",
            "Prueba una palabra para la emoción: quizá preocupación, enfado, tristeza, alivio o una mezcla.",
            "Pregúntate: «¿Qué necesitaría un poco en este momento?».",
            "Elige un paso pequeño y amable contigo, o decide contárselo a alguien de confianza."
        )
    ),
    RegulationExercise(
        id = "small_movement",
        title = "Movimiento pequeño y consciente",
        duration = "1–3 minutos",
        summary = "Una opción suave para cuando quedarte quieto hace que todo se sienta más intenso.",
        steps = listOf(
            "Si es seguro para ti, ponte de pie o quédate sentado con los pies apoyados.",
            "Presiona suavemente los pies contra el suelo y nota el apoyo.",
            "Mueve despacio las manos, los tobillos o estira los brazos solo hasta donde resulte cómodo.",
            "Haz una pausa y nota si prefieres seguir, cambiar de postura o descansar."
        )
    )
)

@Composable
fun RegulationExercises(navController: NavHostController) {
    var selectedId by rememberSaveable { mutableStateOf<String?>(null) }
    var selectedStep by rememberSaveable { mutableIntStateOf(0) }
    val selected = regulationExercises.firstOrNull { it.id == selectedId }

    ScreenLayout(
        title = selected?.title ?: "Herramientas para este momento",
        onBack = {
            if (selected != null) selectedId = null else navController.popBackStack()
        }
    ) {
        if (selected == null) {
            Text(
                "Elige una práctica breve. No hace falta hacerlas todas: quédate con la que te resulte más llevadera.",
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(Modifier.height(14.dp))
            regulationExercises.forEach { exercise ->
                ExerciseCard(exercise = exercise, onClick = {
                    selectedId = exercise.id
                    selectedStep = 0
                })
            }
            Text(
                "Si un ejercicio te incomoda, puedes pararlo y probar otra cosa.",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(top = 12.dp)
            )
        } else {
            Text(
                selected.summary,
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Text(
                selected.duration,
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier.padding(top = 10.dp)
            )
            if (selectedStep < selected.steps.size) {
                Text(
                    "Paso ${selectedStep + 1} de ${selected.steps.size}",
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.SemiBold,
                    modifier = Modifier.padding(top = 18.dp, bottom = 6.dp)
                )
                LinearProgressIndicator(
                    progress = (selectedStep + 1).toFloat() / selected.steps.size,
                    modifier = Modifier.fillMaxWidth(),
                    color = MaterialTheme.colorScheme.primary,
                    trackColor = MaterialTheme.colorScheme.surfaceVariant
                )
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 18.dp),
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
                ) {
                    Row(
                        modifier = Modifier.padding(18.dp),
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        verticalAlignment = Alignment.Top
                    ) {
                        Text(
                            text = (selectedStep + 1).toString(),
                            style = MaterialTheme.typography.titleLarge,
                            color = MaterialTheme.colorScheme.primary,
                            fontWeight = FontWeight.Bold
                        )
                        Text(selected.steps[selectedStep], style = MaterialTheme.typography.bodyLarge)
                    }
                }
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    OutlinedButton(
                        onClick = { selectedStep -= 1 },
                        enabled = selectedStep > 0,
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(14.dp)
                    ) { Text("Anterior") }
                    Button(
                        onClick = { selectedStep += 1 },
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(14.dp)
                    ) { Text(if (selectedStep == selected.steps.lastIndex) "Terminar" else "Siguiente") }
                }
            } else {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 18.dp),
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer)
                ) {
                    Text(
                        "Has terminado esta práctica. Puedes repetirla o volver cuando quieras.",
                        style = MaterialTheme.typography.bodyLarge,
                        modifier = Modifier.padding(16.dp)
                    )
                }
                OutlinedButton(
                    onClick = { selectedStep = 0 },
                    modifier = Modifier.padding(top = 12.dp),
                    shape = RoundedCornerShape(14.dp)
                ) { Text("Repetir ejercicio") }
                OutlinedButton(
                    onClick = { selectedId = null; selectedStep = 0 },
                    modifier = Modifier.padding(top = 8.dp),
                    shape = RoundedCornerShape(14.dp)
                ) { Text("Elegir otro ejercicio") }
            }
        }
    }
}

@Composable
private fun ExerciseCard(exercise: RegulationExercise, onClick: () -> Unit) {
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
                Text(exercise.title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
                Text(
                    "${exercise.duration} · ${exercise.summary}",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(top = 3.dp)
                )
            }
            androidx.compose.material3.Icon(
                imageVector = Icons.Filled.ArrowForward,
                contentDescription = "Abrir ${exercise.title}",
                tint = MaterialTheme.colorScheme.primary
            )
        }
    }
}
