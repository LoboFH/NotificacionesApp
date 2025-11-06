package com.tuapp.notificaciones

import android.Manifest
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat
import com.tuapp.notificaciones.utils.AppNotificationManager
import com.tuapp.notificaciones.utils.NotificationHelper

/**
 * MainActivity - La Estrella del Show
 * Esta es la pantalla principal donde todo sucede.
 */
class MainActivity : ComponentActivity() {

    // Lanzador de permisos - Nuestro "portero de seguridad"
    private val requestPermissionLauncher = registerForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { isGranted: Boolean ->
        if (isGranted) {
            println("¡Permiso concedido! Ahora podemos notificar")
        } else {
            println("X Permiso denegado. El usuario no quiere notificaciones")
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // 1. Crear el canal de notificaciones (solo se hace una vez)
        NotificationHelper.createNotificationChannel(this)

        // 2. Pedir permiso si es necesario (Android 13+)
        checkAndRequestNotificationPermission()

        // 3. Configurar la interfaz con Jetpack Compose
        setContent {
            // Usaremos un tema simple para este ejemplo
            MaterialTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    NotificationScreen(context = this)
                }
            }
        }
    }

    /**
     * Verifica y solicita el permiso de notificaciones
     * Es como pedirle permiso a tu profesor para ir al baño:
     * Si ya te lo dio, entras. Si no, tienes que preguntar.
     */
    private fun checkAndRequestNotificationPermission() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            when {
                ContextCompat.checkSelfPermission(
                    this,
                    Manifest.permission.POST_NOTIFICATIONS
                ) == PackageManager.PERMISSION_GRANTED -> {
                    println("Ya tenemos permiso para notificar")
                }
                else -> {
                    // Pedir permiso al usuario
                    requestPermissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
                }
            }
        }
    }
}

/**
 * Pantalla principal de la app
 * Aquí es donde creamos la interfaz visual
 */
@Composable
fun NotificationScreen(context: ComponentActivity) {

    // Estado para contar notificaciones enviadas
    var notificationCount by remember { mutableStateOf(0) }

    // Instancia de nuestro gestor de notificaciones
    val notificationManager = remember { AppNotificationManager(context) }

    // Contenedor principal
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        // Título principal
        Text(
            text = "Notificaciones Inteligentes",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center,
            color = MaterialTheme.colorScheme.primary
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Descripción
        Text(
            text = "¡Envía recordatorios motivadores para no olvidar tus estudios!",
            fontSize = 16.sp,
            textAlign = TextAlign.Center,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(horizontal = 32.dp)
        )

        Spacer(modifier = Modifier.height(48.dp))

        // Botón principal - ¡EL BOTÓN MÁGICO!
        Button(
            onClick = {
                // Obtener mensaje aleatorio
                val (title, message) = notificationManager.getRandomMotivationalMessage()

                // Enviar notificación
                notificationManager.sendMotivationalNotification(
                    title = title,
                    message = message
                )

                // Incrementar contador
                notificationCount++
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.primary
            )
        ) {
            Text(
                text = "Enviar Notificación Motivadora",
                fontSize = 16.sp,
                fontWeight = FontWeight.SemiBold
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Contador de notificaciones
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.secondaryContainer
            )
        ) {
            Column(
                modifier = Modifier
                    .padding(16.dp)
                    .fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "Notificaciones Enviadas",
                    fontSize = 14.sp,
                    color = MaterialTheme.colorScheme.onSecondaryContainer
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "$notificationCount",
                    fontSize = 48.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )
            }
        }
    }
}