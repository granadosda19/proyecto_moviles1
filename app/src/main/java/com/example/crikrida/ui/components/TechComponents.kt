package com.example.crikrida.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.crikrida.R
import com.example.crikrida.ui.theme.Amber
import com.example.crikrida.ui.theme.BrandGradient
import com.example.crikrida.ui.theme.Cyan
import com.example.crikrida.ui.theme.Ink
import com.example.crikrida.ui.theme.Mint
import com.example.crikrida.ui.theme.Navy
import com.example.crikrida.ui.theme.Outline
import com.example.crikrida.ui.theme.Panel
import com.example.crikrida.ui.theme.TextMuted
import com.example.crikrida.ui.theme.TextPrimary
import com.example.crikrida.ui.theme.Violet

@Composable
fun TechBackground(
    modifier: Modifier = Modifier,
    content: @Composable BoxScope.() -> Unit
) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    listOf(Ink, Navy, Color(0xFF0E1530))
                )
            )
            .drawBehind {
                val gridColor = Outline.copy(alpha = 0.28f)
                val step = 36.dp.toPx()

                var x = 0f
                while (x < size.width) {
                    drawLine(
                        color = gridColor,
                        start = Offset(x, 0f),
                        end = Offset(x, size.height),
                        strokeWidth = 1f
                    )
                    x += step
                }

                var y = 0f
                while (y < size.height) {
                    drawLine(
                        color = gridColor,
                        start = Offset(0f, y),
                        end = Offset(size.width, y),
                        strokeWidth = 1f
                    )
                    y += step
                }

                val glowRadius = size.width * 0.8f

                val topCenter = Offset(size.width * 0.1f, size.height * 0.04f)
                drawCircle(
                    brush = Brush.radialGradient(
                        colors = listOf(Cyan.copy(alpha = 0.30f), Color.Transparent),
                        center = topCenter,
                        radius = glowRadius
                    ),
                    radius = glowRadius,
                    center = topCenter
                )

                val bottomCenter = Offset(size.width * 0.95f, size.height * 0.96f)
                drawCircle(
                    brush = Brush.radialGradient(
                        colors = listOf(Violet.copy(alpha = 0.34f), Color.Transparent),
                        center = bottomCenter,
                        radius = glowRadius
                    ),
                    radius = glowRadius,
                    center = bottomCenter
                )
            },
        content = content
    )
}

@Composable
fun BrandMark(
    modifier: Modifier = Modifier,
    size: Dp = 56.dp
) {
    Box(
        modifier = modifier
            .size(size)
            .clip(RoundedCornerShape(size * 0.3f))
            .background(BrandGradient),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = "CK",
            color = Ink,
            fontFamily = FontFamily.Monospace,
            fontWeight = FontWeight.ExtraBold,
            fontSize = (size.value * 0.38f).sp
        )
    }
}

@Composable
fun GradientButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    height: Dp = 52.dp
) {
    Box(
        modifier = modifier
            .height(height)
            .clip(RoundedCornerShape(14.dp))
            .background(BrandGradient)
            .clickable(role = Role.Button, onClick = onClick),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = text,
            color = Ink,
            style = MaterialTheme.typography.labelLarge
        )
    }
}

@Composable
fun StatusChip(
    isActive: Boolean,
    modifier: Modifier = Modifier
) {
    val accent = if (isActive) Mint else Amber

    Row(
        modifier = modifier
            .clip(RoundedCornerShape(50))
            .background(accent.copy(alpha = 0.14f))
            .padding(horizontal = 10.dp, vertical = 5.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(7.dp)
                .clip(CircleShape)
                .background(accent)
        )

        Spacer(modifier = Modifier.width(6.dp))

        Text(
            text = if (isActive) {
                stringResource(R.string.customer_status_active)
            } else {
                stringResource(R.string.customer_status_inactive)
            },
            color = accent,
            style = MaterialTheme.typography.labelSmall
        )
    }
}

@Composable
fun techFieldColors() = OutlinedTextFieldDefaults.colors(
    focusedTextColor = TextPrimary,
    unfocusedTextColor = TextPrimary,
    focusedBorderColor = Cyan,
    unfocusedBorderColor = Outline,
    focusedLabelColor = Cyan,
    unfocusedLabelColor = TextMuted,
    cursorColor = Cyan,
    focusedLeadingIconColor = Cyan,
    unfocusedLeadingIconColor = TextMuted,
    focusedContainerColor = Panel.copy(alpha = 0.6f),
    unfocusedContainerColor = Panel.copy(alpha = 0.6f),
    errorBorderColor = MaterialTheme.colorScheme.error
)

@Composable
fun techSwitchColors() = SwitchDefaults.colors(
    checkedThumbColor = Ink,
    checkedTrackColor = Cyan,
    checkedBorderColor = Cyan,
    uncheckedThumbColor = TextMuted,
    uncheckedTrackColor = Panel,
    uncheckedBorderColor = Outline
)
