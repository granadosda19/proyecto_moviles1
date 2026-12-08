package com.example.crikrida.data.local.database

import androidx.room3.Database
import androidx.room3.RoomDatabase
import com.example.crikrida.data.local.dao.CustomerDao
import com.example.crikrida.data.local.dao.UserDao
import com.example.crikrida.data.local.entity.CustomerEntity
import com.example.crikrida.data.local.entity.UserEntity

@Database (
    entities = [UserEntity::class, CustomerEntity::class],
    version = 1
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun userDao(): UserDao
    abstract fun customerDao(): CustomerDao
}
