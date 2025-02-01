package com.mtc.ui.common

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
fun Screen(
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit
) {
    /*    val isDarkMode = isSystemInDarkTheme()
        val colorScheme =  if(isDarkMode)  else lightColorScheme()*/

//    AtypicalTrackerTheme(/*colorScheme*/){
    Surface(
        modifier = modifier.fillMaxSize(),
        content = content,
    )
//    }
}