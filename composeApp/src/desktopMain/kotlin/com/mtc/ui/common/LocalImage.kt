package com.mtc.ui.common

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import coil3.compose.AsyncImage
import coil3.compose.LocalPlatformContext
import coil3.request.ImageRequest

@Composable
fun LocalImage(modifier: Modifier = Modifier) {
    val image =
        "https://firebasestorage.googleapis.com/v0/b/atypicaltracker.appspot.com/o/Common%2Fempyt_image.png?alt=media&token=eb0f4df3-b34b-4b7d-8358-65006a46c1b1"
    AsyncImage(
        model = ImageRequest.Builder(LocalPlatformContext.current)
            .data(image)
            .build(),
        contentDescription = "Empty Image",
        contentScale = ContentScale.Crop,
        modifier = modifier
    )
}

