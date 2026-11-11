package com.example.mentalhealthapp.ui

import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController

private data class SupportChatResource(
    val name: String,
    val provider: String,
    val group: String,
    val coverage: String,
    val audience: String,
    val details: String,
    val actionLabel: String,
    val url: String
)

private val supportChatResources = listOf(
    SupportChatResource(
        name = "Chat ANAR",
        provider = "Fundación ANAR · entidad social",
        group = "España",
        coverage = "Toda España",
        audience = "Niños, niñas y adolescentes menores de edad.",
        details = "Chat gratuito, confidencial y atendido por profesionales especializados en infancia.",
        actionLabel = "Abrir chat ANAR",
        url = "https://chat.anar.org/"
    ),
    SupportChatResource(
        name = "Chat de la Línea 024",
        provider = "Ministerio de Sanidad · Cruz Roja",
        group = "España",
        coverage = "Toda España",
        audience = "Personas con pensamientos o riesgo de conducta suicida, y familiares o personas cercanas.",
        details = "Acceso al chat oficial de la Línea 024. La línea telefónica 024 es gratuita, confidencial y está disponible 24 horas.",
        actionLabel = "Abrir chat 024",
        url = "https://www2.cruzroja.es/web/cruzroja/chat-linea024"
    ),
    SupportChatResource(
        name = "Obro Feel",
        provider = "Generalitat de Catalunya · Fundació Ajuda i Esperança",
        group = "Cataluña",
        coverage = "Cataluña",
        audience = "Adolescentes y jóvenes de 14 a 29 años.",
        details = "Acompañamiento emocional gratuito y confidencial por WhatsApp.",
        actionLabel = "Abrir WhatsApp de Obro Feel",
        url = "https://wa.me/34680354155"
    ),
    SupportChatResource(
        name = "Chat de apoyo emocional para jóvenes",
        provider = "Ajuntament de Barcelona · Fundació Ajuda i Esperança",
        group = "Cataluña",
        coverage = "Ciudad de Barcelona",
        audience = "Jóvenes de 14 a 25 años y personas de su entorno.",
        details = "Apoyo gratuito y confidencial por WhatsApp. El servicio municipal indica disponibilidad 24/7.",
        actionLabel = "Abrir WhatsApp de Barcelona",
        url = "https://wa.me/34679333363"
    ),
    SupportChatResource(
        name = "061 Salut Respon",
        provider = "Sistema d'Emergències Mèdiques · Generalitat de Catalunya",
        group = "Cataluña",
        coverage = "Cataluña",
        audience = "Población general; canal de consultas de salud, no exclusivo de salud mental.",
        details = "Dispone de un chat interactivo para consultas y, si hace falta, contacto en línea con un profesional.",
        actionLabel = "Ver cómo acceder al chat",
        url = "https://sem.gencat.cat/ca/061-salut-respon/com-shi-pot-accedir/"
    ),
    SupportChatResource(
        name = "Chat de la Esperanza",
        provider = "Teléfono de la Esperanza · entidad social",
        group = "España",
        coverage = "Servicio online",
        audience = "Especialmente dirigido a jóvenes menores de 29 años; también accesible a personas con dificultades del habla.",
        details = "Servicio de orientación por chat. Consulta la página oficial para conocer el acceso y la disponibilidad actuales.",
        actionLabel = "Ver el chat de la Esperanza",
        url = "https://telefonodelaesperanza.org/intervencion-en-crisis"
    ),
    SupportChatResource(
        name = "Atención psicológica para jóvenes",
        provider = "Comunidad de Madrid · servicio público",
        group = "Otros territorios",
        coverage = "Comunidad de Madrid",
        audience = "Jóvenes de 14 a 30 años; también familiares, amistades y profesionales de juventud.",
        details = "Atención gratuita por WhatsApp. Horario publicado: todos los días, de 13:00 a 22:00.",
        actionLabel = "Abrir WhatsApp de Madrid",
        url = "https://wa.me/34900143000"
    ),
    SupportChatResource(
        name = "Extremadura Responde",
        provider = "Servicio Extremeño de Salud · servicio público",
        group = "Otros territorios",
        coverage = "Extremadura",
        audience = "Adolescentes y jóvenes de 10 a 30 años.",
        details = "Apoyo psicológico gratuito por WhatsApp, chat web, videollamada, correo y teléfono. Atención profesional directa de 11:00 a 18:00; fuera de ese horario se programan consultas.",
        actionLabel = "Abrir WhatsApp de Extremadura",
        url = "https://wa.me/34911987874"
    )
)

