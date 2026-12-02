# Free Fire AI Coach — Android starter

This is the first Android MVP foundation for a live coaching app.

## Included
- Kotlin Android app
- Android MediaProjection consent flow
- Foreground media-projection service
- Local frame acquisition pipeline (frames are immediately released; no video is saved)

## Not included yet
This is **not yet an AI coach**. It does not currently detect enemies, headshots, mistakes, sensitivity, HUD quality, or finger touches. Those require a vision model, game-specific evaluation logic, and carefully validated touch telemetry. Android does not generally expose another app's raw touch events to an ordinary app.

## Build
1. Open this folder in Android Studio.
2. Install Android SDK Platform 35 and a compatible JDK (17).
3. Let Android Studio sync Gradle.
4. Build > Build Bundle(s) / APK(s) > Build APK(s).
5. Install the debug APK on your Android phone.

## Test
Open the app, tap START LIVE CAPTURE, approve Android's screen-sharing prompt, then switch to Free Fire. Stop the session from the app or Android's screen-capture controls.

Use only for permitted gameplay coaching. This app does not modify game files, automate inputs, or inject code.
