package com.example.androidworkmanager.workmanager

import androidx.work.Constraints
import androidx.work.ExistingWorkPolicy
import androidx.work.NetworkType
import androidx.work.OneTimeWorkRequestBuilder
import androidx.work.WorkManager
import androidx.work.workDataOf
import com.google.gson.Gson
import java.util.UUID

class ApiWorkManagerScheduler(
    val workManager: WorkManager,
) {

    companion object {
        private const val WORK_NAME = "api_work_manager"
        private val EXISTING_WORK_POLICY = ExistingWorkPolicy.KEEP

        private fun <T> packData(data: T): String {
            val gson = Gson()
            return gson.toJson(data)
        }
    }

     fun schedule(operation: ApiOperationType, data: Any) : UUID {
        val request = OneTimeWorkRequestBuilder<ApiWorker>()
            .setInputData(
                workDataOf(
                    ApiWorker.REQUEST_TYPE to operation.name,
                    ApiWorker.INPUT_DATA to packData(data)
                )
            )
            .setConstraints(
                Constraints(
                    requiredNetworkType = NetworkType.CONNECTED
                )
            )
            .build()


        workManager.enqueueUniqueWork(
            WORK_NAME,
            EXISTING_WORK_POLICY,
            request,
        )
         return request.id
    }
}