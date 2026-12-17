package com.android.medusa

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.lifecycleScope
import com.android.medusa.data.local.MedusaDatabase
import com.android.medusa.data.repository.DeckRepository
import com.android.medusa.ui.screens.DeckScreen
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {

        override fun onCreate(savedInstanceState: Bundle?) {
            super.onCreate(savedInstanceState)

            val database = MedusaDatabase.getDatabase(applicationContext)
            val repository = DeckRepository(database.deckDao())

            lifecycleScope.launch {
                repository.initialize()

                repository.actions.collect { actions ->
                    Log.d("MEDUSA_DB", "Loaded tiles: ${actions.size}")

                    actions.forEach {
                        Log.d(
                            "MEDUSA_DB",
                            "${it.id}: ${it.title}, position=${it.position}"
                        )
                    }
                }
            }
            setContent {
                DeckScreen()
            }
        }
    }



