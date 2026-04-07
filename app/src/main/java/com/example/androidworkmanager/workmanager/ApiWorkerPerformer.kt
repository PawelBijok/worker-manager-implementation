package com.example.androidworkmanager.workmanager

import androidx.work.ListenableWorker.Result as WorkerResult
import com.example.androidworkmanager.apiservice.ApiService
import com.example.androidworkmanager.models.Gallery
import com.example.androidworkmanager.models.Report
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

class ApiWorkerPerformer(
    private val apiService: ApiService,
) {
    private inline fun <reified T> unpackData(data: String): Result<T> {
        return runCatching {
            val gson = Gson()
            val type = object : TypeToken<T>() {}.type
            return Result.success(gson.fromJson(data, type))
        }

    }

    suspend fun perform(
        operationType: ApiOperationType,
        packedData: String?,
    ): WorkerResult {
        return when (operationType) {
            ApiOperationType.CREATE_REPORT -> createReport(packedData)
            ApiOperationType.CREATE_GALLERY -> createGallery(packedData)
        }
    }

    private suspend fun createReport(packedData: String?): WorkerResult {
        if (packedData == null) {
            return WorkerResult.failure()
        }
        val unpackResult = unpackData<Report>(packedData)
        if (unpackResult.isFailure) {
            return WorkerResult.failure()
        }
        val result = apiService.createReport(unpackResult.getOrThrow())
        return result.toWorkerResult()
    }

    private suspend fun createGallery(packedData: String?): WorkerResult {

        if (packedData == null) {
            return WorkerResult.failure()
        }
        val unpackResult = unpackData<Gallery>(packedData)
        if (unpackResult.isFailure) {
            return WorkerResult.failure()
        }

        val result = apiService.createGallery(unpackResult.getOrThrow())
        return result.toWorkerResult()
    }


}

private fun <T> kotlin.Result<T>.toWorkerResult(): WorkerResult {
    return if (isSuccess) {
        WorkerResult.success()
    } else {
        WorkerResult.failure()
    }
}