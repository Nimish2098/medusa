package com.android.medusa.data.repository

import com.android.medusa.data.local.DeckDao
import com.android.medusa.data.local.toDeckAction
import com.android.medusa.data.local.toEntity
import com.android.medusa.data.model.DeckAction
import com.android.medusa.data.model.defaultActions
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class DeckRepository(
    private val dao: DeckDao
) {

    val actions: Flow<List<DeckAction>> =
        dao.observeActions().map { entities ->
            entities.map { it.toDeckAction() }
        }

    suspend fun initialize() {
        if (dao.getCount() == 0) {
            dao.insertAll(
                defaultActions.mapIndexed { index, action ->
                    action.copy(position = index).toEntity()
                }
            )
        }
    }

    suspend fun saveAction(action: DeckAction) {
        dao.upsert(action.toEntity())
    }

    suspend fun deleteAction(id: Int) {
        dao.deleteById(id)
    }

    suspend fun updatePosition(
        id: Int,
        position: Int
    ) {
        dao.updatePosition(id, position)
    }
}
