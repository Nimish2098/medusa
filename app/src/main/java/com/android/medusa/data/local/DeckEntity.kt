
package com.android.medusa.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.android.medusa.data.model.ActionType
import com.android.medusa.data.model.DeckAction

@Entity(tableName = "deck_actions")
data class DeckEntity(

    @PrimaryKey
    val id: Int,

    val title: String,
    val symbol: String,
    val description: String,
    val color: Long,
    val span: Int,

    // Store enum as a String in SQLite
    val actionType: String,
    val actionPayload: String,

    val position: Int
)

// Database Entity -> Application Model
fun DeckEntity.toDeckAction(): DeckAction {
    return DeckAction(
        id = id,
        title = title,
        symbol = symbol,
        description = description,
        color = color,
        span = span,
        actionType = runCatching {
            ActionType.valueOf(actionType)
        }.getOrDefault(ActionType.NONE),
        actionPayload = actionPayload,
        position = position
    )
}

// Application Model -> Database Entity
fun DeckAction.toEntity(): DeckEntity {
    return DeckEntity(
        id = id,
        title = title,
        symbol = symbol,
        description = description,
        color = color,
        span = span,
        actionType = actionType.name,
        actionPayload = actionPayload,
        position = position
    )
}
