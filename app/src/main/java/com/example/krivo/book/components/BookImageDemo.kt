package com.example.krivo.book.components

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.example.krivo.book.R

private const val NETWORK_COVER_URL =
    "https://www.gutenberg.org/cache/epub/1342/pg1342.cover.medium.jpg"

@Composable
fun BookImageDemo(modifier: Modifier = Modifier) {
    var selectedImageUri by remember { mutableStateOf<Uri?>(null) }

    val photoPickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.PickVisualMedia()
    ) { uri ->
        if (uri != null) {
            selectedImageUri = uri
        }
    }

    val imageModifier = Modifier
        .width(180.dp)
        .height(260.dp)

    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(stringResource(R.string.local_image))

        Image(
            painter = painterResource(R.drawable.book_cover_local),
            contentDescription = stringResource(R.string.book_cover),
            modifier = imageModifier,
            contentScale = ContentScale.Crop
        )

        Button(
            onClick = {
                photoPickerLauncher.launch(
                    PickVisualMediaRequest(
                        ActivityResultContracts.PickVisualMedia.ImageOnly
                    )
                )
            }
        ) {
            Text(stringResource(R.string.choose_image))
        }

        selectedImageUri?.let { uri ->
            AsyncImage(
                model = uri,
                contentDescription = stringResource(R.string.selected_image),
                modifier = imageModifier,
                contentScale = ContentScale.Crop
            )
        }

        Text(stringResource(R.string.network_image))

        AsyncImage(
            model = NETWORK_COVER_URL,
            contentDescription = stringResource(R.string.pride_and_prejudice_cover),
            placeholder = painterResource(R.drawable.book_loading),
            error = painterResource(R.drawable.book_error),
            modifier = imageModifier,
            contentScale = ContentScale.Crop
        )
    }
}
