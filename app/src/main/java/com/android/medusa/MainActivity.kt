
package com.android.medusa

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.ViewModelProvider
import com.android.medusa.data.local.MedusaDatabase
import com.android.medusa.data.model.defaultActions
import com.android.medusa.data.repository.DeckRepository
import com.android.medusa.domain.action.ActionDispatcher
import com.android.medusa.ui.screens.DeckScreen
import com.android.medusa.ui.viewmodel.DeckViewModel
import com.android.medusa.ui.viewmodel.DeckViewModelFactory

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val database = MedusaDatabase.getDatabase(applicationContext)
        val repository = DeckRepository(database.deckDao())

        val actionDispatcher = ActionDispatcher(applicationContext)

        val factory = DeckViewModelFactory(
            repository = repository,
            defaultActions = defaultActions,
            actionDispatcher = actionDispatcher
        )

        val viewModel = ViewModelProvider(
            this,
            factory
        )[DeckViewModel::class.java]

        setContent {
            DeckScreen(viewModel = viewModel)
        }
    }
}
