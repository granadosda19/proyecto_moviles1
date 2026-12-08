package com.example.crikrida.ui.theme

import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color

val Ink = Color(0xFF060A16)
val Navy = Color(0xFF0B1222)
val Panel = Color(0xFF111A30)
val PanelHigh = Color(0xFF17223D)
val Outline = Color(0xFF26345A)

val Cyan = Color(0xFF22D3EE)
val Violet = Color(0xFF8B5CF6)
val Magenta = Color(0xFFD946EF)

val Mint = Color(0xFF34D399)
val Amber = Color(0xFFFBBF24)
val Rose = Color(0xFFFB7185)

val TextPrimary = Color(0xFFE8EEFF)
val TextMuted = Color(0xFF8DA0C8)

val BrandGradient: Brush = Brush.linearGradient(listOf(Cyan, Violet))
val BrandGradientSoft: Brush = Brush.linearGradient(
    listOf(Cyan.copy(alpha = 0.22f), Violet.copy(alpha = 0.32f))
)
val BorderGradient: Brush = Brush.linearGradient(
    listOf(Cyan.copy(alpha = 0.55f), Violet.copy(alpha = 0.55f))
)
