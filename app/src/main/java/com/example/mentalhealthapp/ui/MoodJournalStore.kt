package com.example.mentalhealthapp.ui

import android.content.Context
import org.json.JSONArray
import org.json.JSONObject
import java.time.Instant
import java.time.LocalDate
import java.time.ZoneOffset

internal data class MoodOption(
    val id: String,
    val label: String,
    val emoji: String
)

internal data class MoodEntry(
    val dateMillis: Long,
    val moodId: String,
    val notes: String
)

internal val moodOptions = listOf(
    MoodOption("great", "Genial", "😄"),
    MoodOption("good", "Bien", "🙂"),
    MoodOption("okay", "Normal", "😐"),
    MoodOption("overwhelmed", "Agobiado", "😟"),
    MoodOption("sad", "Triste", "😔")
)

private const val PREFERENCES_NAME = "mood_journal"
private const val ENTRIES_KEY = "entries"

internal fun todayDateMillis(): Long = LocalDate.now()
    .atStartOfDay(ZoneOffset.UTC)
    .toInstant()
    .toEpochMilli()

internal fun normalizeDateMillis(millis: Long): Long = Instant.ofEpochMilli(millis)
    .atZone(ZoneOffset.UTC)
    .toLocalDate()
    .atStartOfDay(ZoneOffset.UTC)
    .toInstant()
    .toEpochMilli()

internal fun loadMoodEntries(context: Context): List<MoodEntry> {
    val raw = context.getSharedPreferences(PREFERENCES_NAME, Context.MODE_PRIVATE)
        .getString(ENTRIES_KEY, "[]") ?: "[]"
    return try {
        val json = JSONArray(raw)
        List(json.length()) { index ->
            val item = json.getJSONObject(index)
            MoodEntry(
                dateMillis = item.getLong("dateMillis"),
                moodId = item.getString("moodId"),
                notes = item.optString("notes", "")
            )
        }.sortedByDescending { it.dateMillis }
    } catch (_: Exception) {
        emptyList()
    }
}

internal fun saveMoodEntry(context: Context, entry: MoodEntry): List<MoodEntry> {
    val normalized = entry.copy(dateMillis = normalizeDateMillis(entry.dateMillis))
    val updated = (loadMoodEntries(context).filterNot { it.dateMillis == normalized.dateMillis } + normalized)
        .sortedByDescending { it.dateMillis }
    persistMoodEntries(context, updated)
    return updated
}

internal fun deleteMoodEntry(context: Context, dateMillis: Long): List<MoodEntry> {
    val normalizedDate = normalizeDateMillis(dateMillis)
    val updated = loadMoodEntries(context).filterNot { it.dateMillis == normalizedDate }
    persistMoodEntries(context, updated)
    return updated
}

internal fun moodEntryForToday(context: Context): MoodEntry? {
    val today = todayDateMillis()
    return loadMoodEntries(context).firstOrNull { it.dateMillis == today }
}

private fun persistMoodEntries(context: Context, entries: List<MoodEntry>) {
    val json = JSONArray()
    entries.forEach { entry ->
        json.put(
            JSONObject()
                .put("dateMillis", entry.dateMillis)
                .put("moodId", entry.moodId)
                .put("notes", entry.notes)
        )
    }
    context.getSharedPreferences(PREFERENCES_NAME, Context.MODE_PRIVATE)
        .edit()
        .putString(ENTRIES_KEY, json.toString())
        .apply()
}