@Composable
fun SupportChats(navController: NavHostController) {
    val context = LocalContext.current

    ScreenLayout(
        title = "Chats de apoyo",
        onBack = { navController.popBackStack() }
    ) {
        Text(
            "Accesos a servicios de apoyo de distintas entidades. Elige según tu edad y dónde vives; cada servicio tiene sus propias condiciones.",
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 16.dp),
            shape = RoundedCornerShape(18.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.errorContainer)
        ) {
            Column(Modifier.padding(16.dp)) {
                Text(
                    "Si hay peligro inmediato",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    "Llama al 112. Los chats de esta lista no son un servicio de emergencias.",
                    style = MaterialTheme.typography.bodyMedium,
                    modifier = Modifier.padding(top = 4.dp)
                )
                Button(
                    onClick = { openPhoneDialer(context, "112") },
                    modifier = Modifier.padding(top = 10.dp),
                    shape = RoundedCornerShape(14.dp)
                ) {
                    Text("Llamar al 112")
                }
            }
        }

        Text(
            "España",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.SemiBold,
            modifier = Modifier.padding(top = 24.dp, bottom = 6.dp)
        )
        supportChatResources.filter { it.group == "España" }
            .forEach { resource ->
                SupportChatCard(resource) { openSupportUrl(context, resource.url) }
            }

        Text(
            "Cataluña y Barcelona",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.SemiBold,
            modifier = Modifier.padding(top = 20.dp, bottom = 6.dp)
        )
        supportChatResources.filter { it.group == "Cataluña" }
            .forEach { resource ->
                SupportChatCard(resource) { openSupportUrl(context, resource.url) }
            }

        Text(
            "Otros territorios",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.SemiBold,
            modifier = Modifier.padding(top = 20.dp, bottom = 6.dp)
        )
        supportChatResources.filter { it.group == "Otros territorios" }
            .forEach { resource ->
                SupportChatCard(resource) { openSupportUrl(context, resource.url) }
            }

        Spacer(Modifier.height(8.dp))
        Text(
            "La conversación se abrirá en la web o aplicación del servicio; MentalHealthCare no recibe tus mensajes. Revisa en la página oficial los requisitos y horarios, que pueden cambiar. Este directorio reúne recursos verificados, pero no garantiza incluir todos los servicios locales.",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Composable
private fun SupportChatCard(resource: SupportChatResource, onOpen: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 5.dp),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(5.dp)
        ) {
            Text(resource.name, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
            Text(resource.provider, style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.primary)
            Text("Cobertura: ${resource.coverage}", style = MaterialTheme.typography.bodySmall)
            Text("Dirigido a: ${resource.audience}", style = MaterialTheme.typography.bodyMedium)
            Text(
                resource.details,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            OutlinedButton(
                onClick = onOpen,
                modifier = Modifier
                    .align(Alignment.End)
                    .padding(top = 4.dp),
                shape = RoundedCornerShape(14.dp)
            ) {
                Text(resource.actionLabel)
            }
        }
    }
}

private fun openSupportUrl(context: Context, url: String) {
    try {
        context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url)))
    } catch (_: ActivityNotFoundException) {
        Toast.makeText(context, "No se encontró una aplicación para abrir este recurso.", Toast.LENGTH_SHORT).show()
    }
}

private fun openPhoneDialer(context: Context, number: String) {
    try {
        context.startActivity(Intent(Intent.ACTION_DIAL, Uri.fromParts("tel", number, null)))
    } catch (_: ActivityNotFoundException) {
        Toast.makeText(context, "No se encontró una aplicación para realizar llamadas.", Toast.LENGTH_SHORT).show()
    }
}
