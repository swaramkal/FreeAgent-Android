package com.freeagent.android

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.provider.Settings
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.freeagent.android.overlay.FloatingAssistantService

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                var overlayAllowed by remember { mutableStateOf(Settings.canDrawOverlays(this)) }
                Scaffold { padding ->
                    Column(
                        modifier = Modifier.padding(padding).padding(24.dp),
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        Text("FreeAgent Android", style = MaterialTheme.typography.headlineMedium)
                        Text("Stage 1 · Android shell and floating assistant")
                        Text(
                            "AI model: Qwen 2.5 1.5B Instruct (integration comes in Stage 2). " +
                            "No API key is required for the local model."
                        )
                        Text(
                            if (overlayAllowed) "Overlay permission: granted"
                            else "Overlay permission: not granted"
                        )
                        Button(onClick = {
                            if (!Settings.canDrawOverlays(this@MainActivity)) {
                                startActivity(
                                    Intent(
                                        Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
                                        Uri.parse("package:$packageName")
                                    )
                                )
                            } else {
                                startService(Intent(this@MainActivity, FloatingAssistantService::class.java))
                            }
                        }) {
                            Text(if (overlayAllowed) "Show floating assistant" else "Grant overlay permission")
                        }
                        OutlinedButton(onClick = {
                            stopService(Intent(this@MainActivity, FloatingAssistantService::class.java))
                        }) {
                            Text("Hide floating assistant")
                        }
                        Text(
                            "The bubble is currently a UI placeholder. It does not inspect the screen " +
                            "or perform actions. Accessibility automation will be added only with " +
                            "explicit Android permission and user confirmation."
                        )
                    }
                }
            }
        }
    }

    override fun onResume() {
        super.onResume()
        // The permission state is rechecked when the activity is recreated/resumed in later UI iterations.
    }
}
