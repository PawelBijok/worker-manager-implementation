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
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.work.Constraints
import androidx.work.ExistingWorkPolicy
import androidx.work.NetworkType
import androidx.work.OneTimeWorkRequestBuilder
import androidx.work.WorkManager
import androidx.work.workDataOf
import com.example.androidworkmanager.workmanager.ApiWorker

class MainActivity : ComponentActivity() {

    private lateinit var workManager: WorkManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        workManager = WorkManager.getInstance(applicationContext)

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
        val request = OneTimeWorkRequestBuilder<ApiWorker>()
            .setInputData(
                workDataOf(
                    ApiWorker.REQUEST_TYPE to ApiWorker.CREATE_REPORT
                )
            )
            .setConstraints(
                Constraints(
                    requiredNetworkType = NetworkType.CONNECTED
                )
            )
            .build()

        workManager.enqueueUniqueWork("api_work_manager", ExistingWorkPolicy.KEEP,request)
        Toast.makeText(this, "Creating report", Toast.LENGTH_SHORT).show()
    }

    private fun createGallery() {
        Toast.makeText(this, "Creating gallery", Toast.LENGTH_SHORT).show()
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
        verticalArrangement = Arrangement.spacedBy(16.dp)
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
