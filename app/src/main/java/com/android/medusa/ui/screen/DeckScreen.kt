
package com.android.medusa.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.android.medusa.data.model.DeckAction
import com.android.medusa.domain.action.ActionResult
import com.android.medusa.ui.components.DeckButton
import com.android.medusa.ui.components.EditTileDialog
import com.android.medusa.ui.viewmodel.DeckViewModel

@Composable
fun DeckScreen(
    viewModel: DeckViewModel
) {

    val haptic = LocalHapticFeedback.current

    // Observe tiles from Room through ViewModel
    val actions by viewModel.actions.collectAsState()

    var lastAction by remember {
        mutableStateOf("Medusa is ready")
    }

    var selectedTile by remember {
        mutableStateOf<DeckAction?>(null)
    }
    val actionResult by viewModel.actionResult.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF0B0B10))
            .padding(16.dp)
    ) {

        // HEADER
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 20.dp, bottom = 28.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {

            Column {

                Text(
                    "MEDUSA",
                    color = Color.White,
                    fontSize = 26.sp,
                    fontWeight = FontWeight.Bold
                )

                Text(
                    "CONTROL EVERYTHING.",
                    color = Color(0xFFB69AFF),
                    fontSize = 10.sp
                )
            }

            Text(
                "● LOCAL",
                color = Color(0xFF8CDAA5),
                fontSize = 11.sp
            )
        }

        // DASHBOARD TITLE
        Text(
            "my deck.",
            color = Color.White,
            fontSize = 32.sp,
            fontWeight = FontWeight.Light
        )

        Text(
            "YOUR PERSONAL CONTROL SPACE",
            color = Color.Gray,
            fontSize = 10.sp
        )

        Spacer(Modifier.height(22.dp))

        // LIVE TILE GRID
        LazyVerticalGrid(
            columns = GridCells.Fixed(3),
            modifier = Modifier.weight(1f),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {

            items(
                items = actions,
                key = { it.id },
                span = { action ->
                    GridItemSpan(action.span.coerceIn(1, 3))
                }
            ) { action ->

                DeckButton(
                    action = action,

                    onClick = { clicked ->
                        haptic.performHapticFeedback(
                            HapticFeedbackType.TextHandleMove
                        )

                        lastAction = "${clicked.title} selected"
                        viewModel.executeAction(clicked)
                    },

                    onLongClick = { tile ->
                        haptic.performHapticFeedback(
                            HapticFeedbackType.LongPress
                        )

                        selectedTile = tile
                    }
                )
            }
        }

        // FOOTER
        HorizontalDivider(
            color = Color(0xFF29232F)
        )

        Spacer(Modifier.height(12.dp))

        Text(
            "LAST ACTION",
            color = Color.Gray,
            fontSize = 10.sp
        )

        Text(
            lastAction,
            color = Color(0xFFB69AFF),
            fontSize = 14.sp
        )

        Spacer(Modifier.height(8.dp))
    }
    LaunchedEffect(actionResult) {
        when (val result = actionResult) {
            is ActionResult.Success -> {
                lastAction = "Action completed"
            }

            is ActionResult.Failure -> {
                lastAction = "Failed: ${result.message}"
            }

            is ActionResult.Message -> {
                lastAction = result.text
            }

            null -> Unit
        }





    }

    // TILE EDITOR
    selectedTile?.let { tile ->

        EditTileDialog(
            action = tile,

            onDismiss = {
                selectedTile = null
            },

            onSave = { updatedTile ->

                viewModel.saveAction(updatedTile)

                lastAction = "${updatedTile.title} updated"

                selectedTile = null
            }
        )
    }
}
