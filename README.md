# My AI Pro (Android starter project)

A small, offline Free Fire MAX practice companion with:
- Tap-based aim/reaction practice
- Sensitivity starting-point guide
- HUD comfort tips

It intentionally does **not** include ESP, aimbot, game-memory access, overlays, macros, or automated aiming. Those can compromise accounts and violate game rules.

## Build
Open this folder in Android Studio and build `app` > `assembleDebug`.
The APK output is `app/build/outputs/apk/debug/app-debug.apk`.

The included GitHub Actions workflow can build the APK after Gradle wrapper files (`gradlew`, `gradlew.bat`, and `gradle/wrapper/*`) are added by Android Studio or the Gradle wrapper task.
