
package com.android.medusa.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [DeckEntity::class],
    version = 1,
    exportSchema = true
)
abstract class MedusaDatabase : RoomDatabase() {

    abstract fun deckDao(): DeckDao

    companion object {

        @Volatile
        private var INSTANCE: MedusaDatabase? = null

        fun getDatabase(context: Context): MedusaDatabase {

            return INSTANCE ?: synchronized(this) {

                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    MedusaDatabase::class.java,
                    "medusa_database"
                ).build()

                INSTANCE = instance
                instance
            }
        }
    }
}
