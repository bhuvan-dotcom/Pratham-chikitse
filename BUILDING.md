# Pratham-Chikitse Android App

This repository now contains a native Kotlin Android app for the offline first-aid guide described in `README.md`.

## Open

Open the project root in Android Studio:

```text
C:\Users\USER\Desktop\project54
```

Android Studio will use:

- Application id: `com.prathamchikitse`
- Minimum SDK: 26
- Kotlin Android plugin
- No runtime network permission

## Build

From Android Studio, run **Build > Make Project** or create an APK with **Build > Build Bundle(s) / APK(s) > Build APK(s)**.

If Gradle is available on your PATH, this command also works:

```powershell
gradle :app:assembleDebug
```

## App Features

- Home screen with 20 emergency tiles
- Bilingual Kannada and English labels/content
- Emergency detail screen with step navigation
- Offline Text-to-Speech using Android's local TTS engine
- Offline hospital finder with dialer intents
- No login, no backend, and no internet permission
