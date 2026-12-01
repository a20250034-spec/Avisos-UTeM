# AvisosApp · Semana 13 – Cierre Unidad III

App Android (Kotlin) que:

- **Recibe notificaciones push** con Firebase Cloud Messaging mediante un **servicio** en segundo plano (`MyFirebaseMessagingService`). Llegan aunque la app esté cerrada.
- **Consume una API en Django** (`GET /api/avisos/`) con Retrofit y muestra los avisos en una lista.
- Escribe en **Logcat** (etiqueta `AvisosApp`) el token FCM, los avisos recibidos y los errores.

Materia: Desarrollo de Aplicaciones Móviles · UTeM · Grupo E-DAPM-2
Alumno: Oscar Zarate Galiz

## Estructura

```
Avisos-UTeM/
├── backend/            # API en Django
├── android-app/        # Proyecto de Android Studio (lo creas en el paso 2)
├── android-archivos/   # Archivos para copiar dentro de android-app/
├── docs/               # Reporte técnico
└── evidencias/         # Capturas de pantalla y Logcat
```

## 1. Backend Django

```bash
cd backend
python -m venv venv
venv\Scripts\activate          # Windows  (Linux/Mac: source venv/bin/activate)
pip install -r requirements.txt
python manage.py migrate
python manage.py loaddata avisos_iniciales
python manage.py createsuperuser   # opcional, para agregar avisos en /admin
python manage.py runserver 0.0.0.0:8000
```

Prueba en el navegador: http://127.0.0.1:8000/api/avisos/

## 2. Proyecto Android

1. Android Studio → **New Project → Empty Views Activity**
   - Name: `AvisosApp`
   - Package name: `com.utem.avisosapp`
   - Save location: `Avisos-UTeM/android-app`
   - Language: Kotlin · Minimum SDK: API 24 · Build configuration language: Kotlin DSL
2. Copia el contenido de `android-archivos/app/src/main/` sobre `android-app/app/src/main/`, reemplazando los archivos.
3. Agrega a Gradle lo que dice `android-archivos/app/DEPENDENCIAS_build.gradle.kts.txt`.

## 3. Firebase

1. https://console.firebase.google.com → Crear proyecto.
2. Agregar app **Android** con el paquete `com.utem.avisosapp`.
3. Descarga `google-services.json` y ponlo en `android-app/app/`. **Ese archivo está en .gitignore y no se sube.**
4. Pulsa **Sync Now** en Android Studio.

## 4. Probar

1. Con Django corriendo, ejecuta la app en el emulador. Debe mostrar 3 avisos.
2. En **Logcat** filtra por `AvisosApp` y copia el texto que sigue a `Token FCM:`.
3. Firebase Console → **Messaging** → Nueva campaña → Notificación → "Enviar mensaje de prueba" → pega el token.
4. Cierra la app y vuelve a enviar: la notificación debe llegar igual.
5. Pulsa **Provocar error (Logcat)** y captura la línea roja en Logcat.

## 5. Flujo Git

```bash
git init -b main
git add .
git commit -m "Proyecto base: backend Django y app Android"
git remote add origin https://github.com/TU_USUARIO/Avisos-UTeM.git
git push -u origin main

git checkout -b feature/notificaciones
# ... servicio FCM, notificaciones, Retrofit ...
git add .
git commit -m "Agrega notificaciones FCM y consumo de la API de avisos"
git push origin feature/notificaciones
```

En GitHub: **Compare & pull request** → describe los cambios → **Merge pull request** a `main`.

## Permisos

| Permiso | Para qué |
|---|---|
| `INTERNET` | Consultar la API de Django |
| `POST_NOTIFICATIONS` | Mostrar notificaciones (Android 13+) |
