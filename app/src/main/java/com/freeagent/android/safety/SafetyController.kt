package com.freeagent.android.safety

class SafetyController {
    fun requiresConfirmation(actionType: String): Boolean =
        actionType in setOf("send_message", "make_payment", "delete_data", "purchase")
}
