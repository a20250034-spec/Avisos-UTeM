# Política de privacidad de AvisosApp

**Última actualización:** 2 de diciembre de 2026
**Desarrollador:** Oscar Zarate Galiz

AvisosApp es una aplicación escolar que muestra avisos y envía notificaciones a los alumnos. Esta política explica qué datos usa la app y para qué.

## 1. Datos que se recopilan

AvisosApp **no pide cuentas de usuario y no recopila datos personales** como nombre, correo, teléfono, ubicación, contactos, fotos ni archivos.

El único dato técnico que se genera es el **token de Firebase Cloud Messaging (FCM)**. Es un identificador aleatorio que Google asigna a la instalación de la app para poder entregarle notificaciones. No contiene datos personales y no permite identificar a la persona.

## 2. Para qué se usan

| Dato | Uso |
|---|---|
| Token FCM | Entregar notificaciones push con avisos escolares al dispositivo |
| Consulta a la API de avisos | Descargar la lista de avisos para mostrarla en la app |

La app no usa los datos para publicidad, no crea perfiles de usuario y no vende ni comparte información con terceros para fines comerciales.

## 3. Servicios de terceros

La app usa **Firebase Cloud Messaging**, de Google, para enviar notificaciones. Google procesa el token FCM según su propia política de privacidad: https://policies.google.com/privacy

## 4. Permisos de la app

| Permiso | Para qué se usa |
|---|---|
| `INTERNET` | Consultar el servidor de avisos y recibir notificaciones |
| `POST_NOTIFICATIONS` | Mostrar las notificaciones en Android 13 o superior; el usuario puede negarlo |

La app no pide ubicación, cámara, micrófono, contactos ni almacenamiento.

## 5. Conservación y eliminación

La app no guarda datos personales en el dispositivo ni en el servidor. El token FCM se elimina al desinstalar la app. El usuario puede desactivar las notificaciones en cualquier momento desde **Ajustes → Apps → AvisosApp → Notificaciones**.

## 6. Menores de edad

La app está dirigida a estudiantes de nivel universitario y no recopila información de ningún usuario, incluidos menores de edad.

## 7. Cambios a esta política

Cualquier cambio se publicará en este mismo documento, actualizando la fecha de arriba.

## 8. Contacto

Para dudas sobre esta política, abre un *issue* en el repositorio: https://github.com/a20250034-spec/Avisos-UTeM/issues
