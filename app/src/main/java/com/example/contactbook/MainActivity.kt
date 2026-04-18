package com.example.contactbook

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.core.net.toUri // Импорт для KTX расширения

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    ContactScreen()
                }
            }
        }
    }
}

// Используем .toUri() везде
fun callPhone(context: Context, phoneNumber: String) {
    val intent = Intent(Intent.ACTION_DIAL, "tel:$phoneNumber".toUri())
    if (intent.resolveActivity(context.packageManager) != null) {
        context.startActivity(intent)
    } else {
        Toast.makeText(context, "Нет приложения для звонков", Toast.LENGTH_SHORT).show()
    }
}

fun sendEmail(context: Context, email: String, subject: String, body: String) {
    val intent = Intent(Intent.ACTION_SENDTO).apply {
        data = "mailto:".toUri()
        putExtra(Intent.EXTRA_EMAIL, arrayOf(email))
        putExtra(Intent.EXTRA_SUBJECT, subject)
        putExtra(Intent.EXTRA_TEXT, body)
    }

    if (intent.resolveActivity(context.packageManager) != null) {
        context.startActivity(intent)
    } else {
        Toast.makeText(context, "Нет почтового приложения", Toast.LENGTH_SHORT).show()
    }
}

fun showOnMap(context: Context, latitude: Double, longitude: Double, label: String) {
    val geoUri = "geo:0,0?q=$latitude,$longitude($label)".toUri()
    val intent = Intent(Intent.ACTION_VIEW, geoUri)

    if (intent.resolveActivity(context.packageManager) != null) {
        context.startActivity(intent)
    } else {
        Toast.makeText(context, "Нет приложения для карт", Toast.LENGTH_SHORT).show()
    }
}

fun shareContact(context: Context, text: String) {
    val sendIntent = Intent(Intent.ACTION_SEND).apply {
        type = "text/plain"
        putExtra(Intent.EXTRA_TEXT, text)
    }

    if (sendIntent.resolveActivity(context.packageManager) != null) {
        val chooser = Intent.createChooser(sendIntent, "Поделиться контактом через...")
        context.startActivity(chooser)
    } else {
        Toast.makeText(context, "Нет приложения для отправки текста", Toast.LENGTH_SHORT).show()
    }
}

@Composable
fun ContactScreen() {
    val context = LocalContext.current

    val phoneNumber = "+7 (495) 123-45-67"
    val email = "contact@example.com"
    val officeLat = 60.0237
    val officeLon = 30.2289
    val officeLabel = "Наш офис"
    val shareText = "Контакт: $phoneNumber, $email"

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp, Alignment.CenterVertically)
    ) {
        Button(
            onClick = { callPhone(context, phoneNumber) },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("📞 Позвонить")
        }

        Button(
            onClick = { sendEmail(context, email, "Обращение", "") },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("✉️ Написать email")
        }

        Button(
            onClick = { showOnMap(context, officeLat, officeLon, officeLabel) },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("🗺️ Показать офис на карте")
        }

        Button(
            onClick = { shareContact(context, shareText) },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("🔗 Поделиться контактом")
        }
    }
}


@Preview(showBackground = true)
@Composable
fun PreviewContactScreen() {
    MaterialTheme {
        Surface(modifier = Modifier.fillMaxSize()) {  // ← здесь нет цвета фона
            ContactScreen()
        }
    }
}