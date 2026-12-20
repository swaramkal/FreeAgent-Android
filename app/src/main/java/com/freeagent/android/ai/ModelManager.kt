package com.freeagent.android.ai

/**
 * Stage 2 integration point.
 * Qwen 2.5 1.5B Instruct will be loaded from an app-private model file
 * using a llama.cpp Android/JNI backend. Model weights are not bundled in the APK.
 */
class ModelManager {
    fun isModelInstalled(): Boolean = false
}
