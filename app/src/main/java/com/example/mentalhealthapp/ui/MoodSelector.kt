package com.example.mentalhealthapp.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
internal fun MoodSelector(selectedMoodId: String?, onMoodSelected: (String) -> Unit) {
    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
        moodOptions.chunked(3).forEach { rowOptions ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                if (rowOptions.size == 2) {
                    androidx.compose.foundation.layout.Spacer(Modifier.weight(0.5f))
                }
                rowOptions.forEach { option ->
                    val modifier = Modifier
                        .weight(1f)
                        .semantics { contentDescription = "Me siento ${option.label.lowercase()}" }
                    val content: @Composable () -> Unit = {
                        Column(horizontalAlignment = androidx.compose.ui.Alignment.CenterHorizontally) {
                            Text(option.emoji, fontSize = 20.sp)
                            Text(
                                text = option.label,
                                style = MaterialTheme.typography.labelSmall,
                                textAlign = TextAlign.Center,
                                maxLines = 1
                            )
                        }
                    }
                    if (selectedMoodId == option.id) {
                        Button(
                            onClick = { onMoodSelected(option.id) },
                            modifier = modifier,
                            contentPadding = PaddingValues(horizontal = 2.dp, vertical = 5.dp),
                            shape = RoundedCornerShape(14.dp)
                        ) { content() }
                    } else {
                        OutlinedButton(
                            onClick = { onMoodSelected(option.id) },
                            modifier = modifier,
                            contentPadding = PaddingValues(horizontal = 2.dp, vertical = 5.dp),
                            shape = RoundedCornerShape(14.dp)
                        ) { content() }
                    }
                }
                if (rowOptions.size < 3) {
                    androidx.compose.foundation.layout.Spacer(Modifier.weight(0.5f))
                }
            }
        }
    }
}
