# MentalHealthCare

Aplicación Android de bienestar emocional creada con Kotlin y Jetpack Compose. Ofrece ejercicios guiados y recursos de apoyo; no sustituye la atención profesional.


## Compilar

Requisitos: JDK 17 y Android SDK Platform 34 con Android Build Tools 34. El Gradle Wrapper del proyecto usa Gradle 8.5; no hace falta instalar Gradle globalmente. Configura `ANDROID_HOME` o `ANDROID_SDK_ROOT` para que apunte al SDK.

En Linux o macOS, desde la raíz del proyecto:

```bash
./gradlew --no-daemon :app:assembleDebug
```

En Windows PowerShell:

```powershell
$env:JAVA_HOME = "C:\Program Files\Eclipse Adoptium\jdk-17.0.21.9-hotspot"
$env:Path = "$env:JAVA_HOME\bin;$env:Path"
.\gradlew.bat --no-daemon :app:assembleDebug
```

El APK de depuración aparece en `app/build/outputs/apk/debug/app-debug.apk`.
