# MentalHealthCare

Aplicación Android de bienestar emocional creada con Kotlin y Jetpack Compose. Ofrece ejercicios guiados y recursos de apoyo; no sustituye la atención profesional.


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
