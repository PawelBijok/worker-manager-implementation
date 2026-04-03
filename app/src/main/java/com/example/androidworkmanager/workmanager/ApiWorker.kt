package com.example.androidworkmanager.workmanager

import android.content.Context
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.example.androidworkmanager.apiservice.ApiService

class ApiWorker(
    private val context: Context,
    private val params: WorkerParameters,
    private val apiService: ApiService
): CoroutineWorker(context, params) {

    companion object Companion {
        val CREATE_REPORT = "create_report"
        val CREATE_GALLERY = "create_gallery"
        val REQUEST_TYPE = "request_type"
    }

    override suspend fun doWork(): Result {
//        val type = params.inputData.getString(REQUEST_TYPE) ?: return Result.failure()
//        return when (type) {
//            CREATE_REPORT -> {
//                val result = apiService.createReport()
//            }
//            CREATE_GALLERY -> {
//
//            }
//            else -> Result.failure()
//
//        }
        println("Sukces dla polaka")

        return Result.success()

    }

}