package com.freeagent.android.agent

data class AgentPlan(val summary: String, val actions: List<AgentAction>)
sealed interface AgentAction {
    data class OpenApp(val packageName: String) : AgentAction
    data class Speak(val text: String) : AgentAction
    data class AskConfirmation(val reason: String) : AgentAction
}
