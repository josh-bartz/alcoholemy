package com.underachiever.alcoholemy.ui

import alcoholemy.shared.generated.resources.Res
import alcoholemy.shared.generated.resources.btn_buy_drink
import alcoholemy.shared.generated.resources.crucible_drop_to_discard
import alcoholemy.shared.generated.resources.crucible_empty_instructions
import alcoholemy.shared.generated.resources.crucible_plus_elements
import alcoholemy.shared.generated.resources.crucible_sink_clear
import alcoholemy.shared.generated.resources.crucible_title
import alcoholemy.shared.generated.resources.crucible_watermark
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.Layout
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Constraints
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.underachiever.alcoholemy.data.AlcoholemyCatalog
import com.underachiever.alcoholemy.model.AlchemyElement
import com.underachiever.alcoholemy.model.BoardInstance
import com.underachiever.alcoholemy.model.CombinationEffect
import com.underachiever.alcoholemy.model.ElementCategory
import com.underachiever.alcoholemy.state.AlcoholemyGameState
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.hypot
import kotlin.math.roundToInt
import kotlin.math.sin
import org.jetbrains.compose.resources.stringResource

internal const val MIN_TOUCH_TARGET_DP = 48
internal const val BOARD_TILE_WIDTH_DP = 108
internal const val BOARD_TILE_HEIGHT_DP = 116

internal data class BoardTileTouchBounds(
    val tileWidthPx: Int,
    val tileHeightPx: Int,
    val removeTouchX: Int,
    val removeTouchY: Int,
    val removeTouchWidthPx: Int,
    val removeTouchHeightPx: Int,
    val runeRightPx: Int,
    val contentTopY: Int
) {
    fun hasValidRemoveTouchTarget(minTouchTargetPx: Int): Boolean =
        removeTouchWidthPx >= minTouchTargetPx && removeTouchHeightPx >= minTouchTargetPx

    fun hasOverlap(): Boolean {
        val overlapsRune = runeRightPx > removeTouchX
        val overlapsContent = removeTouchY + removeTouchHeightPx > contentTopY
        val exceedsTile = removeTouchX < 0 ||
            removeTouchY < 0 ||
            removeTouchX + removeTouchWidthPx > tileWidthPx ||
            removeTouchY + removeTouchHeightPx > tileHeightPx ||
            contentTopY >= tileHeightPx
        return overlapsRune || overlapsContent || exceedsTile
    }
}

internal fun computeBoardTileTouchBounds(
    tileWidthPx: Int,
    tileHeightPx: Int,
    removeTouchTargetPx: Int,
    runeRightPx: Int
): BoardTileTouchBounds {
    val removeX = tileWidthPx - removeTouchTargetPx
    val removeY = 0
    return BoardTileTouchBounds(
        tileWidthPx = tileWidthPx,
        tileHeightPx = tileHeightPx,
        removeTouchX = removeX,
        removeTouchY = removeY,
        removeTouchWidthPx = removeTouchTargetPx,
        removeTouchHeightPx = removeTouchTargetPx,
        runeRightPx = runeRightPx,
        contentTopY = removeTouchTargetPx
    )
}

