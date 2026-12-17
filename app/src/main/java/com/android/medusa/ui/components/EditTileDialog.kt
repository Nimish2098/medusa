
package com.android.medusa.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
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
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                OutlinedTextField(
                    value = title,
                    onValueChange = { title = it },
                    label = { Text("Tile name") },
                    singleLine = true
                )

                OutlinedTextField(
                    value = symbol,
                    onValueChange = { symbol = it },
                    label = { Text("Tile symbol") },
                    singleLine = true
                )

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
            }
        },

        confirmButton = {
            TextButton(
                enabled = title.isNotBlank() &&
                        symbol.isNotBlank(),
                onClick = {
                    onSave(
                        action.copy(
                            title = title.trim(),
                            symbol = symbol.trim(),
                            color = color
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
                Text("CANCEL", color = Color.Gray)
            }
        }
    )
}
