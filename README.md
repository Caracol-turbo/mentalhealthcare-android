# MentalHealthCare

Aplicación Android de bienestar emocional creada con Kotlin y Jetpack Compose. Ofrece ejercicios guiados y recursos de apoyo; no sustituye la atención profesional.

## Funciones implementadas

- Registro rápido del estado de ánimo desde el inicio.
- Diario emocional con notas, selección de fecha y opciones para editar y borrar entradas. Los datos se guardan en el dispositivo.
- Lista local de personas de confianza con acceso al marcador telefónico.
- Teléfonos de apoyo para España (024, Teléfono de la Esperanza, ANAR y 112).
- Respiración guiada, técnica 5-4-3-2-1 y ejercicios breves de regulación emocional.
- Enlaces a recursos de UNICEF y del Ministerio de Sanidad.

## Compilar

Requisitos: JDK 17, Gradle 8.2.x y Android SDK Platform 34 con Android Build Tools 34. Configura `ANDROID_HOME` o `ANDROID_SDK_ROOT` para que apunte al SDK.

En Linux o macOS, desde la raíz del proyecto:

```bash
gradle --no-daemon :app:assembleDebug
```

En Windows PowerShell:

```powershell
gradle --no-daemon :app:assembleDebug
```

El APK de depuración aparece en `app/build/outputs/apk/debug/app-debug.apk`.

## Logo

El recurso editable vectorial está en [`assets/mentalhealthcare-logo.svg`](assets/mentalhealthcare-logo.svg). La app también conserva la versión Android Vector Drawable en `app/src/main/res/drawable/ic_plant_logo.xml`.

## Pendiente de definir antes de publicar

- Confirmar si la app debe localizar teléfonos y recursos según el país; los teléfonos actuales son de España.
- Revisar los enlaces externos y el contenido de apoyo antes de una publicación.
- Definir si se necesitan funciones adicionales como sincronización, exportación o copias de seguridad. El diario y los contactos actualmente se almacenan solo en el dispositivo.
- Preparar firma, ficha de tienda, capturas y política de privacidad si se va a distribuir públicamente.