@Composable
fun CrucibleBoard(
    gameState: AlcoholemyGameState,
    modifier: Modifier = Modifier
) {
    val density = LocalDensity.current
    val tileWidthDp = BOARD_TILE_WIDTH_DP.dp
    val tileHeightDp = BOARD_TILE_HEIGHT_DP.dp
    val tileWidthPx = with(density) { tileWidthDp.toPx() }
    val tileHeightPx = with(density) { tileHeightDp.toPx() }

    var draggingInstanceId by remember { mutableStateOf<Long?>(null) }

    val combineRadiusNormX = if (gameState.boardWidthPx > 0f) {
        (tileWidthPx * 0.92f / gameState.boardWidthPx).coerceIn(0.08f, 0.25f)
    } else 0.14f

    val combineRadiusNormY = if (gameState.boardHeightPx > 0f) {
        (tileHeightPx * 0.92f / gameState.boardHeightPx).coerceIn(0.08f, 0.25f)
    } else 0.14f

    // Determine if currently dragged tile is hovering over another tile
    val activeDragInstance = gameState.boardInstances.find { it.instanceId == draggingInstanceId }
    val hoveredTargetInstance = if (activeDragInstance != null) {
        gameState.boardInstances
            .filter { it.instanceId != activeDragInstance.instanceId }
            .minByOrNull { other ->
                val dx = (other.x - activeDragInstance.x) / combineRadiusNormX
                val dy = (other.y - activeDragInstance.y) / combineRadiusNormY
                hypot(dx, dy)
            }?.takeIf { other ->
                val dx = (other.x - activeDragInstance.x) / combineRadiusNormX
                val dy = (other.y - activeDragInstance.y) / combineRadiusNormY
                hypot(dx, dy) <= 1.15f
            }
    } else null

    val isHoveringTrash = activeDragInstance != null &&
        activeDragInstance.x > 0.84f &&
        activeDragInstance.y > 0.82f

    Box(
        modifier = modifier
            .fillMaxSize()
            .clip(RoundedCornerShape(10.dp))
            .border(1.5.dp, AlchemyPalette.BrassMuted, RoundedCornerShape(10.dp))
            .onSizeChanged { size ->
                if (size.width > 0 && size.height > 0) {
                    gameState.boardWidthPx = size.width.toFloat()
                    gameState.boardHeightPx = size.height.toFloat()
                }
            }
    ) {
        // 1. Sacred geometry & parchment canvas background
        AlchemicalCrucibleBackground(
            highlightCenter = draggingInstanceId != null || gameState.selectedBoardInstanceId != null
        )

        // 2. Empty state instructions when board is clear
        if (gameState.boardInstances.isEmpty()) {
            Column(
                modifier = Modifier
                    .align(Alignment.Center)
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "⚗️",
                    fontSize = 38.sp
                )
                Spacer(Modifier.height(6.dp))
                Text(
                    text = stringResource(Res.string.crucible_title),
                    color = AlchemyPalette.BrassGold,
                    fontFamily = FontFamily.Serif,
                    fontWeight = FontWeight.Bold,
                    fontSize = 15.sp,
                    letterSpacing = 1.5.sp
                )
                Spacer(Modifier.height(4.dp))
                Text(
                    text = stringResource(Res.string.crucible_empty_instructions),
                    color = AlchemyPalette.ParchmentDim,
                    fontFamily = FontFamily.Serif,
                    fontStyle = FontStyle.Italic,
                    fontSize = 12.sp,
                    textAlign = TextAlign.Center
                )
            }
        }

        // 3. Connection beam between dragged/selected tile and target tile
        if (activeDragInstance != null && hoveredTargetInstance != null) {
            Canvas(modifier = Modifier.fillMaxSize()) {
                val start = Offset(
                    activeDragInstance.x * size.width,
                    activeDragInstance.y * size.height
                )
                val end = Offset(
                    hoveredTargetInstance.x * size.width,
                    hoveredTargetInstance.y * size.height
                )
                drawLine(
                    color = AlchemyPalette.BrassBright,
                    start = start,
                    end = end,
                    strokeWidth = 3.dp.toPx(),
                    pathEffect = PathEffect.dashPathEffect(floatArrayOf(14f, 8f), 0f)
                )
                drawCircle(
                    color = AlchemyPalette.BrassBright.copy(alpha = 0.25f),
                    radius = 58.dp.toPx(),
                    center = end
                )
            }
        }

        // 4. Non-overlapping top bar (work-area hint watermark + "Buy Me a Drink" button),
        //    Quick "+ Elements" button, & Trash Cauldron zone
        CrucibleWorkAreaTopBar(
            onBuyDrinkClick = { gameState.showTipJarModal = true },
            modifier = Modifier
                .align(Alignment.TopStart)
                .fillMaxWidth()
                .padding(start = 10.dp, top = 6.dp, end = 8.dp)
        )

        // Bottom-Left "+ Elements" button for easy thumb access on phones
        Box(
            modifier = Modifier
                .align(Alignment.BottomStart)
                .padding(8.dp)
                .shadow(4.dp, RoundedCornerShape(8.dp))
                .clip(RoundedCornerShape(8.dp))
                .background(AlchemyPalette.PanelSurfaceLight)
                .border(1.2.dp, AlchemyPalette.BrassGold, RoundedCornerShape(8.dp))
                .clickable { gameState.showElementMenuModal = true }
                .padding(horizontal = 12.dp, vertical = 7.dp),
            contentAlignment = Alignment.Center
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(5.dp)
            ) {
                Text(
                    text = "🧪",
                    fontSize = 13.sp
                )
                Text(
                    text = stringResource(Res.string.crucible_plus_elements, gameState.discoveredCount),
                    color = AlchemyPalette.BrassBright,
                    fontSize = 11.5.sp,
                    fontFamily = FontFamily.Serif,
                    fontWeight = FontWeight.Bold
                )
            }
        }

        // Trash Cauldron in Bottom-Right corner
        Box(
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(8.dp)
                .clip(RoundedCornerShape(8.dp))
                .background(
                    if (isHoveringTrash) AlchemyPalette.RegretCrimson.copy(alpha = 0.35f)
                    else AlchemyPalette.ObsidianBg.copy(alpha = 0.65f)
                )
                .border(
                    width = 1.dp,
                    color = if (isHoveringTrash) AlchemyPalette.RegretCrimson else AlchemyPalette.BrassDark,
                    shape = RoundedCornerShape(8.dp)
                )
                .clickable { gameState.clearBoard() }
                .padding(horizontal = 10.dp, vertical = 6.dp),
            contentAlignment = Alignment.Center
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text(
                    text = if (isHoveringTrash) "🔥" else "🗑️",
                    fontSize = 14.sp
                )
                Text(
                    text = if (isHoveringTrash) {
                        stringResource(Res.string.crucible_drop_to_discard)
                    } else {
                        stringResource(Res.string.crucible_sink_clear)
                    },
                    color = if (isHoveringTrash) AlchemyPalette.ParchmentLight else AlchemyPalette.ParchmentDim,
                    fontSize = 10.sp,
                    fontFamily = FontFamily.Serif
                )
            }
        }

        // 5. Render each floating board element tile
        for (instance in gameState.boardInstances) {
            key(instance.instanceId) {
                val element = AlcoholemyCatalog.getElement(instance.elementId)
                if (element != null) {
                    val isSelected = gameState.selectedBoardInstanceId == instance.instanceId
                    val isHoveredTarget = hoveredTargetInstance?.instanceId == instance.instanceId
                    val isDragging = draggingInstanceId == instance.instanceId

                    BoardElementTile(
                        instance = instance,
                        element = element,
                        boardWidthPx = gameState.boardWidthPx,
                        boardHeightPx = gameState.boardHeightPx,
                        tileWidthPx = tileWidthPx,
                        tileHeightPx = tileHeightPx,
                        isSelected = isSelected,
                        isHoveredTarget = isHoveredTarget,
                        isDragging = isDragging,
                        onTap = {
                            gameState.onBoardInstanceTapped(instance.instanceId)
                        },
                        onDoubleTap = {
                            gameState.duplicateInstance(instance.instanceId)
                        },
                        onLongPress = {
                            gameState.inspectedElement = element
                        },
                        onDragStart = {
                            draggingInstanceId = instance.instanceId
                        },
                        onDrag = { newNormX, newNormY ->
                            gameState.moveInstance(instance.instanceId, newNormX, newNormY)
                        },
                        onDragEnd = {
                            draggingInstanceId = null
                            gameState.onDragEnd(
                                instanceId = instance.instanceId,
                                combineRadiusNormX = combineRadiusNormX,
                                combineRadiusNormY = combineRadiusNormY
                            )
                        },
                        onRemove = {
                            gameState.removeBoardInstance(instance.instanceId)
                        }
                    )
                }
            }
        }

        // 6. Animated Transmutation Effects (Ring & Spark Burst)
        for (effect in gameState.activeEffects) {
            key(effect.id) {
                TransmutationBurstEffect(
                    effect = effect,
                    onFinished = { gameState.consumeEffect(effect.id) }
                )
            }
        }
    }
}

