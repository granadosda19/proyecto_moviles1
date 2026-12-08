package com.example.crikrida

import android.app.Application
import com.example.crikrida.data.local.seed.DatabaseSeeder
import com.example.crikrida.di.AppContainer
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch

class CriKriDaApplication: Application() {
    val appContainer: AppContainer by lazy {
        AppContainer(this)
    }

    private val applicationScope =
        CoroutineScope(
            SupervisorJob() + Dispatchers.IO
        )

    override fun onCreate() {
        super.onCreate()

        applicationScope.launch {
            DatabaseSeeder.seedInitialUsers(
                appContainer.userRepository
            )
        }
    }
}