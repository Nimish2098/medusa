package com.android.medusa.domain.action

import android.content.Context
import com.android.medusa.data.model.ActionType
import com.android.medusa.data.model.DeckAction
import com.android.medusa.services.LocalActionHandler
class ActionDispatcher(
    context: Context
) {

    private val localHandler = LocalActionHandler(
        context.applicationContext
    )

    suspend fun dispatch(action: DeckAction): ActionResult {

        return when (action.actionType) {

            ActionType.NONE ->
                ActionResult.Message(
                    "No action configured for ${action.title}"
                )

            ActionType.OPEN_APP ->
                localHandler.openApp(action.actionPayload)

            ActionType.OPEN_URL ->
                localHandler.openUrl(action.actionPayload)

            ActionType.PLAY_SOUND ->
                localHandler.playSound(action.actionPayload)

            ActionType.SHOW_MESSAGE ->
                ActionResult.Message(action.actionPayload)
        }
    }
}
