# AvisosApp

App Android para recibir **avisos escolares**: muestra la lista de avisos publicados por la escuela y envía **notificaciones push** cuando hay uno nuevo, incluso con la app cerrada.

Producto integrador de **Desarrollo de Aplicaciones Móviles** · Universidad Tecnológica de Manzanillo · Grupo E-DAPM-2 (4-DSM-1)
Autor: **Oscar Zarate Galiz**

[![Release](https://img.shields.io/github/v/release/a20250034-spec/Avisos-UTeM)](https://github.com/a20250034-spec/Avisos-UTeM/releases/latest)

---

## Capturas

| Lista de avisos | Notificación push |
|---|---|
| ![Lista de avisos](evidencias/app-avisos.png) | ![Notificación FCM](evidencias/notificacion-fcm.png) |

## Funciones

- **Lista de avisos** obtenida de una API REST en Django (`GET /api/avisos/`) con Retrofit.
- **Notificaciones push** con Firebase Cloud Messaging, recibidas por un servicio en segundo plano (`MyFirebaseMessagingService`) aunque la app esté cerrada.
- **Depuración con Logcat** (etiqueta `AvisosApp`): token FCM, avisos recibidos y errores.

## Descarga

La versión más reciente está en **[Releases](https://github.com/a20250034-spec/Avisos-UTeM/releases/latest)**:

| Versión | versionCode | Archivo | Uso |
|---|---|---|---|
| 1.1.0 | 2 | `app-release.aab` | Paquete firmado para subir a Google Play |

## Estructura del repositorio

```
Avisos-UTeM/
├── android-app/   # App Android (Kotlin, Android Studio)
├── backend/       # API REST en Django
├── docs/          # Reportes técnicos
├── evidencias/    # Capturas de pantalla
├── PRIVACY.md     # Política de privacidad
└── README.md
```

## Tecnologías

| Parte | Tecnologías |
|---|---|
| App | Kotlin, Android SDK (minSdk 24), Retrofit 2.11 + Gson, RecyclerView, Material Components |
| Notificaciones | Firebase Cloud Messaging (BoM 35.2.0) |
| Backend | Python, Django |
| Control de versiones | Git + GitHub (ramas, pull requests, tags y releases) |

## Cómo ejecutarlo

### 1. Backend (Django)

```bash
cd backend
python -m venv venv
venv\Scripts\activate            # Linux/Mac: source venv/bin/activate
pip install -r requirements.txt
python manage.py migrate
python manage.py loaddata avisos_iniciales
python manage.py runserver 0.0.0.0:8000
```

Prueba en el navegador: http://127.0.0.1:8000/api/avisos/

### 2. Firebase

1. Crea un proyecto en [Firebase Console](https://console.firebase.google.com).
2. Agrega una app Android con el paquete `com.utem.avisosapp`.
3. Descarga `google-services.json` y colócalo en `android-app/app/`. **Este archivo no se sube al repositorio.**

### 3. App Android

1. Abre la carpeta `android-app` en Android Studio y espera el Gradle Sync.
2. Ejecuta en un emulador con **Google Play** (necesario para FCM).
3. La app se conecta a `http://10.0.2.2:8000/`, que es tu PC vista desde el emulador. En un celular físico cambia `BASE_URL` en `ApiService.kt` por la IP de tu PC.

### 4. Probar una notificación

1. En Logcat filtra por `package:mine` y copia el valor de `Token FCM:`.
2. Firebase Console → **Messaging** → Nueva campaña → **Enviar mensaje de prueba** → pega el token.

![Logcat con el token](evidencias/logcat-token.png)

## Compilar la versión release firmada

La firma lee las contraseñas desde un archivo **fuera del repositorio**:

```properties
# C:/Users/<usuario>/keystores/keystore.properties
storeFile=C:/Users/<usuario>/keystores/avisosapp.jks
storePassword=********
keyAlias=avisosapp
keyPassword=********
```

```bash
cd android-app
./gradlew bundleRelease
# Resultado: app/build/outputs/bundle/release/app-release.aab
```

Si el archivo de propiedades no existe, el proyecto compila igual en modo debug.

## Seguridad

- `google-services.json`, `*.jks`, `*.keystore`, `keystore.properties` y `.env` están excluidos con `.gitignore`.
- La `SECRET_KEY` de Django se lee desde una variable de entorno.
- El tráfico HTTP sin cifrar solo se permite hacia el servidor local de pruebas.
- La app solo pide los permisos que usa: `INTERNET` y `POST_NOTIFICATIONS`.

## Historial de versiones

| Versión | versionCode | Fecha | Cambios |
|---|---|---|---|
| 1.0 | 1 | 1 dic 2026 | Lista de avisos desde Django y notificaciones push con FCM |
| 1.1.0 | 2 | 2 dic 2026 | Versionado y firma release con keystore propio; AAB para Google Play |

## Privacidad

Consulta la [política de privacidad](PRIVACY.md).
