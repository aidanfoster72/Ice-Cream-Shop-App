package com.example.icecreamshop

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [IceCreamOrder::class], version = 1, exportSchema = false)
abstract class IceCreamDatabase : RoomDatabase() {

    abstract fun iceCreamOrderDao(): IceCreamOrderDao

    companion object {
        @Volatile
        private var INSTANCE: IceCreamDatabase? = null

        fun getInstance(context: Context): IceCreamDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    IceCreamDatabase::class.java,
                    "ice_cream_database"
                ).fallbackToDestructiveMigration()
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}
