package com.mtc.ui

import androidx.compose.desktop.ui.tooling.preview.Preview
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import theme.AtypicalTrackerTheme

@Preview
@Composable
fun AppPreview() {
    AtypicalTrackerTheme {
        Surface {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text("🎨 ColorScheme Preview", style = MaterialTheme.typography.titleMedium)

                val cs = MaterialTheme.colorScheme

                // 🔹 Primary
                ColorBox("primary", cs.primary, cs.onPrimary)
                ColorBox("onPrimary", cs.onPrimary, cs.primary)
                ColorBox("primaryContainer", cs.primaryContainer, cs.onPrimaryContainer)
                ColorBox("onPrimaryContainer", cs.onPrimaryContainer, cs.primaryContainer)

                // 🔹 Secondary
                ColorBox("secondary", cs.secondary, cs.onSecondary)
                ColorBox("onSecondary", cs.onSecondary, cs.secondary)
                ColorBox("secondaryContainer", cs.secondaryContainer, cs.onSecondaryContainer)
                ColorBox("onSecondaryContainer", cs.onSecondaryContainer, cs.secondaryContainer)

                // 🔹 Background / Surface
                ColorBox("background", cs.background, cs.onBackground)
                ColorBox("onBackground", cs.onBackground, cs.background)
                ColorBox("surface", cs.surface, cs.onSurface)
                ColorBox("onSurface", cs.onSurface, cs.surface)
                ColorBox("surfaceVariant", cs.surfaceVariant, cs.onSurfaceVariant)
                ColorBox("onSurfaceVariant", cs.onSurfaceVariant, cs.surfaceVariant)

                // 🔹 Error
                ColorBox("error", cs.error, cs.onError)
                ColorBox("onError", cs.onError, cs.error)
                ColorBox("errorContainer", cs.errorContainer, cs.onErrorContainer)
                ColorBox("onErrorContainer", cs.onErrorContainer, cs.errorContainer)

                // 🔹 Otros
                ColorBox("outline", cs.outline, Color.White)
                ColorBox("outlineVariant", cs.outlineVariant, Color.White)
                ColorBox("inversePrimary", cs.inversePrimary, Color.Black)
                ColorBox("inverseSurface", cs.inverseSurface, cs.inverseOnSurface)
                ColorBox("inverseOnSurface", cs.inverseOnSurface, cs.inverseSurface)
                ColorBox("scrim", cs.scrim, Color.White)
            }
        }
    }
}

@Composable
private fun ColorBox(name: String, color: Color, textColor: Color) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(40.dp)
            .background(color),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = name,
            modifier = Modifier.padding(start = 12.dp),
            color = textColor
        )
    }
}