@Composable
private fun BoardElementTile(
    instance: BoardInstance,
    element: AlchemyElement,
    boardWidthPx: Float,
    boardHeightPx: Float,
    tileWidthPx: Float,
    tileHeightPx: Float,
    isSelected: Boolean,
    isHoveredTarget: Boolean,
    isDragging: Boolean,
    onTap: () -> Unit,
    onDoubleTap: () -> Unit,
    onLongPress: () -> Unit,
    onDragStart: () -> Unit,
    onDrag: (Float, Float) -> Unit,
    onDragEnd: () -> Unit,
    onRemove: () -> Unit
) {
    val currentInstance by rememberUpdatedState(instance)
    val currentBoardW by rememberUpdatedState(boardWidthPx)
    val currentBoardH by rememberUpdatedState(boardHeightPx)

    val pixelX = (instance.x * boardWidthPx - tileWidthPx / 2f).roundToInt()
    val pixelY = (instance.y * boardHeightPx - tileHeightPx / 2f).roundToInt()

    val isTerminal = AlcoholemyCatalog.isTerminal(element.id)
    val borderColor = when {
        isSelected || isHoveredTarget -> AlchemyPalette.BrassBright
        isDragging -> AlchemyPalette.BrassGold
        element.category == ElementCategory.CONSEQUENCE -> ElementCategory.CONSEQUENCE.borderColor
        else -> element.category.borderColor.copy(alpha = 0.85f)
    }

    val bgColor = when {
        isSelected || isHoveredTarget -> AlchemyPalette.CardBgSelected
        element.category == ElementCategory.CONSEQUENCE -> Color(0xFF361419)
        else -> AlchemyPalette.CardBg
    }

    Box(
        modifier = Modifier
            .offset { IntOffset(pixelX, pixelY) }
            .size(width = BOARD_TILE_WIDTH_DP.dp, height = BOARD_TILE_HEIGHT_DP.dp)
            .shadow(
                elevation = if (isDragging || isSelected) 12.dp else 5.dp,
                shape = RoundedCornerShape(10.dp)
            )
            .clip(RoundedCornerShape(10.dp))
            .background(bgColor)
            .border(
                width = if (isSelected || isHoveredTarget || isDragging) 2.2.dp else 1.3.dp,
                color = borderColor,
                shape = RoundedCornerShape(10.dp)
            )
            .pointerInput(instance.instanceId) {
                detectTapGestures(
                    onTap = { onTap() },
                    onDoubleTap = { onDoubleTap() },
                    onLongPress = { onLongPress() }
                )
            }
            .pointerInput(instance.instanceId) {
                var dragNormX = 0f
                var dragNormY = 0f
                detectDragGestures(
                    onDragStart = {
                        dragNormX = currentInstance.x
                        dragNormY = currentInstance.y
                        onDragStart()
                    },
                    onDragCancel = {
                        onDragEnd()
                    },
                    onDragEnd = {
                        onDragEnd()
                    },
                    onDrag = { change, dragAmount ->
                        change.consume()
                        if (currentBoardW > 0f && currentBoardH > 0f) {
                            dragNormX = (dragNormX + dragAmount.x / currentBoardW).coerceIn(0.05f, 0.95f)
                            dragNormY = (dragNormY + dragAmount.y / currentBoardH).coerceIn(0.05f, 0.95f)
                            onDrag(dragNormX, dragNormY)
                        }
                    }
                )
            }
    ) {
        // Top-left category rune
        Text(
            text = element.category.rune,
            fontSize = 11.sp,
            color = element.category.borderColor,
            modifier = Modifier
                .align(Alignment.TopStart)
                .padding(start = 7.dp, top = 6.dp)
        )

        // Top-right terminal marker (* / skull in classic Alchemy) or 48x48dp quick-remove touch target when selected
        if (isSelected) {
            Box(
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .size(MIN_TOUCH_TARGET_DP.dp)
                    .clip(RoundedCornerShape(topEnd = 10.dp, bottomStart = 10.dp))
                    .clickable { onRemove() },
                contentAlignment = Alignment.Center
            ) {
                Box(
                    modifier = Modifier
                        .size(28.dp)
                        .clip(CircleShape)
                        .background(AlchemyPalette.RegretCrimson)
                        .border(1.dp, Color.White.copy(alpha = 0.65f), CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "✕",
                        color = Color.White,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        } else if (isTerminal) {
            Text(
                text = if (element.category == ElementCategory.CONSEQUENCE) "💀" else "✦",
                fontSize = 10.sp,
                color = if (element.category == ElementCategory.CONSEQUENCE) {
                    AlchemyPalette.RegretCrimson
                } else {
                    AlchemyPalette.BrassGold
                },
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(top = 6.dp, end = 7.dp)
            )
        }

        // Center Icon + Localized Element Name below the 48dp top control zone
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(
                    start = 6.dp,
                    top = MIN_TOUCH_TARGET_DP.dp,
                    end = 6.dp,
                    bottom = 6.dp
                ),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = element.icon,
                fontSize = 27.sp
            )
            Spacer(Modifier.height(2.dp))
            Text(
                text = stringResource(element.nameRes),
                color = AlchemyPalette.ParchmentLight,
                fontSize = 11.sp,
                lineHeight = 12.5.sp,
                fontFamily = FontFamily.Serif,
                fontWeight = FontWeight.SemiBold,
                textAlign = TextAlign.Center,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.widthIn(max = (BOARD_TILE_WIDTH_DP - 12).dp)
            )
        }
    }
}

@Composable
private fun TransmutationBurstEffect(
    effect: CombinationEffect,
    onFinished: () -> Unit
) {
    val progress = remember { Animatable(0f) }

    LaunchedEffect(effect.id) {
        progress.animateTo(
            targetValue = 1f,
            animationSpec = tween(
                durationMillis = if (effect.isNewDiscovery) 750 else 480,
                easing = FastOutSlowInEasing
            )
        )
        onFinished()
    }

    val p = progress.value
    val baseColor = when {
        !effect.isSuccess -> AlchemyPalette.ParchmentDim
        effect.resultElement?.category == ElementCategory.CONSEQUENCE -> AlchemyPalette.RegretCrimson
        effect.isNewDiscovery -> AlchemyPalette.BrassBright
        else -> AlchemyPalette.ElixirGreen
    }

    Canvas(modifier = Modifier.fillMaxSize()) {
        val center = Offset(effect.x * size.width, effect.y * size.height)
        val maxRadius = (if (effect.isNewDiscovery) 84.dp else 56.dp).toPx()
        val currentRadius = maxRadius * p
        val alpha = (1f - p).coerceIn(0f, 1f)

        // Outer expanding alchemical circle
        drawCircle(
            color = baseColor.copy(alpha = alpha * 0.85f),
            radius = currentRadius,
            center = center,
            style = Stroke(width = (3.5f * (1f - p * 0.5f)).dp.toPx())
        )

        // Inner glow flash
        drawCircle(
            color = baseColor.copy(alpha = alpha * 0.25f),
            radius = currentRadius * 0.65f,
            center = center
        )

        // 8 radial alchemical sparks
        if (effect.isSuccess) {
            for (i in 0 until 8) {
                val angle = (i * 45.0) * PI / 180.0
                val r1 = currentRadius * 0.55f
                val r2 = currentRadius * 1.15f
                drawLine(
                    color = baseColor.copy(alpha = alpha),
                    start = Offset(
                        center.x + (r1 * cos(angle)).toFloat(),
                        center.y + (r1 * sin(angle)).toFloat()
                    ),
                    end = Offset(
                        center.x + (r2 * cos(angle)).toFloat(),
                        center.y + (r2 * sin(angle)).toFloat()
                    ),
                    strokeWidth = 2.dp.toPx()
                )
            }
        }
    }
}

internal data class CrucibleTopBarSizing(
    val hintMaxWidthPx: Int,
    val isStacked: Boolean
)

internal data class CrucibleTopBarPlacement(
    val widthPx: Int,
    val heightPx: Int,
    val hintX: Int,
    val hintY: Int,
    val hintWidthPx: Int,
    val hintHeightPx: Int,
    val buttonX: Int,
    val buttonY: Int,
    val buttonWidthPx: Int,
    val buttonHeightPx: Int
) {
    fun hasOverlap(): Boolean {
        val horizontalOverlap = hintX < buttonX + buttonWidthPx && hintX + hintWidthPx > buttonX
        val verticalOverlap = hintY < buttonY + buttonHeightPx && hintY + hintHeightPx > buttonY
        return horizontalOverlap && verticalOverlap
    }
}

internal fun computeCrucibleTopBarSizing(
    availableWidthPx: Int,
    buttonWidthPx: Int,
    horizontalGapPx: Int,
    minSideBySideHintWidthPx: Int
): CrucibleTopBarSizing {
    val safeAvailableWidth = availableWidthPx.coerceAtLeast(0)
    val sideBySideHintWidth = safeAvailableWidth - buttonWidthPx - horizontalGapPx
    return if (sideBySideHintWidth >= minSideBySideHintWidthPx) {
        CrucibleTopBarSizing(
            hintMaxWidthPx = sideBySideHintWidth,
            isStacked = false
        )
    } else {
        CrucibleTopBarSizing(
            hintMaxWidthPx = safeAvailableWidth,
            isStacked = true
        )
    }
}

internal fun computeCrucibleTopBarPlacement(
    availableWidthPx: Int,
    sizing: CrucibleTopBarSizing,
    hintWidthPx: Int,
    hintHeightPx: Int,
    buttonWidthPx: Int,
    buttonHeightPx: Int,
    horizontalGapPx: Int,
    buttonTopInsetPx: Int,
    stackedVerticalGapPx: Int
): CrucibleTopBarPlacement {
    val safeWidth = availableWidthPx.coerceAtLeast(maxOf(hintWidthPx, buttonWidthPx))
    return if (!sizing.isStacked) {
        val hintX = 0
        val hintY = 0
        val buttonX = (safeWidth - buttonWidthPx).coerceAtLeast(hintWidthPx + horizontalGapPx)
        val buttonY = buttonTopInsetPx.coerceAtLeast(0)
        val totalWidth = maxOf(safeWidth, buttonX + buttonWidthPx)
        val totalHeight = maxOf(hintY + hintHeightPx, buttonY + buttonHeightPx)
        CrucibleTopBarPlacement(
            widthPx = totalWidth,
            heightPx = totalHeight,
            hintX = hintX,
            hintY = hintY,
            hintWidthPx = hintWidthPx,
            hintHeightPx = hintHeightPx,
            buttonX = buttonX,
            buttonY = buttonY,
            buttonWidthPx = buttonWidthPx,
            buttonHeightPx = buttonHeightPx
        )
    } else {
        val hintX = 0
        val hintY = 0
        val buttonX = (safeWidth - buttonWidthPx).coerceAtLeast(0)
        val buttonY = hintHeightPx + stackedVerticalGapPx.coerceAtLeast(0)
        val totalWidth = maxOf(safeWidth, hintWidthPx, buttonWidthPx)
        val totalHeight = buttonY + buttonHeightPx
        CrucibleTopBarPlacement(
            widthPx = totalWidth,
            heightPx = totalHeight,
            hintX = hintX,
            hintY = hintY,
            hintWidthPx = hintWidthPx,
            hintHeightPx = hintHeightPx,
            buttonX = buttonX,
            buttonY = buttonY,
            buttonWidthPx = buttonWidthPx,
            buttonHeightPx = buttonHeightPx
        )
    }
}

@Composable
private fun CrucibleWorkAreaTopBar(
    onBuyDrinkClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Layout(
        modifier = modifier,
        content = {
            Text(
                text = stringResource(Res.string.crucible_watermark),
                color = AlchemyPalette.ParchmentDim.copy(alpha = 0.55f),
                fontSize = 9.sp,
                lineHeight = 12.sp,
                fontFamily = FontFamily.Monospace,
                letterSpacing = 0.8.sp
            )

            Box(
                modifier = Modifier
                    .shadow(3.dp, RoundedCornerShape(8.dp))
                    .clip(RoundedCornerShape(8.dp))
                    .background(AlchemyPalette.ObsidianBg.copy(alpha = 0.82f))
                    .border(1.dp, AlchemyPalette.BrassGold.copy(alpha = 0.85f), RoundedCornerShape(8.dp))
                    .clickable { onBuyDrinkClick() }
                    .padding(horizontal = 10.dp, vertical = 5.dp),
                contentAlignment = Alignment.Center
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Text(
                        text = "🍻",
                        fontSize = 12.sp,
                        maxLines = 1
                    )
                    Text(
                        text = stringResource(Res.string.btn_buy_drink),
                        color = AlchemyPalette.BrassBright,
                        fontSize = 10.5.sp,
                        fontFamily = FontFamily.Serif,
                        fontWeight = FontWeight.SemiBold,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }
        }
    ) { measurables, constraints ->
        val hintMeasurable = measurables[0]
        val buttonMeasurable = measurables[1]

        val availableWidthPx = if (constraints.hasBoundedWidth) {
            constraints.maxWidth
        } else {
            constraints.minWidth
        }

        val horizontalGapPx = 8.dp.roundToPx()
        val minSideBySideHintWidthPx = 120.dp.roundToPx()
        val buttonTopInsetPx = 2.dp.roundToPx()
        val stackedVerticalGapPx = 6.dp.roundToPx()

        val buttonPlaceable = buttonMeasurable.measure(
            Constraints(
                minWidth = 0,
                maxWidth = availableWidthPx.coerceAtLeast(0)
            )
        )

        val sizing = computeCrucibleTopBarSizing(
            availableWidthPx = availableWidthPx,
            buttonWidthPx = buttonPlaceable.width,
            horizontalGapPx = horizontalGapPx,
            minSideBySideHintWidthPx = minSideBySideHintWidthPx
        )

        val hintPlaceable = hintMeasurable.measure(
            Constraints(
                minWidth = 0,
                maxWidth = sizing.hintMaxWidthPx.coerceAtLeast(0)
            )
        )

        val placement = computeCrucibleTopBarPlacement(
            availableWidthPx = availableWidthPx,
            sizing = sizing,
            hintWidthPx = hintPlaceable.width,
            hintHeightPx = hintPlaceable.height,
            buttonWidthPx = buttonPlaceable.width,
            buttonHeightPx = buttonPlaceable.height,
            horizontalGapPx = horizontalGapPx,
            buttonTopInsetPx = buttonTopInsetPx,
            stackedVerticalGapPx = stackedVerticalGapPx
        )

        val layoutWidth = placement.widthPx.coerceIn(constraints.minWidth, constraints.maxWidth)
        val layoutHeight = placement.heightPx.coerceIn(constraints.minHeight, constraints.maxHeight)

        layout(layoutWidth, layoutHeight) {
            hintPlaceable.placeRelative(placement.hintX, placement.hintY)
            buttonPlaceable.placeRelative(placement.buttonX, placement.buttonY)
        }
    }
}
