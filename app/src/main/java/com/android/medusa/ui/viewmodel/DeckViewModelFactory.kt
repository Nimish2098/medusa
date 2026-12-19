
package com.android.medusa.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.android.medusa.data.model.DeckAction
import com.android.medusa.data.repository.DeckRepository
import com.android.medusa.domain.action.ActionDispatcher

class DeckViewModelFactory(
    private val repository: DeckRepository,
    private val defaultActions: List<DeckAction>,
    private val actionDispatcher: ActionDispatcher
) : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(
        modelClass: Class<T>
    ): T {

        if (modelClass.isAssignableFrom(DeckViewModel::class.java)) {
            return DeckViewModel(
                repository = repository,
                defaultActions = defaultActions,
                actionDispatcher = actionDispatcher
            ) as T
        }

        throw IllegalArgumentException(
            "Unknown ViewModel class: ${modelClass.name}"
        )
    }
}
