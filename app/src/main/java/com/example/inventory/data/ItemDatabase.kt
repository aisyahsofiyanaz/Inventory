package com.example.inventory.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

/**
 * Database class with a singleton Instance object.
 */
@Database(entities = [Item::class], version = 1, exportSchema = false) // <-- Note: Item entity must be imported/exist
abstract class ItemDatabase : RoomDatabase() {

    abstract fun itemDao(): ItemDao // <-- Note: ItemDao interface must exist

    companion object {
        @Volatile
        private var Instance: ItemDatabase? = null

        fun getDatabase(context: Context): ItemDatabase {
            // if the Instance is not null, return it, otherwise create a new database instance.
            return Instance ?: synchronized(this) {
                Room.databaseBuilder(context, ItemDatabase::class.java, "item_database")
                    .build()
                    .also { Instance = it }
            }
        }
    }
}