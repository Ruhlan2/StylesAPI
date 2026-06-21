@file:OptIn(ExperimentalFoundationStyleApi::class)

package com.example.stylesapi.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.style.ExperimentalFoundationStyleApi
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewFontScale
import androidx.compose.ui.tooling.preview.PreviewParameter
import androidx.compose.ui.tooling.preview.datasource.LoremIpsum
import androidx.compose.ui.unit.dp
import com.example.stylesapi.ui.theme.StylesAPITheme

@Composable
internal fun StylisticButtonPreviewContent(
    text: String,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        content = {
            StylisticButtonType.entries.forEach { type ->
                StylisticButton(
                    modifier = Modifier.fillMaxWidth(),
                    onClick = {},
                    text = "${type.name}: $text",
                    type = type,
                )
            }
        },
    )
}

@Composable
internal fun StylisticButtonDisabledPreviewContent(
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        content = {
            StylisticButton(
                onClick = {},
                text = "Enabled Bouncy",
                type = StylisticButtonType.Bouncy,
            )
            StylisticButton(
                onClick = {},
                text = "Disabled Bouncy",
                type = StylisticButtonType.Bouncy,
                isEnabled = false,
            )
        },
    )
}

@PreviewFontScale
@Composable
private fun StylisticButtonPreview() {
    StylesAPITheme {
        StylisticButtonPreviewContent(text = "Compose Style API")
    }
}

@Preview
@Composable
private fun StylisticButtonDisabledPreview() {
    StylesAPITheme {
        StylisticButtonDisabledPreviewContent()
    }
}
