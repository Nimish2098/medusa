
package com.android.medusa.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.android.medusa.data.model.ActionType
import com.android.medusa.data.model.DeckAction

private val tileColors = listOf(
    0xFF7044B8L,
    0xFF34313FL,
    0xFF245A83L,
    0xFF167C80L,
    0xFF8C405FL,
    0xFF8A5B27L
)

@Composable
fun EditTileDialog(
    action: DeckAction,
    onDismiss: () -> Unit,
    onSave: (DeckAction) -> Unit
) {

    var title by remember(action.id) {
        mutableStateOf(action.title)
    }

    var symbol by remember(action.id) {
        mutableStateOf(action.symbol)
    }

    var color by remember(action.id) {
        mutableLongStateOf(action.color)
    }

    var actionType by remember(action.id) {
        mutableStateOf(action.actionType)
    }

    var actionPayload by remember(action.id) {
        mutableStateOf(action.actionPayload)
    }

    var actionMenuExpanded by remember {
        mutableStateOf(false)
    }

    val payloadLabel = when (actionType) {
        ActionType.OPEN_APP -> "Application package"
        ActionType.OPEN_URL -> "Website URL"
        ActionType.PLAY_SOUND -> "Sound resource name"
        ActionType.SHOW_MESSAGE -> "Message"
        ActionType.NONE -> ""
    }

    val payloadPlaceholder = when (actionType) {
        ActionType.OPEN_APP -> "com.spotify.music"
        ActionType.OPEN_URL -> "https://www.google.com"
        ActionType.PLAY_SOUND -> "notification"
        ActionType.SHOW_MESSAGE -> "Hello from Medusa!"
        ActionType.NONE -> ""
    }

    val isPayloadValid = when (actionType) {
        ActionType.NONE -> true
        ActionType.OPEN_APP,
        ActionType.OPEN_URL,
        ActionType.PLAY_SOUND,
        ActionType.SHOW_MESSAGE -> actionPayload.isNotBlank()
    }

    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = Color(0xFF17151E),

        title = {
            Text(
                "CUSTOMIZE TILE",
                color = Color.White
            )
        },

        text = {
            Column(
                modifier = Modifier.verticalScroll(
                    rememberScrollState()
                ),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {

                // TILE NAME
                OutlinedTextField(
                    value = title,
                    onValueChange = { title = it },
                    label = { Text("Tile name") },
                    singleLine = true
                )

                // TILE SYMBOL
                OutlinedTextField(
                    value = symbol,
                    onValueChange = { symbol = it },
                    label = { Text("Tile symbol") },
                    singleLine = true
                )

                // TILE COLOR
                Text(
                    "TILE COLOR",
                    color = Color.White
                )

                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    tileColors.forEach { tileColor ->

                        Box(
                            modifier = Modifier
                                .size(34.dp)
                                .background(
                                    Color(tileColor),
                                    RoundedCornerShape(6.dp)
                                )
                                .clickable {
                                    color = tileColor
                                }
                        )
                    }
                }

                HorizontalDivider(
                    color = Color(0xFF38313F)
                )

                // ACTION CONFIGURATION
                Text(
                    "TILE ACTION",
                    color = Color.White,
                    style = MaterialTheme.typography.titleSmall
                )

                // ACTION TYPE DROPDOWN
                Box {

                    OutlinedButton(
                        onClick = {
                            actionMenuExpanded = true
                        },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            actionType.name.replace('_', ' '),
                            color = Color.White
                        )
                    }

                    DropdownMenu(
                        expanded = actionMenuExpanded,
                        onDismissRequest = {
                            actionMenuExpanded = false
                        }
                    ) {

                        ActionType.entries.forEach { type ->

                            DropdownMenuItem(
                                text = {
                                    Text(
                                        type.name.replace('_', ' ')
                                    )
                                },
                                onClick = {
                                    actionType = type
                                    actionPayload = ""
                                    actionMenuExpanded = false
                                }
                            )
                        }
                    }
                }

                // ACTION PAYLOAD
                if (actionType != ActionType.NONE) {

                    OutlinedTextField(
                        value = actionPayload,
                        onValueChange = {
                            actionPayload = it
                        },
                        label = {
                            Text(payloadLabel)
                        },
                        placeholder = {
                            Text(payloadPlaceholder)
                        },
                        singleLine = actionType != ActionType.SHOW_MESSAGE,
                        modifier = Modifier.fillMaxWidth()
                    )

                    Text(
                        text = when (actionType) {
                            ActionType.OPEN_APP ->
                                "Enter the Android application package name."

                            ActionType.OPEN_URL ->
                                "Enter a website beginning with https:// or http://."

                            ActionType.PLAY_SOUND ->
                                "Enter a filename from your app's res/raw folder, without its extension."

                            ActionType.SHOW_MESSAGE ->
                                "This message will appear in Medusa's Last Action area."

                            ActionType.NONE -> ""
                        },
                        color = Color.Gray,
                        style = MaterialTheme.typography.bodySmall
                    )
                }
            }
        },

        confirmButton = {
            TextButton(
                enabled = title.isNotBlank() &&
                        symbol.isNotBlank() &&
                        isPayloadValid,
                onClick = {

                    onSave(
                        action.copy(
                            title = title.trim(),
                            symbol = symbol.trim(),
                            color = color,
                            actionType = actionType,
                            actionPayload = if (
                                actionType == ActionType.NONE
                            ) "" else actionPayload.trim()
                        )
                    )
                }
            ) {
                Text(
                    "SAVE",
                    color = Color(0xFFB69AFF)
                )
            }
        },

        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text(
                    "CANCEL",
                    color = Color.Gray
                )
            }
        }
    )
}
