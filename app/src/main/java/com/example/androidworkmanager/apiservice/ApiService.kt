package com.example.androidworkmanager.apiservice

import com.example.androidworkmanager.models.Gallery
import com.example.androidworkmanager.models.Report
import kotlinx.coroutines.delay

class ApiService {
    companion object {
        private val TAG = ApiService::class.java.simpleName

    }
    suspend fun createReport(report: Report): Result<Report> {
        delay(500L)
        println("Create Report")
        val shouldKill = Math.random() > 0.75
        if (shouldKill) {
            return Result.failure(Exception("Unable to create report"))
        }
        println("Report created with id: ${report.id}")

        return Result.success(report.copy(remoteId = report.id.toString()))
    }
    suspend fun createGallery(gallery: Gallery): Result<Gallery> {
        delay(500L)
        println("Create Gallery")
        val shouldKill = Math.random() > 0.75
        if (shouldKill) {

            return Result.failure(Exception("Unable to create gallery"))
        }
        println("Gallery created with id: ${gallery.id}")
        return Result.success(gallery.copy(remoteId = gallery.id.toString()))
    }
}