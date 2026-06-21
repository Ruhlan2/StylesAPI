@file:OptIn(ExperimentalFoundationStyleApi::class)

package com.example.stylesapi.ui.components

import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.style.ExperimentalFoundationStyleApi
import androidx.compose.foundation.style.Style
import androidx.compose.foundation.style.animate
import androidx.compose.foundation.style.contentPadding
import androidx.compose.foundation.style.disabled
import androidx.compose.foundation.style.focused
import androidx.compose.foundation.style.hovered
import androidx.compose.foundation.style.pressed
import androidx.compose.foundation.style.scale
import androidx.compose.foundation.style.transformOrigin
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TransformOrigin
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.stylesapi.ui.theme.ButtonAccent
import com.example.stylesapi.ui.theme.ButtonAccentLight
import com.example.stylesapi.ui.theme.ButtonBackground
import com.example.stylesapi.ui.theme.ButtonError
import com.example.stylesapi.ui.theme.ButtonOnBackground
import com.example.stylesapi.ui.theme.ButtonOnError
import com.example.stylesapi.ui.theme.ButtonOnPrimary
import com.example.stylesapi.ui.theme.ButtonOnPrimaryContainer
import com.example.stylesapi.ui.theme.ButtonOnSecondary
import com.example.stylesapi.ui.theme.ButtonOnSurface
import com.example.stylesapi.ui.theme.ButtonOnSurfaceVariant
import com.example.stylesapi.ui.theme.ButtonOnTertiary
import com.example.stylesapi.ui.theme.ButtonOnTertiaryContainer
import com.example.stylesapi.ui.theme.ButtonOutline
import com.example.stylesapi.ui.theme.ButtonPrimary
import com.example.stylesapi.ui.theme.ButtonPrimaryContainer
import com.example.stylesapi.ui.theme.ButtonSecondary
import com.example.stylesapi.ui.theme.ButtonSurface
import com.example.stylesapi.ui.theme.ButtonSurfaceVariant
import com.example.stylesapi.ui.theme.ButtonTertiary
import com.example.stylesapi.ui.theme.ButtonTertiaryContainer

internal object StylisticButtonDefaults {

    fun style(type: StylisticButtonType = StylisticButtonType.Primary): Style =
        when (type) {
            StylisticButtonType.Primary -> primaryStyle
            StylisticButtonType.Outlined -> outlinedStyle
            StylisticButtonType.Bouncy -> bouncyStyle
            StylisticButtonType.Glow -> glowStyle
            StylisticButtonType.Pill -> pillStyle
            StylisticButtonType.Inverted -> invertedStyle
            StylisticButtonType.Elevated -> elevatedStyle
            StylisticButtonType.Neon -> neonStyle
        }

    private val primaryStyle = Style {
        shape(RoundedCornerShape(14.dp))
        contentPadding(PaddingValues(horizontal = 24.dp, vertical = 14.dp))
        externalPaddingStart(8.dp)
        externalPaddingEnd(8.dp)
        background(ButtonPrimary)
        contentColor(ButtonOnPrimary)
        fontSize(16.sp)
        fontWeight(FontWeight.SemiBold)
        transformOrigin(TransformOrigin.Center)

        hovered {
            animate(tween(durationMillis = 180)) {
                background(ButtonPrimaryContainer)
                contentColor(ButtonOnPrimaryContainer)
                scale(1.03f)
            }
        }
        pressed {
            animate(tween(durationMillis = 120)) {
                scale(0.94f)
                background(ButtonPrimary.copy(alpha = 0.85f))
            }
        }
        focused {
            animate(tween(durationMillis = 200)) {
                borderWidth(2.dp)
                borderColor(ButtonSecondary)
                scale(1.01f)
            }
        }
        disabled {
            animate(tween(durationMillis = 200)) {
                background(ButtonSurfaceVariant)
                contentColor(ButtonOnSurfaceVariant.copy(alpha = 0.5f))
                scale(0.98f)
            }
        }
    }

    private val outlinedStyle = Style {
        shape(RoundedCornerShape(12.dp))
        contentPadding(PaddingValues(horizontal = 22.dp, vertical = 12.dp))
        externalPaddingStart(8.dp)
        externalPaddingEnd(8.dp)
        background(ButtonSurface)
        contentColor(ButtonPrimary)
        borderWidth(2.dp)
        borderColor(ButtonPrimary)
        fontSize(15.sp)
        fontWeight(FontWeight.Medium)
        transformOrigin(TransformOrigin.Center)

        hovered {
            animate(tween(durationMillis = 200)) {
                background(ButtonPrimary.copy(alpha = 0.12f))
                borderColor(ButtonPrimary.copy(alpha = 0.8f))
                scale(1.02f)
            }
        }
        pressed {
            animate(tween(durationMillis = 150)) {
                background(ButtonPrimary)
                contentColor(ButtonOnPrimary)
                borderColor(ButtonPrimary)
                scale(0.96f)
            }
        }
        focused {
            animate(tween(durationMillis = 220)) {
                borderWidth(3.dp)
                borderColor(ButtonTertiary)
            }
        }
        disabled {
            animate(tween(durationMillis = 200)) {
                borderColor(ButtonOutline.copy(alpha = 0.4f))
                contentColor(ButtonOnSurface.copy(alpha = 0.38f))
                background(Color.Transparent)
            }
        }
    }

