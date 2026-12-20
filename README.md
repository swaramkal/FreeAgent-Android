# FreeAgent Android — Stage 1.1

Stage 1.1 adds tap-to-open behavior to the floating assistant. Tap the FA bubble to show a placeholder panel; drag it to reposition it. Tap Close to dismiss the panel.

The panel is not yet connected to Qwen and does not inspect or control other apps.

## Build
Push this project to GitHub and run the **Build Android debug APK** workflow under Actions. Download the `FreeAgent-debug-apk` artifact and install `app-debug.apk`.

## Next
Stage 2 integrates Qwen 2.5 1.5B Instruct in GGUF format through llama.cpp/JNI. Model weights will be downloaded separately and are not bundled in the APK.
