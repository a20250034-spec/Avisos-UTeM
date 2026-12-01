package com.utem.avisosapp

import android.Manifest
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.firebase.messaging.FirebaseMessaging
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    companion object {
        // Filtra Logcat por este texto para ver solo los mensajes de la app
        const val TAG = "AvisosApp"
    }

    private lateinit var txtEstado: TextView
    private val adapter = AvisosAdapter()

    // Pide el permiso de notificaciones (Android 13+)
    private val permisoNotificaciones = registerForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { concedido ->
        Log.d(TAG, "Permiso de notificaciones concedido: $concedido")
        if (!concedido) {
            Toast.makeText(this, "Sin permiso no verás las notificaciones", Toast.LENGTH_LONG).show()
        }
    }

    // ERROR A PROPÓSITO (práctica guiada): pide un permiso que NO está en el Manifest
    private val permisoNoDeclarado = registerForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { concedido ->
        if (!concedido) {
            Log.e(
                TAG,
                "ERROR provocado: se pidió ACCESS_FINE_LOCATION pero no está declarado " +
                    "en AndroidManifest.xml, así que Android lo rechazó automáticamente."
            )
            Toast.makeText(this, "Error generado: revisa Logcat (AvisosApp)", Toast.LENGTH_SHORT).show()
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val barras = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(barras.left + 32, barras.top + 32, barras.right + 32, barras.bottom + 32)
            insets
        }

        NotificationHelper.crearCanal(this)

        txtEstado = findViewById(R.id.txtEstado)
        val lista = findViewById<RecyclerView>(R.id.listaAvisos)
        lista.layoutManager = LinearLayoutManager(this)
        lista.adapter = adapter

        findViewById<Button>(R.id.btnActualizar).setOnClickListener { cargarAvisos() }
        findViewById<Button>(R.id.btnToken).setOnClickListener { mostrarToken() }
        findViewById<Button>(R.id.btnError).setOnClickListener {
            permisoNoDeclarado.launch(Manifest.permission.ACCESS_FINE_LOCATION)
        }

        pedirPermisoNotificaciones()
        mostrarToken()
        cargarAvisos()
    }

    private fun pedirPermisoNotificaciones() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU &&
            ContextCompat.checkSelfPermission(this, Manifest.permission.POST_NOTIFICATIONS)
            != PackageManager.PERMISSION_GRANTED
        ) {
            permisoNotificaciones.launch(Manifest.permission.POST_NOTIFICATIONS)
        }
    }

    /** Escribe en Logcat el token FCM; lo necesitas para el mensaje de prueba */
    private fun mostrarToken() {
        FirebaseMessaging.getInstance().token.addOnCompleteListener { tarea ->
            if (tarea.isSuccessful) {
                Log.d(TAG, "Token FCM: ${tarea.result}")
                Toast.makeText(this, "Token FCM escrito en Logcat (AvisosApp)", Toast.LENGTH_SHORT).show()
            } else {
                Log.e(TAG, "No se pudo obtener el token FCM", tarea.exception)
            }
        }
    }

    /** Consume la API de Django con Retrofit */
    private fun cargarAvisos() {
        txtEstado.text = "Cargando avisos..."
        lifecycleScope.launch {
            try {
                val avisos = RetrofitClient.api.obtenerAvisos()
                adapter.actualizar(avisos)
                txtEstado.text = "${avisos.size} avisos recibidos de Django"
                Log.d(TAG, "Avisos recibidos: ${avisos.size}")
            } catch (e: Exception) {
                txtEstado.text = "No se pudo conectar con el servidor Django"
                Log.e(TAG, "Error al consultar /api/avisos/", e)
            }
        }
    }
}
