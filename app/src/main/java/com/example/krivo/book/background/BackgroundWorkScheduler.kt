package com.example.krivo.book.background

import android.content.Context
import androidx.work.BackoffPolicy
import androidx.work.Constraints
import androidx.work.ExistingWorkPolicy
import androidx.work.NetworkType
import androidx.work.OneTimeWorkRequestBuilder
import androidx.work.WorkManager
import java.util.concurrent.TimeUnit

private const val DEMO_WORK_NAME = "demo_background_work"

fun scheduleDemoWork(context: Context) {
    val constraints = Constraints.Builder()
        .setRequiredNetworkType(NetworkType.CONNECTED)
        .build()

    val request = OneTimeWorkRequestBuilder<DemoWorker>()
        .setInitialDelay(20, TimeUnit.SECONDS)
        .setConstraints(constraints)
        .setBackoffCriteria(BackoffPolicy.EXPONENTIAL, 10, TimeUnit.SECONDS)
        .build()

    WorkManager.getInstance(context)
        .enqueueUniqueWork(DEMO_WORK_NAME, ExistingWorkPolicy.KEEP, request)
}

fun cancelDemoWork(context: Context) {
    WorkManager.getInstance(context).cancelUniqueWork(DEMO_WORK_NAME)
}
