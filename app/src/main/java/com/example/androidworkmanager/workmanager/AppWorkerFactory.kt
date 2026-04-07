package com.example.androidworkmanager.workmanager

import android.content.Context
import androidx.work.ListenableWorker
import androidx.work.WorkerFactory
import androidx.work.WorkerParameters
import com.example.androidworkmanager.apiservice.ApiService

class AppWorkerFactory(
    private val apiWorkerPerformer: ApiWorkerPerformer
) : WorkerFactory() {

    override fun createWorker(
        appContext: Context,
        workerClassName: String,
        workerParameters: WorkerParameters
    ): ListenableWorker? {
        return when (workerClassName) {
            ApiWorker::class.java.name -> ApiWorker(
                appContext,
                workerParameters,
                apiWorkerPerformer,
            )

            else -> null
        }
    }
}
