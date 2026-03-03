package com.example.userprofileregistration.Model

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [Data::class], version = 1)
abstract class UserDatabase: RoomDatabase(){
    abstract fun userDao() : UserDao
    companion object{
        private var INSTANCE: UserDatabase? = null

        fun getdatabse(context: Context): UserDatabase {
            if (INSTANCE == null) {
                INSTANCE = Room.databaseBuilder(
                    context.applicationContext,
                    UserDatabase::class.java,
                    "note_db"
                )
                    .allowMainThreadQueries()
                    .build()
            }
            return INSTANCE!!
        }

    }
}