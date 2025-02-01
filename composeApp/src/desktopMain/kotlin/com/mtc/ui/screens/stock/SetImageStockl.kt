package com.mtc.ui.screens.stock

import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import coil3.compose.AsyncImage
import coil3.compose.LocalPlatformContext
import coil3.request.ImageRequest
import com.mtc.ui.common.LocalImage

@Composable
fun SetImageStock(image: String) {
    if (image.isNotEmpty()) {
        AsyncImage(
            model = ImageRequest.Builder(LocalPlatformContext.current)
                .data(image)
                .build(),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .fillMaxSize()
                .aspectRatio(4f / 4f)
                .clip(MaterialTheme.shapes.extraSmall)
        )
    } else {
        LocalImage(
            modifier = Modifier
                .fillMaxSize()
                .aspectRatio(4 / 4f)
                .clip(MaterialTheme.shapes.extraSmall)
        )
    }
}