    private val bouncyStyle = Style {
        shape(CircleShape)
        contentPadding(PaddingValues(horizontal = 28.dp, vertical = 16.dp))
        externalPaddingStart(10.dp)
        externalPaddingEnd(10.dp)
        background(ButtonTertiary)
        contentColor(ButtonOnTertiary)
        fontSize(16.sp)
        fontWeight(FontWeight.Bold)
        transformOrigin(TransformOrigin.Center)

        pressed {
            animate(
                spring(
                    dampingRatio = Spring.DampingRatioMediumBouncy,
                    stiffness = Spring.StiffnessMedium,
                )
            ) {
                scale(0.82f)
                background(ButtonTertiaryContainer)
                contentColor(ButtonOnTertiaryContainer)
            }
        }
        hovered {
            animate(
                spring(
                    dampingRatio = Spring.DampingRatioLowBouncy,
                    stiffness = Spring.StiffnessLow,
                )
            ) {
                scale(1.08f)
                translationY(4f)
            }
        }
        focused {
            animate(spring(stiffness = Spring.StiffnessMedium)) {
                borderWidth(3.dp)
                borderColor(ButtonOnTertiary.copy(alpha = 0.7f))
            }
        }
        disabled {
            animate(tween(durationMillis = 250)) {
                scale(0.95f)
                background(ButtonSurfaceVariant)
                contentColor(ButtonOnSurfaceVariant)
            }
        }
    }

    private val glowStyle = Style {
        val glow = ButtonSecondary.copy(alpha = 0.55f)

        shape(RoundedCornerShape(20.dp))
        contentPadding(PaddingValues(horizontal = 26.dp, vertical = 14.dp))
        externalPaddingStart(8.dp)
        externalPaddingEnd(8.dp)
        background(ButtonSecondary)
        contentColor(ButtonOnSecondary)
        fontSize(15.sp)
        fontWeight(FontWeight.SemiBold)
        transformOrigin(TransformOrigin.Center)

        hovered {
            animate(tween(durationMillis = 260)) {
                borderWidth(4.dp)
                borderColor(glow)
                scale(1.04f)
                background(ButtonSecondary.copy(alpha = 0.92f))
            }
        }
        pressed {
            animate(tween(durationMillis = 140)) {
                scale(0.93f)
                borderWidth(6.dp)
                borderColor(ButtonSecondary.copy(alpha = 0.35f))
            }
        }
        focused {
            animate(tween(durationMillis = 300)) {
                borderWidth(5.dp)
                borderColor(Color.White.copy(alpha = 0.85f))
                scale(1.02f)
            }
        }
        disabled {
            animate(tween(durationMillis = 200)) {
                background(ButtonSurfaceVariant)
                contentColor(ButtonOnSurfaceVariant)
                borderWidth(0.dp)
            }
        }
    }

    private val pillStyle = Style {
        shape(RoundedCornerShape(50))
        contentPadding(PaddingValues(horizontal = 32.dp, vertical = 12.dp))
        externalPaddingStart(6.dp)
        externalPaddingEnd(6.dp)
        background(ButtonSurface)
        contentColor(ButtonOnSurface)
        borderWidth(1.dp)
        borderColor(ButtonOutline.copy(alpha = 0.5f))
        fontSize(14.sp)
        fontWeight(FontWeight.Medium)
        letterSpacing(0.3.sp)
        transformOrigin(TransformOrigin.Center)

        hovered {
            animate(tween(durationMillis = 220)) {
                background(ButtonPrimary.copy(alpha = 0.08f))
                borderColor(ButtonPrimary.copy(alpha = 0.6f))
                letterSpacing(0.8.sp)
            }
        }
        pressed {
            animate(tween(durationMillis = 180)) {
                background(ButtonPrimary)
                contentColor(ButtonOnPrimary)
                letterSpacing(2.sp)
                scale(0.97f)
                borderWidth(0.dp)
            }
        }
        focused {
            animate(tween(durationMillis = 200)) {
                borderWidth(2.dp)
                borderColor(ButtonPrimary)
            }
        }
        disabled {
            animate(tween(durationMillis = 200)) {
                contentColor(ButtonOnSurface.copy(alpha = 0.38f))
                background(ButtonSurfaceVariant.copy(alpha = 0.5f))
            }
        }
    }

