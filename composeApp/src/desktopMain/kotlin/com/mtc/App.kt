package com.mtc

import androidx.compose.runtime.Composable
import coil3.ImageLoader
import coil3.annotation.ExperimentalCoilApi
import coil3.compose.setSingletonImageLoaderFactory
import coil3.request.crossfade
import coil3.util.DebugLogger
import com.mtc.ui.navigation.Navigation
import org.jetbrains.compose.ui.tooling.preview.Preview
import theme.AtypicalTrackerTheme

@OptIn(ExperimentalCoilApi::class)
@Composable
@Preview
fun App() {
    setSingletonImageLoaderFactory { context ->  //configuración del builder por defecto para no cargalo manualmente en cada uno de los AsyncImage
        ImageLoader.Builder(context)
            .crossfade(true)
            .logger(DebugLogger())
            .build()
    }
    AtypicalTrackerTheme {
        Navigation()
    }
}