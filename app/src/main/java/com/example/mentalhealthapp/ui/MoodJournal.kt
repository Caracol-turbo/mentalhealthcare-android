package com.example.mentalhealthapp.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.runtime.rememberCoroutineScope
import kotlinx.coroutines.launch
import java.time.Instant
import java.time.ZoneOffset
import java.time.format.DateTimeFormatter
import java.time.format.FormatStyle
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MoodJournal(navController: NavHostController) {
    val context = androidx.compose.ui.platform.LocalContext.current
    val scrollState = rememberScrollState()
    val coroutineScope = rememberCoroutineScope()
    val entries = remember(context) {
        mutableStateListOf<MoodEntry>().apply { addAll(loadMoodEntries(context)) }
    }
    var selectedMillis by rememberSaveable { mutableStateOf(todayDateMillis()) }
    var selectedMoodId by rememberSaveable {
        mutableStateOf(entries.firstOrNull { it.dateMillis == todayDateMillis() }?.moodId)
    }
    var notes by rememberSaveable {
        mutableStateOf(entries.firstOrNull { it.dateMillis == todayDateMillis() }?.notes.orEmpty())
    }
    var showPicker by rememberSaveable { mutableStateOf(false) }
    var deleteDateMillis by rememberSaveable { mutableStateOf<Long?>(null) }
    var message by rememberSaveable { mutableStateOf<String?>(null) }

    val dateText = Instant.ofEpochMilli(selectedMillis)
        .atZone(ZoneOffset.UTC)
        .toLocalDate()
        .format(DateTimeFormatter.ofLocalizedDate(FormatStyle.LONG).withLocale(Locale.getDefault()))

    if (showPicker) {
        val pickerState = rememberDatePickerState(initialSelectedDateMillis = selectedMillis)
        DatePickerDialog(
            onDismissRequest = { showPicker = false },
            confirmButton = {
                TextButton(onClick = {
                    pickerState.selectedDateMillis?.let { pickedMillis ->
                        selectedMillis = normalizeDateMillis(pickedMillis)
                        val existing = entries.firstOrNull { it.dateMillis == selectedMillis }
                        selectedMoodId = existing?.moodId
                        notes = existing?.notes.orEmpty()
                        message = null
                    }
                    showPicker = false
                }) { Text("Aceptar") }
            },
            dismissButton = { TextButton(onClick = { showPicker = false }) { Text("Cancelar") } }
        ) {
            DatePicker(state = pickerState)
        }
    }

    deleteDateMillis?.let { dateToDelete ->
        AlertDialog(
            onDismissRequest = { deleteDateMillis = null },
            title = { Text("Borrar esta entrada") },
            text = { Text("Se eliminarán el estado de ánimo y las notas de ese día.") },
            confirmButton = {
                TextButton(onClick = {
                    entries.clear()
                    entries.addAll(deleteMoodEntry(context, dateToDelete))
                    if (selectedMillis == dateToDelete) {
                        selectedMoodId = null
                        notes = ""
                    }
                    deleteDateMillis = null
                }) { Text("Borrar") }
            },
            dismissButton = { TextButton(onClick = { deleteDateMillis = null }) { Text("Cancelar") } }
        )
    }

    ScreenLayout(
        title = "Diario emocional",
        onBack = { navController.popBackStack() },
        scrollState = scrollState
    ) {
        Text(
            "Un registro breve, solo para ti. Puedes volver a editarlo o borrarlo cuando quieras.",
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Text(
            "Fecha",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.SemiBold,
            modifier = Modifier.padding(top = 20.dp, bottom = 6.dp)
        )
        OutlinedButton(onClick = { showPicker = true }, shape = RoundedCornerShape(14.dp)) {
            Text(dateText)
        }

        Text(
            "¿Cómo te sientes?",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.SemiBold,
            modifier = Modifier.padding(top = 20.dp, bottom = 8.dp)
        )
        MoodSelector(selectedMoodId = selectedMoodId) {
            selectedMoodId = it
            message = null
        }

        OutlinedTextField(
            value = notes,
            onValueChange = { notes = it; message = null },
            label = { Text("Notas (opcional)") },
            placeholder = { Text("¿Qué te gustaría recordar de hoy?") },
            minLines = 3,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 16.dp),
            shape = RoundedCornerShape(16.dp)
        )
        message?.let {
            Text(it, color = MaterialTheme.colorScheme.error, modifier = Modifier.padding(top = 8.dp))
        }
        Button(
            onClick = {
                val moodId = selectedMoodId
                if (moodId == null) {
                    message = "Elige cómo te sientes para guardar la entrada."
                } else {
                    val updated = saveMoodEntry(context, MoodEntry(selectedMillis, moodId, notes.trim()))
                    entries.clear()
                    entries.addAll(updated)
                    message = "Entrada guardada en este dispositivo."
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 12.dp),
            shape = RoundedCornerShape(16.dp)
        ) {
            Text(if (entries.any { it.dateMillis == selectedMillis }) "Actualizar entrada" else "Guardar entrada")
        }

        Text(
            "Entradas anteriores",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.SemiBold,
            modifier = Modifier.padding(top = 28.dp, bottom = 8.dp)
        )
        if (entries.isEmpty()) {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
            ) {
                Text(
                    "Cuando guardes una entrada, aparecerá aquí para que puedas consultarla.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(16.dp)
                )
            }
        } else {
            entries.forEach { entry ->
                MoodEntryCard(
                    entry = entry,
                    onEdit = {
                        selectedMillis = entry.dateMillis
                        selectedMoodId = entry.moodId
                        notes = entry.notes
                        message = null
                        coroutineScope.launch { scrollState.animateScrollTo(0) }
                    },
                    onDelete = { deleteDateMillis = entry.dateMillis }
                )
            }
        }
        Text(
            "Tus entradas se guardan localmente en este dispositivo.",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(top = 12.dp)
        )
    }
}

@Composable
private fun MoodEntryCard(entry: MoodEntry, onEdit: () -> Unit, onDelete: () -> Unit) {
    val mood = moodOptions.firstOrNull { it.id == entry.moodId }
    val date = Instant.ofEpochMilli(entry.dateMillis)
        .atZone(ZoneOffset.UTC)
        .toLocalDate()
        .format(DateTimeFormatter.ofLocalizedDate(FormatStyle.MEDIUM).withLocale(Locale.getDefault()))
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 5.dp),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Column(Modifier.padding(14.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Column(Modifier.weight(1f)) {
                    Text(date, style = MaterialTheme.typography.titleSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    if (mood != null) {
                        Text(
                            "${mood.emoji} ${mood.label}",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                }
                IconButton(onClick = onDelete) {
                    Icon(Icons.Filled.Delete, contentDescription = "Borrar entrada del $date", tint = MaterialTheme.colorScheme.error)
                }
            }
            if (entry.notes.isNotBlank()) {
                Text(entry.notes, style = MaterialTheme.typography.bodyMedium, modifier = Modifier.padding(top = 4.dp))
            }
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 8.dp),
                horizontalArrangement = Arrangement.End
            ) {
                TextButton(onClick = onEdit) { Text("Editar") }
            }
        }
    }
}
