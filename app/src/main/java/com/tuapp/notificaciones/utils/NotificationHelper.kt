package com.tuapp.notificaciones.utils

import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.os.Build

/**
 * NotificationHelper - El Maestro de Ceremonias de tus Notificaciones
 * Esta clase es como el director de una orquesta: coordina todo
 */
object NotificationHelper {

    // Constantes - Como las "etiquetas" de tus cajas
    const val CHANNEL_ID = "estudio_recordatorios_channel"
    const val CHANNEL_NAME = "Recordatorios de Estudio"
    const val CHANNEL_DESCRIPTION = "Notificaciones motivadoras para no olvidar tus estudios"
    const val NOTIFICATION_ID = 1001

    /**
     * Crea el canal de notificaciones
     * Solo necesitas hacerlo UNA vez
     * @param context El contexto de tu app
     */
    fun createNotificationChannel(context: Context) {
        // Solo Android 8.0+ (API 26) necesita canales
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {

            // Definimos la IMPORTANCIA
            val importance = NotificationManager.IMPORTANCE_HIGH

            // Creamos el canal con sus características
            val channel = NotificationChannel(
                CHANNEL_ID,
                CHANNEL_NAME,
                importance
            ).apply {
                description = CHANNEL_DESCRIPTION
                enableLights(true) // LED de notificación
                enableVibration(true) // Vibración
                setShowBadge(true) // Muestra el "numerito" en el icono
            }

            // Registramos nuestro canal en el sistema
            val notificationManager =
                context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
            notificationManager.createNotificationChannel(channel)
        }
    }
}