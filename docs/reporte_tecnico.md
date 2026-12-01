# Reporte técnico · Semana 13 – Cierre Unidad III

**Alumno:** Oscar Zarate Galiz · **Grupo:** 4-DSM-1 / E-DAPM-2
**Materia:** Desarrollo de Aplicaciones Móviles · **Docente:** Mtro. Juan Manuel Fernández Álvarez
**Repositorio:** https://github.com/TU_USUARIO/Avisos-UTeM

## 1. Descripción de la app

AvisosApp muestra avisos escolares. La app consulta una API hecha en Django para obtener la lista de avisos y recibe notificaciones push de Firebase Cloud Messaging, incluso con la app cerrada, gracias a un servicio en segundo plano.

## 2. Arquitectura

- **App Android (Kotlin):** `MainActivity` muestra la lista y `MyFirebaseMessagingService` es el servicio que recibe los mensajes push. `NotificationHelper` crea el canal y muestra la notificación con `NotificationCompat`.
- **Backend (Django):** el modelo `Aviso` y la vista `lista_avisos` responden JSON en `/api/avisos/`. La app nunca accede a la base de datos directamente.
- **Firebase Cloud Messaging:** envía los mensajes al dispositivo usando su token.

## 3. Librerías utilizadas

| Librería | Uso |
|---|---|
| Firebase Messaging (BOM 33.7.0) | Recibir notificaciones push |
| Retrofit 2.11.0 + Gson | Consumir la API de Django y convertir JSON a objetos |
| RecyclerView | Mostrar la lista de avisos |
| Lifecycle Runtime KTX | Corrutinas (`lifecycleScope`) para la petición de red |
| Material Components | Tarjetas y botones |
| Django | Backend y API JSON |

## 4. Permisos

| Permiso | Motivo |
|---|---|
| `INTERNET` | Necesario para consultar `/api/avisos/` |
| `POST_NOTIFICATIONS` | Necesario en Android 13+ para mostrar notificaciones |

**Permiso que sobraba:** _(ej. `ACCESS_FINE_LOCATION`)_. Se quitó porque la app no usa la ubicación. Pedir permisos de más genera desconfianza en los usuarios y en Google Play.

## 5. Depuración con Logcat

- Filtro usado: `AvisosApp`.
- **Llegada de la notificación:** _(pegar captura del Logcat con "Mensaje FCM recibido")_
- **Error provocado:** con el botón "Provocar error" la app pide `ACCESS_FINE_LOCATION`, que no está en el Manifest. Android lo rechaza y Logcat muestra el error en rojo. _(pegar captura)_
- **Otro error encontrado durante el desarrollo:** _(describe uno real, ej. "Django apagado → Logcat mostró ConnectException en /api/avisos/; se solucionó iniciando runserver 0.0.0.0:8000")_

## 6. Seguridad

- `google-services.json`, `.env` y las llaves de firma están en `.gitignore`.
- La `SECRET_KEY` de Django se lee de una variable de entorno.
- HTTP sin cifrar solo se permite hacia el servidor local de pruebas (`network_security_config.xml`).

## 7. Flujo en GitHub

Rama `feature/notificaciones` → commits → pull request → merge a `main`. _(pegar captura del PR fusionado)_

## 8. Evidencias

1. App mostrando los avisos de Django.
2. Notificación recibida con la app cerrada.
3. Logcat con el token y la llegada del mensaje.
4. Logcat con el error provocado.
5. Pull request fusionado en GitHub.
