package com.example.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [SaveSlotEntity::class], version = 1, exportSchema = false)
abstract class UnscriptedDatabase : RoomDatabase() {
    abstract fun saveSlotDao(): SaveSlotDao

    companion object {
        @Volatile
        private var INSTANCE: UnscriptedDatabase? = null

        fun getInstance(context: Context): UnscriptedDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    UnscriptedDatabase::class.java,
                    "unscripted_saves.db"
                ).build().also { INSTANCE = it }
            }
        }
    }
}
