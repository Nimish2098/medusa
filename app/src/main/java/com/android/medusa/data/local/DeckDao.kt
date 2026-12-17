package com.android.medusa.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Upsert
import kotlinx.coroutines.flow.Flow

@Dao
interface DeckDao {

    @Query(
        "SELECT * FROM deck_actions ORDER BY position ASC"
    )
    fun observeActions(): Flow<List<DeckEntity>>

    @Query("SELECT COUNT(*) FROM deck_actions")
    suspend fun getCount(): Int

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertAll(actions: List<DeckEntity>)

    @Upsert
    suspend fun upsert(action: DeckEntity)

    @Query("DELETE FROM deck_actions WHERE id = :id")
    suspend fun deleteById(id: Int)

    @Query(
        "UPDATE deck_actions SET position = :position WHERE id = :id"
    )
    suspend fun updatePosition(
        id: Int,
        position: Int
    )
}
