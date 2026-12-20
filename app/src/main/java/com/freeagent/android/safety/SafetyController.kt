package com.freeagent.android.safety

/**
 * Central policy gate. Never execute raw model output directly.
 * Sensitive actions require an explicit, visible user confirmation.
 */
class SafetyController {
    fun requiresConfirmation(actionType: String): Boolean =
        actionType in setOf("send_message", "make_payment", "delete_data", "purchase")
}