    private val invertedStyle = Style {
        shape(RoundedCornerShape(10.dp))
        contentPadding(PaddingValues(horizontal = 20.dp, vertical = 14.dp))
        externalPaddingStart(8.dp)
        externalPaddingEnd(8.dp)
        background(Color.White)
        contentColor(Color.White)
        fontSize(15.sp)
        fontWeight(FontWeight.SemiBold)
        transformOrigin(TransformOrigin.Center)

        hovered {
            animate(tween(durationMillis = 200)) {
                background(ButtonBackground)
                contentColor(ButtonOnBackground)
                borderWidth(2.dp)
                borderColor(ButtonOnBackground)
            }
        }
        pressed {
            animate(tween(durationMillis = 160)) {
                background(ButtonError)
                contentColor(ButtonOnError)
                scale(0.95f)
                borderWidth(0.dp)
            }
        }
        focused {
            animate(tween(durationMillis = 220)) {
                borderWidth(2.dp)
                borderColor(ButtonPrimary)
            }
        }
        disabled {
            animate(tween(durationMillis = 200)) {
                background(ButtonSurfaceVariant)
                contentColor(ButtonOnSurfaceVariant)
            }
        }
    }

    private val elevatedStyle = Style {
        val shadow = ButtonOnSurface.copy(alpha = 0.18f)

        shape(RoundedCornerShape(16.dp))
        contentPadding(PaddingValues(horizontal = 24.dp, vertical = 16.dp))
        externalPaddingStart(10.dp)
        externalPaddingEnd(10.dp)
        externalPaddingTop(4.dp)
        externalPaddingBottom(4.dp)
        background(ButtonSurface)
        contentColor(ButtonOnSurface)
        borderWidth(1.dp)
        borderColor(shadow)
        fontSize(16.sp)
        fontWeight(FontWeight.Medium)
        transformOrigin(TransformOrigin(0.5f, 1f))

        hovered {
            animate(tween(durationMillis = 200)) {
                scale(1.03f)
                translationY(3f)
                borderWidth(2.dp)
                borderColor(shadow.copy(alpha = 0.35f))
            }
        }
        pressed {
            animate(tween(durationMillis = 120)) {
                scale(0.98f)
                translationY(2f)
                borderWidth(1.dp)
                background(ButtonSurfaceVariant)
            }
        }
        focused {
            animate(tween(durationMillis = 250)) {
                borderWidth(2.dp)
                borderColor(ButtonAccent)
            }
        }
        disabled {
            animate(tween(durationMillis = 200)) {
                scale(0.97f)
                contentColor(ButtonOnSurface.copy(alpha = 0.38f))
                borderColor(Color.Transparent)
            }
        }
    }

    private val neonStyle = Style {
        val neonStart = Color(0xFF7C4DFF)
        val neonEnd = Color(0xFF00E5FF)
        val neonPressedStart = Color(0xFFFF4081)
        val neonPressedEnd = Color(0xFFFFEA00)

        shape(RoundedCornerShape(18.dp))
        contentPadding(PaddingValues(horizontal = 28.dp, vertical = 14.dp))
        externalPaddingStart(8.dp)
        externalPaddingEnd(8.dp)
        background(Brush.linearGradient(listOf(neonStart, neonEnd)))
        contentColor(Color.White)
        fontSize(16.sp)
        fontWeight(FontWeight.Bold)
        letterSpacing(0.5.sp)
        transformOrigin(TransformOrigin.Center)

        hovered {
            animate(tween(durationMillis = 280)) {
                scale(1.05f)
                borderWidth(2.dp)
                borderColor(ButtonAccentLight.copy(alpha = 0.6f))
                letterSpacing(1.2.sp)
            }
        }
        pressed {
            animate(
                spring(
                    dampingRatio = Spring.DampingRatioMediumBouncy,
                    stiffness = Spring.StiffnessMediumLow,
                )
            ) {
                background(Brush.linearGradient(listOf(neonPressedStart, neonPressedEnd)))
                scale(0.9f)
                rotationZ(-2f)
                letterSpacing(2.5.sp)
            }
        }
        focused {
            animate(tween(durationMillis = 300)) {
                borderWidth(3.dp)
                borderColor(Color.White)
                scale(1.02f)
            }
        }
        disabled {
            animate(tween(durationMillis = 250)) {
                background(Brush.linearGradient(listOf(Color.Gray, Color.DarkGray)))
                contentColor(Color.White.copy(alpha = 0.5f))
                scale(0.96f)
            }
        }
    }
}
