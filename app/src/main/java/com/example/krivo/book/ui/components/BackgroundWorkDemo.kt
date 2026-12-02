package com.example.krivo.book.ui.components

import android.Manifest.permission.POST_NOTIFICATIONS
import android.content.pm.PackageManager.PERMISSION_GRANTED
import android.os.Build
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import com.example.krivo.book.R
import com.example.krivo.book.background.cancelDemoWork
import com.example.krivo.book.background.scheduleDemoWork

@Composable
fun BackgroundWorkDemo(modifier: Modifier = Modifier) {
    val context = LocalContext.current
    val permissionLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { }

    Column(modifier = modifier, verticalArrangement = Arrangement.spacedBy(8.dp)) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            Button(onClick = {
                val granted = ContextCompat.checkSelfPermission(context, POST_NOTIFICATIONS) ==
                    PERMISSION_GRANTED
                if (!granted) {
                    permissionLauncher.launch(POST_NOTIFICATIONS)
                }
            }) {
                Text(stringResource(R.string.allow_notifications))
            }
        }

        Button(onClick = { scheduleDemoWork(context) }) {
            Text(stringResource(R.string.schedule_work))
        }

        Button(onClick = { cancelDemoWork(context) }) {
            Text(stringResource(R.string.cancel_work))
        }
    }
}
