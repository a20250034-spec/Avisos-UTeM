package com.utem.avisosapp

import android.util.Log
import com.google.firebase.messaging.FirebaseMessagingService
import com.google.firebase.messaging.RemoteMessage

/**
 * SERVICIO en segundo plano: Android lo despierta cuando llega un mensaje
 * push de Firebase Cloud Messaging, aunque la pantalla de la app no esté abierta.
 */
class MyFirebaseMessagingService : FirebaseMessagingService() {

    override fun onNewToken(token: String) {
        // El token identifica a ESTE dispositivo para enviarle mensajes
        Log.d(MainActivity.TAG, "Nuevo token FCM: $token")
    }

    override fun onMessageReceived(message: RemoteMessage) {
        Log.d(MainActivity.TAG, "Mensaje FCM recibido de: ${message.from}")

        val titulo = message.notification?.title ?: message.data["titulo"] ?: "Nuevo aviso"
        val cuerpo = message.notification?.body ?: message.data["mensaje"] ?: ""

        Log.d(MainActivity.TAG, "Notificación -> $titulo: $cuerpo")
        NotificationHelper.mostrar(this, titulo, cuerpo)
    }
}
