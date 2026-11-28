package com.underachiever.alcoholemy.ui

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.dp
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.min
import kotlin.math.sin

object AlchemyPalette {
    val ObsidianBg = Color(0xFF110E0B)
    val CrucibleBgCenter = Color(0xFF211A14)
    val CrucibleBgEdge = Color(0xFF100C09)
    val TomeBg = Color(0xFF18130F)
    val PanelSurface = Color(0xFF241D17)
    val PanelSurfaceLight = Color(0xFF2F261E)
    val CardBg = Color(0xFF282019)
    val CardBgSelected = Color(0xFF3E301D)

    val BrassGold = Color(0xFFD4AF37)
    val BrassBright = Color(0xFFFFDF73)
    val BrassMuted = Color(0xFF7D6328)
    val BrassDark = Color(0xFF473716)

    val ParchmentLight = Color(0xFFF3E5C8)
    val ParchmentMid = Color(0xFFC8B696)
    val ParchmentDim = Color(0xFF8C7A5B)

    val ElixirGreen = Color(0xFF52B788)
    val RegretCrimson = Color(0xFFE63946)
    val ArcanePurple = Color(0xFF9D4EDD)
}

/**
 * Draws the classic old-school Alchemy background on the Crucible workspace:
 * - Dark radial parchment/slate vignette
 * - Subtle grid lines like an alchemist's drafting table
 * - Concentric transmutation circles, octagon/hexagram geometry, and cardinal tick marks
 */
@Composable
fun AlchemicalCrucibleBackground(
    modifier: Modifier = Modifier,
    highlightCenter: Boolean = false
) {
    Canvas(modifier = modifier.fillMaxSize()) {
        val w = size.width
        val h = size.height
        val cx = w / 2f
        val cy = h / 2f
        val maxDim = maxOf(w, h)
        val baseRadius = min(w, h) * 0.34f

        // 1. Radial vignette backdrop
        drawRect(
            brush = Brush.radialGradient(
                colors = listOf(
                    AlchemyPalette.CrucibleBgCenter,
                    AlchemyPalette.CrucibleBgEdge
                ),
                center = Offset(cx, cy),
                radius = maxDim * 0.7f
            )
        )

        // 2. Subtle alchemist ledger grid
        val gridStep = 44.dp.toPx()
        val gridColor = AlchemyPalette.BrassMuted.copy(alpha = 0.07f)
        var gx = gridStep
        while (gx < w) {
            drawLine(
                color = gridColor,
                start = Offset(gx, 0f),
                end = Offset(gx, h),
                strokeWidth = 1f
            )
            gx += gridStep
        }
        var gy = gridStep
        while (gy < h) {
            drawLine(
                color = gridColor,
                start = Offset(0f, gy),
                end = Offset(w, gy),
                strokeWidth = 1f
            )
            gy += gridStep
        }

        // 3. Concentric transmutation rings
        val circleColor = if (highlightCenter) {
            AlchemyPalette.BrassGold.copy(alpha = 0.25f)
        } else {
            AlchemyPalette.BrassMuted.copy(alpha = 0.16f)
        }

        drawCircle(
            color = circleColor,
            radius = baseRadius,
            center = Offset(cx, cy),
            style = Stroke(width = 1.8.dp.toPx())
        )
        drawCircle(
            color = circleColor.copy(alpha = circleColor.alpha * 0.8f),
            radius = baseRadius * 0.88f,
            center = Offset(cx, cy),
            style = Stroke(
                width = 1.dp.toPx(),
                pathEffect = PathEffect.dashPathEffect(floatArrayOf(12f, 10f), 0f)
            )
        )
        drawCircle(
            color = circleColor.copy(alpha = circleColor.alpha * 0.7f),
            radius = baseRadius * 0.52f,
            center = Offset(cx, cy),
            style = Stroke(width = 1.2.dp.toPx())
        )

        // 4. Inscribed alchemical hexagram (two intersecting equilateral triangles)
        val triRadius = baseRadius * 0.88f
        for (offsetDeg in listOf(0.0, 60.0)) {
            val pts = (0..2).map { i ->
                val angle = (offsetDeg + i * 120.0 - 90.0) * PI / 180.0
                Offset(
                    x = cx + (triRadius * cos(angle)).toFloat(),
                    y = cy + (triRadius * sin(angle)).toFloat()
                )
            }
            drawLine(circleColor.copy(alpha = 0.11f), pts[0], pts[1], strokeWidth = 1.2.dp.toPx())
            drawLine(circleColor.copy(alpha = 0.11f), pts[1], pts[2], strokeWidth = 1.2.dp.toPx())
            drawLine(circleColor.copy(alpha = 0.11f), pts[2], pts[0], strokeWidth = 1.2.dp.toPx())
        }

        // 5. Cardinal and ordinal rays
        for (i in 0 until 8) {
            val angle = (i * 45.0) * PI / 180.0
            val innerR = baseRadius * 0.52f
            val outerR = baseRadius * 1.05f
            drawLine(
                color = circleColor.copy(alpha = 0.10f),
                start = Offset(
                    cx + (innerR * cos(angle)).toFloat(),
                    cy + (innerR * sin(angle)).toFloat()
                ),
                end = Offset(
                    cx + (outerR * cos(angle)).toFloat(),
                    cy + (outerR * sin(angle)).toFloat()
                ),
                strokeWidth = 1.dp.toPx()
            )
        }
    }
}
