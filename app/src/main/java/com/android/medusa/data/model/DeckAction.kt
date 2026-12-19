package com.android.medusa.data.model





data class DeckAction(
    val id: Int,
    val title: String,
    val symbol: String,
    val description: String,
    val color: Long,
    val span: Int = 1,

    // Action configuration
    val actionType: ActionType = ActionType.OPEN_URL,
    val actionPayload: String = "https://www.google.com",

    // Dashboard ordering
    val position: Int = 0
)


val defaultActions = listOf(
    DeckAction(
        1, "Spotify", "♫", "Music player",
        0xFF7044B8, 2,
        ActionType.OPEN_APP,
        "com.spotify.music"
    ),
    DeckAction(
        2, "Terminal", ">_", "Terminal",
        0xFF34313F, 1,
        ActionType.NONE
    ),
    DeckAction(
        3, "Browser", "◎", "Open browser",
        0xFF34313F, 1,
        ActionType.OPEN_URL,
        "https://www.google.com"
    ),
    DeckAction(
        4, "Play", "▶", "Play media",
        0xFF34313F, 1,
        ActionType.NONE
    ),
    DeckAction(
        5, "Pause", "Ⅱ", "Pause media",
        0xFF34313F, 1,
        ActionType.NONE
    ),
    DeckAction(
        6, "Volume", "◖", "Volume control",
        0xFF34313F, 1,
        ActionType.NONE
    ),
    DeckAction(
        7, "Screenshot", "▣", "Take screenshot",
        0xFF34313F, 1,
        ActionType.NONE
    ),
    DeckAction(
        8, "Soundboard", "♪", "Play sounds",
        0xFF34313F, 1,
        ActionType.NONE
    ),
    DeckAction(
        9, "Settings", "⚙", "Deck settings",
        0xFF34313F, 1,
        ActionType.NONE
    )
)
