package com.example.crikrida.di

import android.content.Context
import com.example.crikrida.data.local.database.DatabaseProvider
import com.example.crikrida.data.repository.CustomerRepository
import com.example.crikrida.data.repository.UserRepository

class AppContainer (context: Context)  {
    private val database = DatabaseProvider.getDatabase(context)
    val userRepository = UserRepository(database.userDao())
    val customerRepository = CustomerRepository(database.customerDao())
}
