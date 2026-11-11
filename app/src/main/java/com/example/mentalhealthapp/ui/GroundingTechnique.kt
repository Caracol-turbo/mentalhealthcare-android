package com.example.mentalhealthapp.ui

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController

private val groundingSteps = listOf(
    "Nombra 5 cosas que ves",
    "Nombra 4 cosas que puedes tocar o sentir",
    "Nombra 3 sonidos que escuchas",
    "Nombra 2 cosas que hueles",
    "Nombra 1 cosa que saboreas"
)

@Composable
fun GroundingTechnique(navController: NavHostController) {
    // Un bit por paso (se conserva al rotar la pantalla)
    var checkedMask by rememberSaveable { mutableStateOf(0) }
    val checkedCount = Integer.bitCount(checkedMask and 0b11111)

    ScreenLayout(
        title = "Técnica 5-4-3-2-1",
        onBack = { navController.popBackStack() }
    ) {
        Text(
            text = "Prueba a tu ritmo. Puedes saltarte cualquier sentido o parar cuando quieras.",
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Text(
            "$checkedCount de 5 pasos marcados",
            style = MaterialTheme.typography.titleSmall,
            fontWeight = FontWeight.SemiBold,
            modifier = Modifier.padding(top = 18.dp, bottom = 6.dp)
        )
        LinearProgressIndicator(
            progress = checkedCount / 5f,
            modifier = Modifier.fillMaxWidth(),
            color = MaterialTheme.colorScheme.primary,
            trackColor = MaterialTheme.colorScheme.surfaceVariant
        )

        groundingSteps.forEachIndexed { index, step ->
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 8.dp)
            ) {
                Checkbox(
                    checked = ((checkedMask shr index) and 1) == 1,
                    onCheckedChange = { checkedMask = checkedMask xor (1 shl index) },
                    modifier = Modifier.semantics { contentDescription = step }
                )
                Text(
                    text = "${index + 1}. $step",
                    style = MaterialTheme.typography.titleMedium,
                    modifier = Modifier.weight(1f)
                )
            }
        }

        if (checkedCount == groundingSteps.size) {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 16.dp),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer)
            ) {
                Column(Modifier.padding(14.dp)) {
                    Text("Has llegado al final", fontWeight = FontWeight.SemiBold)
                    Text(
                        "Puedes parar aquí, repetir un paso o elegir otra cosa que te ayude.",
                        style = MaterialTheme.typography.bodyMedium,
                        modifier = Modifier.padding(top = 3.dp)
                    )
                }
            }
        }
        OutlinedButton(
            onClick = { checkedMask = 0 },
            enabled = checkedCount > 0,
            modifier = Modifier.padding(top = 14.dp),
            shape = RoundedCornerShape(14.dp)
        ) {
            Text("Reiniciar pasos")
        }
    }
}
