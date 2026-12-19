
package com.android.medusa.data.repository

import com.android.medusa.data.local.DeckDao
import com.android.medusa.data.local.toDeckAction
import com.android.medusa.data.local.toEntity
import com.android.medusa.data.model.DeckAction
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class DeckRepository(
    private val deckDao: DeckDao
) {

    // Observe database changes as application models
    val actions: Flow<List<DeckAction>> =
        deckDao.observeActions().map { entities ->
            entities.map { it.toDeckAction() }
        }

    // Insert default tiles only when the database is empty
    suspend fun initializeDefaults(defaultActions: List<DeckAction>) {

        if (deckDao.getCount() == 0) {

            val entities = defaultActions.mapIndexed { index, action ->
                action.copy(position = index).toEntity()
            }

            deckDao.insertAll(entities)
        }
    }

    // Save or update a tile
    suspend fun saveAction(action: DeckAction) {
        deckDao.upsert(action.toEntity())
    }

    // Delete a tile
    suspend fun deleteAction(actionId: Int) {
        deckDao.deleteById(actionId)
    }

    // Update tile ordering
    suspend fun updatePosition(
        actionId: Int,
        newPosition: Int
    ) {
        deckDao.updatePosition(actionId, newPosition)
    }
}
