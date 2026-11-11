package com.example.mentalhealthapp.ui

import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import org.json.JSONArray
import org.json.JSONObject

private const val CONTACTS_PREFS = "trusted_contacts"
private const val CONTACTS_KEY = "contacts"

private data class EmergencyContact(val name: String, val number: String)

@Composable
fun EmergencyContacts(navController: NavHostController) {
    val context = LocalContext.current
    val contacts = remember(context) {
        mutableStateListOf<EmergencyContact>().apply { addAll(loadContacts(context)) }
    }
    var name by rememberSaveable { mutableStateOf("") }
    var number by rememberSaveable { mutableStateOf("") }
    var message by rememberSaveable { mutableStateOf<String?>(null) }

    ScreenLayout(
        title = "Hablar con alguien",
        onBack = { navController.popBackStack() }
    ) {
        Text(
            text = "Elige un teléfono de ayuda, un chat de texto o una persona de confianza.",
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Text(
            "Teléfonos de ayuda",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.SemiBold,
            modifier = Modifier.padding(top = 20.dp, bottom = 8.dp)
        )
        SupportLinesCard()

        Text(
            "Chats de texto",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.SemiBold,
            modifier = Modifier.padding(top = 24.dp, bottom = 4.dp)
        )
        Text(
            "Servicios gratuitos de apoyo por chat o mensajería.",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        OutlinedButton(
            onClick = { navController.navigate(Routes.SUPPORT_CHATS) },
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 8.dp),
            shape = RoundedCornerShape(16.dp)
        ) {
            Text("Explorar chats de apoyo")
        }

        Text(
            text = "Personas de confianza",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.SemiBold,
            modifier = Modifier.padding(top = 24.dp, bottom = 8.dp)
        )
        Text(
            "Guarda aquí a alguien a quien te gustaría poder llamar cuando necesites apoyo.",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Text(
            text = "Añadir persona",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.SemiBold,
            modifier = Modifier.padding(top = 16.dp, bottom = 8.dp)
        )
        OutlinedTextField(
            value = name,
            onValueChange = { name = it; message = null },
            label = { Text("Nombre") },
            placeholder = { Text("Por ejemplo, Alex") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp)
        )
        Spacer(Modifier.height(10.dp))
        OutlinedTextField(
            value = number,
            onValueChange = { number = it; message = null },
            label = { Text("Número de teléfono") },
            placeholder = { Text("Incluye el prefijo del país si hace falta") },
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp)
        )
        message?.let {
            Text(
                text = it,
                color = MaterialTheme.colorScheme.error,
                style = MaterialTheme.typography.bodyMedium,
                modifier = Modifier.padding(top = 8.dp)
            )
        }
        Button(
            onClick = {
                val cleanName = name.trim()
                val cleanNumber = number.trim()
                when {
                    cleanName.isBlank() -> message = "Escribe el nombre de la persona."
                    cleanNumber.count { it.isDigit() } < 3 -> message = "Revisa el número de teléfono."
                    contacts.any { it.number == cleanNumber } -> message = "Ese número ya está en tu lista."
                    else -> {
                        val contact = EmergencyContact(cleanName, cleanNumber)
                        contacts.add(contact)
                        saveContacts(context, contacts)
                        name = ""
                        number = ""
                        message = null
                    }
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 14.dp),
            shape = RoundedCornerShape(16.dp)
        ) {
            Text("Guardar persona")
        }

        Text(
            text = "Tu lista",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.SemiBold,
            modifier = Modifier.padding(top = 28.dp, bottom = 8.dp)
        )
        if (contacts.isEmpty()) {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
            ) {
                Text(
                    text = "Aún no has añadido a nadie. Puedes empezar por alguien de tu familia, una amistad o una persona adulta de confianza.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(16.dp)
                )
            }
        } else {
            contacts.forEach { contact ->
                ContactCard(
                    contact = contact,
                    onCall = {
                        val intent = Intent(Intent.ACTION_DIAL).apply {
                            data = Uri.fromParts("tel", contact.number, null)
                        }
                        try {
                            context.startActivity(intent)
                        } catch (_: ActivityNotFoundException) {
                            message = "No se encontró una aplicación para realizar llamadas."
                        }
                    },
                    onDelete = {
                        contacts.remove(contact)
                        saveContacts(context, contacts)
                    }
                )
            }
        }
    }
}

@Composable
private fun ContactCard(
    contact: EmergencyContact,
    onCall: () -> Unit,
    onDelete: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 5.dp),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 16.dp, end = 8.dp, top = 12.dp, bottom = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Column(Modifier.weight(1f)) {
                Text(contact.name, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
                Text(contact.number, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
            Button(onClick = onCall, shape = RoundedCornerShape(14.dp)) {
                Icon(Icons.Filled.Call, contentDescription = "Llamar a ${contact.name}")
                Text("Llamar", modifier = Modifier.padding(start = 6.dp))
            }
            IconButton(onClick = onDelete) {
                Icon(
                    imageVector = Icons.Filled.Delete,
                    contentDescription = "Eliminar a ${contact.name}",
                    tint = MaterialTheme.colorScheme.error
                )
            }
        }
    }
}

private fun loadContacts(context: Context): List<EmergencyContact> {
    val raw = context.getSharedPreferences(CONTACTS_PREFS, Context.MODE_PRIVATE)
        .getString(CONTACTS_KEY, "[]") ?: "[]"
    return try {
        val json = JSONArray(raw)
        List(json.length()) { index ->
            val item = json.getJSONObject(index)
            EmergencyContact(item.getString("name"), item.getString("number"))
        }
    } catch (_: Exception) {
        emptyList()
    }
}

private fun saveContacts(context: Context, contacts: List<EmergencyContact>) {
    val json = JSONArray()
    contacts.forEach { contact ->
        json.put(JSONObject().put("name", contact.name).put("number", contact.number))
    }
    context.getSharedPreferences(CONTACTS_PREFS, Context.MODE_PRIVATE)
        .edit()
        .putString(CONTACTS_KEY, json.toString())
        .apply()
}
