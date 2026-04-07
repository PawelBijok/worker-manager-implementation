package com.example.androidworkmanager

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.work.Constraints
import androidx.work.ExistingWorkPolicy
import androidx.work.NetworkType
import androidx.work.OneTimeWorkRequestBuilder
import androidx.work.WorkManager
import androidx.work.workDataOf
import com.example.androidworkmanager.models.fakeGallery
import com.example.androidworkmanager.models.fakeReport
import com.example.androidworkmanager.workmanager.ApiOperationType
import com.example.androidworkmanager.workmanager.ApiWorkManagerScheduler
import com.example.androidworkmanager.workmanager.ApiWorker

class MainActivity : ComponentActivity() {

    private lateinit var workManager: WorkManager
    private lateinit var apiWorkManagerScheduler: ApiWorkManagerScheduler

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        workManager = WorkManager.getInstance(applicationContext)
        apiWorkManagerScheduler = ApiWorkManagerScheduler(workManager)


        setContent {
            MaterialTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    ActionButtonsScreen(
                        onCreateReport = { createReport() },
                        onCreateGallery = { createGallery() }
                    )
                }
            }
        }
    }

    private fun createReport() {
        val report = fakeReport()
        apiWorkManagerScheduler.schedule(ApiOperationType.CREATE_REPORT, report)
        println("Creating report with id: ${report.id}")
    }

    private fun createGallery() {
        val gallery = fakeGallery()
        apiWorkManagerScheduler.schedule(ApiOperationType.CREATE_GALLERY, gallery)
        println("Creating gallery with id: ${gallery.id}")
    }
}

@Composable
private fun ActionButtonsScreen(
    onCreateReport: () -> Unit,
    onCreateGallery: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),

        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally

    ) {
        Button(
            onClick = onCreateReport,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(text = "Create report")
        }

        Button(
            onClick = onCreateGallery,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(text = "Create gallery")
        }
    }
}
