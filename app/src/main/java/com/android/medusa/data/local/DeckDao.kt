
package com.android.medusa.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Upsert
import kotlinx.coroutines.flow.Flow

@Dao
interface DeckDao {

    // Observe all tiles, ordered by dashboard position
    @Query("SELECT * FROM deck_actions ORDER BY position ASC")
    fun observeActions(): Flow<List<DeckEntity>>

    // Get the number of saved tiles
    @Query("SELECT COUNT(*) FROM deck_actions")
    suspend fun getCount(): Int

    // Insert default tiles without replacing existing ones
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertAll(actions: List<DeckEntity>)

    // Insert or update a tile
    @Upsert
    suspend fun upsert(action: DeckEntity)

    // Delete a tile
    @Query("DELETE FROM deck_actions WHERE id = :actionId")
    suspend fun deleteById(actionId: Int)

    // Update tile position
    @Query("UPDATE deck_actions SET position = :newPosition WHERE id = :actionId")
    suspend fun updatePosition(
        actionId: Int,
        newPosition: Int
    )
}
