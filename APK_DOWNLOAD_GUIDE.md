# RBSE 10th Master — Offline APK Build & Export Guide

This Android application is 100% offline and does not require an internet connection at runtime.

## Where the APK is generated in the source workspace
When Gradle builds the project (`compile_applet` or `gradle assembleDebug`), the installable debug APK is generated at:

`app/build/outputs/apk/debug/app-debug.apk`

## How to download and test on your Android phone
1. In the **Google AI Studio** top/settings menu, choose **Build / Generate APK** (or **Export Project**) to download the compiled `.apk` file directly to your computer or phone.
2. You can also test the app immediately right here in the browser using the **Streaming Android Emulator** preview.
