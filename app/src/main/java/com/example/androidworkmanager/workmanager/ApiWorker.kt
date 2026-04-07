package com.example.androidworkmanager.workmanager

import android.content.Context
import androidx.work.Constraints
import androidx.work.CoroutineWorker
import androidx.work.ExistingWorkPolicy
import androidx.work.NetworkType
import androidx.work.OneTimeWorkRequestBuilder
import androidx.work.WorkerParameters
import androidx.work.workDataOf
import com.example.androidworkmanager.apiservice.ApiService
import com.example.androidworkmanager.models.Gallery
import com.example.androidworkmanager.models.Report
import com.example.androidworkmanager.models.fakeGallery
import com.example.androidworkmanager.models.fakeReport
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

class ApiWorker(
    private val context: Context,
    private val params: WorkerParameters,
    private val apiWorkerPerformer: ApiWorkerPerformer
): CoroutineWorker(context, params) {

    companion object Companion {
        val REQUEST_TYPE = "request_type"
        val INPUT_DATA = "input_data"

    }

    override suspend fun doWork(): Result {
        val type = params.inputData.getString(REQUEST_TYPE) ?: return Result.failure()
        val packedInput = params.inputData.getString(INPUT_DATA)

        val operationType = ApiOperationType.entries.find { it.name == type } ?: return Result.failure()

        return apiWorkerPerformer.perform(
            operationType = operationType,
            packedData = packedInput
        )
    }

}

