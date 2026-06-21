@file:OptIn(ExperimentalFoundationStyleApi::class)

package com.example.stylesapi.ui.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.style.ExperimentalFoundationStyleApi
import androidx.compose.foundation.style.Style
import androidx.compose.foundation.style.rememberUpdatedStyleState
import androidx.compose.foundation.style.styleable
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier

@Composable
private fun StylisticButton(
    modifier: Modifier = Modifier,
    buttonContent: @Composable RowScope.() -> Unit,
) {
    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically,
        content = buttonContent,
    )
}

@Composable
internal fun StylisticButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    text: String,
    type: StylisticButtonType = StylisticButtonType.Primary,
    isEnabled: Boolean = true,
    interactionSource: MutableInteractionSource? = null,
    style: Style? = null,
) {
    val resolvedInteractionSource = interactionSource ?: remember { MutableInteractionSource() }
    val resolvedStyle = style ?: StylisticButtonDefaults.style(type)

    val styleState = rememberUpdatedStyleState(
        interactionSource = resolvedInteractionSource,
        block = {
            it.isEnabled = isEnabled
        }
    )

    StylisticButton(
        modifier = modifier
            .clickable(
                enabled = isEnabled,
                interactionSource = resolvedInteractionSource,
                indication = null,
                onClick = onClick,
            )
            .styleable(
                styleState = styleState,
                style = resolvedStyle,
            ),
        buttonContent = {
            Text(text = text)
        },
    )
}
