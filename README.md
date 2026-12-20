# FreeAgent Android — Stage 1

A starter Android shell for a hybrid, floating AI assistant.

## Current Stage 1 scope
- Native Kotlin + Jetpack Compose app shell.
- User-controlled floating overlay bubble.
- Overlay permission is requested through Android Settings.
- Placeholder interfaces for local model, planning and safety.
- GitHub Actions debug APK build.

## Not implemented yet
- Qwen model inference.
- Voice input or speech output.
- Screen capture, OCR or accessibility automation.
- Cloud provider integration.
- Persistent memory.

The floating bubble is only a draggable placeholder. It does not read the screen or control other apps.

## Build with GitHub Actions
1. Create a GitHub repository named `FreeAgent-Android`.
2. Upload/push all files from this project to the repository root.
3. Open the repository's **Actions** tab.
4. Select **Build Android debug APK**.
5. Press **Run workflow** (or push to `main`).
6. Open the completed workflow run and download the `FreeAgent-debug-apk` artifact.
7. Extract it on your phone and install `app-debug.apk`.

## Build locally in Termux (optional)
A full Android Gradle build in Termux can be awkward because Android SDK/Gradle setup varies by device. GitHub Actions is the recommended build path.

If you have a working JDK 17, Android SDK and Gradle 8.9 environment:
```bash
gradle :app:assembleDebug
```

## Install on POCO
1. Download and extract the APK artifact.
2. Open `app-debug.apk`.
3. If Android asks, allow installation from that source.
4. Launch FreeAgent.
5. Tap **Grant overlay permission** and enable "Display over other apps".
6. Return to FreeAgent and tap **Show floating assistant**.
7. Drag the `FA` bubble around the screen. Tap **Hide floating assistant** in the app to remove it.

## Model plan
Target model: Qwen2.5-1.5B-Instruct, GGUF Q4_K_M.
Model weights will be downloaded separately in Stage 2 and stored in app-private storage. No API key is needed for local inference. Hybrid cloud features, if added later, will be optional and disabled unless configured by the user.

## Safety
The model must never directly execute arbitrary shell commands or raw UI actions. Every action will be parsed against an allowlisted schema and checked by a safety controller. Payments, messages, purchases, deletion and other consequential actions require explicit confirmation.
