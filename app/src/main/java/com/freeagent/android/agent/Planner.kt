package com.freeagent.android.agent

/**
 * Stage 2 integration point.
 * The local Qwen model will produce a constrained action plan.
 * Plans must be validated before any Android action is executed.
 */
data class AgentPlan(val summary: String, val actions: List<AgentAction>)

sealed interface AgentAction {
    data class OpenApp(val packageName: String) : AgentAction
    data class Speak(val text: String) : AgentAction
    data class AskConfirmation(val reason: String) : AgentAction
}
