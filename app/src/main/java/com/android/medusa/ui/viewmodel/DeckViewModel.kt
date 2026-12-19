
package com.android.medusa.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.android.medusa.data.model.DeckAction
import com.android.medusa.data.repository.DeckRepository
import com.android.medusa.domain.action.ActionDispatcher
import com.android.medusa.domain.action.ActionResult
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class DeckViewModel(
    private val repository: DeckRepository,
    private val defaultActions: List<DeckAction>,
    private val actionDispatcher: ActionDispatcher
) : ViewModel() {

    val actions: StateFlow<List<DeckAction>> =
        repository.actions.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    private val _actionResult =
        MutableStateFlow<ActionResult?>(null)

    val actionResult: StateFlow<ActionResult?> =
        _actionResult.asStateFlow()

    init {
        initializeDeck()
    }

    private fun initializeDeck() {
        viewModelScope.launch {
            repository.initializeDefaults(defaultActions)
        }
    }

    fun saveAction(action: DeckAction) {
        viewModelScope.launch {
            repository.saveAction(action)
        }
    }

    fun deleteAction(actionId: Int) {
        viewModelScope.launch {
            repository.deleteAction(actionId)
        }
    }

    fun updatePosition(actionId: Int, newPosition: Int) {
        viewModelScope.launch {
            repository.updatePosition(actionId, newPosition)
        }
    }

    // Execute tile action
    fun executeAction(action: DeckAction) {
        viewModelScope.launch {
            _actionResult.value = ActionResult.Message(
                "Executing ${action.title}..."
            )

            _actionResult.value =
                actionDispatcher.dispatch(action)
        }
    }

    fun clearActionResult() {
        _actionResult.value = null
    }
}
