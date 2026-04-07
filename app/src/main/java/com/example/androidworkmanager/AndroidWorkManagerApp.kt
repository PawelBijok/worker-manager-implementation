package com.example.androidworkmanager

import android.app.Application
import androidx.work.Configuration
import androidx.work.WorkManager
import com.example.androidworkmanager.apiservice.ApiService
import com.example.androidworkmanager.workmanager.ApiWorkerPerformer
import com.example.androidworkmanager.workmanager.AppWorkerFactory

class AndroidWorkManagerApp : Application(), Configuration.Provider {

    private val apiService by lazy { ApiService() }
    private val apiWorkerPerformer by lazy { ApiWorkerPerformer(apiService) }
    private val workerFactory by lazy { AppWorkerFactory(apiWorkerPerformer) }

    override val workManagerConfiguration: Configuration
        get() = Configuration.Builder()
            .setWorkerFactory(workerFactory)
            .build()

    override fun onCreate() {
        super.onCreate()
        WorkManager.initialize(this, workManagerConfiguration)
    }
}
