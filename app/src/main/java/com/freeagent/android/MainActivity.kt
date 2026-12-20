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
                Scaffold { padding ->
                    Column(
                        modifier = Modifier.padding(padding).padding(24.dp),
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        Text("FreeAgent Android", style = MaterialTheme.typography.headlineMedium)
                        Text("Stage 1.1 · Floating assistant interaction")
                        Text("AI model: Qwen 2.5 1.5B Instruct. Local model integration is planned for Stage 2.")
                        Text(if (Settings.canDrawOverlays(this@MainActivity))
                            "Overlay permission: granted" else "Overlay permission: not granted")
                        Button(onClick = {
                            if (!Settings.canDrawOverlays(this@MainActivity)) {
                                startActivity(Intent(
                                    Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
                                    Uri.parse("package:$packageName")
                                ))
                            } else {
                                startService(Intent(this@MainActivity, FloatingAssistantService::class.java))
                            }
                        }) { Text("Show floating assistant") }
                        OutlinedButton(onClick = {
                            stopService(Intent(this@MainActivity, FloatingAssistantService::class.java))
                        }) { Text("Hide floating assistant") }
                        Text("Tap the FA bubble to open its placeholder panel. Drag it to move it.")
                        Text("The panel is not connected to AI yet and cannot inspect or control other apps.")
                    }
                }
            }
        }
    }
}
