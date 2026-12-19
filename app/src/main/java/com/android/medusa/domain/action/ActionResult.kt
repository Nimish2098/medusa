package com.android.medusa.domain.action

sealed class ActionResult {

    data object Success : ActionResult()

    data class Failure(
        val message: String
    ) : ActionResult()

    data class Message(
        val text: String
    ) : ActionResult()
}
