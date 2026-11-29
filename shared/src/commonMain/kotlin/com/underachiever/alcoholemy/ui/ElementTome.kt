package com.underachiever.alcoholemy.ui

import alcoholemy.shared.generated.resources.Res
import alcoholemy.shared.generated.resources.btn_close
import alcoholemy.shared.generated.resources.tome_active_only
import alcoholemy.shared.generated.resources.tome_empty_filter
import alcoholemy.shared.generated.resources.tome_filter_all
import alcoholemy.shared.generated.resources.tome_filter_category
import alcoholemy.shared.generated.resources.tome_header_title
import alcoholemy.shared.generated.resources.tome_hide_finals
import alcoholemy.shared.generated.resources.tome_multi_add_off
import alcoholemy.shared.generated.resources.tome_multi_add_on
import alcoholemy.shared.generated.resources.tome_search_placeholder
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.FastOutLinearInEasing
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.underachiever.alcoholemy.data.AlcoholemyCatalog
import com.underachiever.alcoholemy.model.AlchemyElement
import com.underachiever.alcoholemy.model.ElementCategory
import com.underachiever.alcoholemy.state.AlcoholemyGameState
import org.jetbrains.compose.resources.stringResource

/**
 * Animated overlay modal opened by the "+ Elements" button so the Crucible gets the full screen play area.
 * Smoothly animates both opening (fade + slide up + scale in) and closing (fade + slide down + scale out).
 */
@Composable
fun ElementMenuModal(
    visible: Boolean,
    gameState: AlcoholemyGameState,
    onDismiss: () -> Unit
) {
    // Scrim fade animation
    AnimatedVisibility(
        visible = visible,
        enter = fadeIn(animationSpec = tween(durationMillis = 240)),
        exit = fadeOut(animationSpec = tween(durationMillis = 200))
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.Black.copy(alpha = 0.72f))
                .clickable(
                    interactionSource = remember { MutableInteractionSource() },
                    indication = null,
                    onClick = onDismiss
                )
        )
    }

    // Menu Panel slide + scale + fade animation
    AnimatedVisibility(
        visible = visible,
        enter = slideInVertically(
            initialOffsetY = { fullHeight -> fullHeight / 2 },
            animationSpec = tween(durationMillis = 280, easing = FastOutSlowInEasing)
        ) + scaleIn(
            initialScale = 0.90f,
            animationSpec = tween(durationMillis = 280, easing = FastOutSlowInEasing)
        ) + fadeIn(
            animationSpec = tween(durationMillis = 220)
        ),
        exit = slideOutVertically(
            targetOffsetY = { fullHeight -> fullHeight / 2 },
            animationSpec = tween(durationMillis = 220, easing = FastOutLinearInEasing)
        ) + scaleOut(
            targetScale = 0.90f,
            animationSpec = tween(durationMillis = 220, easing = FastOutLinearInEasing)
        ) + fadeOut(
            animationSpec = tween(durationMillis = 180)
        )
    ) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Box(
                modifier = Modifier
                    .widthIn(max = 540.dp)
                    .fillMaxWidth(0.95f)
                    .fillMaxHeight(0.84f)
                    .shadow(20.dp, RoundedCornerShape(14.dp))
                    .clickable(
                        interactionSource = remember { MutableInteractionSource() },
                        indication = null,
                        onClick = {}
                    )
            ) {
                ElementTome(
                    gameState = gameState,
                    onClose = onDismiss,
                    onElementSpawned = {
                        if (!gameState.keepElementMenuOpen) {
                            onDismiss()
                        }
                    }
                )
            }
        }
    }
}

@Composable
fun ElementTome(
    gameState: AlcoholemyGameState,
    onClose: (() -> Unit)? = null,
    onElementSpawned: (() -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    val discoveredAll = gameState.discoveredElements
    val query = gameState.searchQuery.trim().lowercase()

    // Localized filtering so search works in English, French, and Spanish
    val elements = discoveredAll.filter { element ->
        val matchesCategory = gameState.selectedCategory == null || element.category == gameState.selectedCategory
        val matchesTerminal = !gameState.hideTerminalElements || !AlcoholemyCatalog.isTerminal(element.id)
        if (!matchesCategory || !matchesTerminal) {
            false
        } else if (query.isEmpty()) {
            true
        } else {
            val localizedName = stringResource(element.nameRes).lowercase()
            val localizedFlavor = stringResource(element.flavorTextRes).lowercase()
            localizedName.contains(query) ||
                localizedFlavor.contains(query) ||
                element.name.lowercase().contains(query)
        }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .clip(RoundedCornerShape(14.dp))
            .background(AlchemyPalette.TomeBg)
            .border(1.8.dp, AlchemyPalette.BrassGold, RoundedCornerShape(14.dp))
            .padding(10.dp)
    ) {
        // 0. Menu Title & Controls Row
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = stringResource(
                        Res.string.tome_header_title,
                        discoveredAll.size,
                        gameState.totalElementCount
                    ),
                    color = AlchemyPalette.BrassGold,
                    fontSize = 14.sp,
                    fontFamily = FontFamily.Serif,
                    fontWeight = FontWeight.Bold,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                // Multi-spawn pin toggle
                val stayOpen = gameState.keepElementMenuOpen
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(6.dp))
                        .background(
                            if (stayOpen) AlchemyPalette.BrassGold.copy(alpha = 0.25f)
                            else AlchemyPalette.PanelSurface
                        )
                        .border(
                            width = 1.dp,
                            color = if (stayOpen) AlchemyPalette.BrassGold else AlchemyPalette.BrassDark,
                            shape = RoundedCornerShape(6.dp)
                        )
                        .clickable { gameState.keepElementMenuOpen = !stayOpen }
                        .padding(horizontal = 8.dp, vertical = 5.dp)
                ) {
                    Text(
                        text = if (stayOpen) {
                            stringResource(Res.string.tome_multi_add_on)
                        } else {
                            stringResource(Res.string.tome_multi_add_off)
                        },
                        color = if (stayOpen) AlchemyPalette.BrassBright else AlchemyPalette.ParchmentMid,
                        fontSize = 11.sp,
                        fontFamily = FontFamily.Serif
                    )
                }

                if (onClose != null) {
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(6.dp))
                            .background(AlchemyPalette.ObsidianBg)
                            .border(1.dp, AlchemyPalette.BrassMuted, RoundedCornerShape(6.dp))
                            .clickable { onClose() }
                            .padding(horizontal = 10.dp, vertical = 5.dp)
                    ) {
                        Text(
                            text = stringResource(Res.string.btn_close),
                            color = AlchemyPalette.ParchmentLight,
                            fontSize = 11.sp,
                            fontFamily = FontFamily.Serif,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                }
            }
        }

        Spacer(Modifier.height(8.dp))

        // 1. Search bar + "Hide Final (✦/💀)" toggle row
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            // Search input box
            Box(
                modifier = Modifier
                    .weight(1f)
                    .height(32.dp)
                    .clip(RoundedCornerShape(7.dp))
                    .background(AlchemyPalette.PanelSurface)
                    .border(1.dp, AlchemyPalette.BrassDark, RoundedCornerShape(7.dp))
                    .padding(horizontal = 10.dp),
                contentAlignment = Alignment.CenterStart
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "🔍",
                        fontSize = 12.sp,
                        modifier = Modifier.padding(end = 6.dp)
                    )
                    Box(modifier = Modifier.weight(1f)) {
                        if (gameState.searchQuery.isEmpty()) {
                            Text(
                                text = stringResource(Res.string.tome_search_placeholder, elements.size),
                                color = AlchemyPalette.ParchmentDim,
                                fontSize = 12.sp,
                                fontFamily = FontFamily.Serif,
                                fontStyle = FontStyle.Italic,
                                maxLines = 1
                            )
                        }
                        BasicTextField(
                            value = gameState.searchQuery,
                            onValueChange = { gameState.searchQuery = it },
                            singleLine = true,
                            textStyle = TextStyle(
                                color = AlchemyPalette.ParchmentLight,
                                fontSize = 12.sp,
                                fontFamily = FontFamily.Serif
                            ),
                            cursorBrush = SolidColor(AlchemyPalette.BrassGold),
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                    if (gameState.searchQuery.isNotEmpty()) {
                        Text(
                            text = "✕",
                            color = AlchemyPalette.ParchmentMid,
                            fontSize = 12.sp,
                            modifier = Modifier
                                .clickable { gameState.searchQuery = "" }
                                .padding(start = 6.dp)
                        )
                    }
                }
            }

            // Classic Alchemy "Hide Final / Terminal Elements" toggle button
            val hideFinals = gameState.hideTerminalElements
            Box(
                modifier = Modifier
                    .height(32.dp)
                    .clip(RoundedCornerShape(7.dp))
                    .background(
                        if (hideFinals) AlchemyPalette.BrassGold.copy(alpha = 0.22f)
                        else AlchemyPalette.PanelSurface
                    )
                    .border(
                        width = 1.dp,
                        color = if (hideFinals) AlchemyPalette.BrassGold else AlchemyPalette.BrassDark,
                        shape = RoundedCornerShape(7.dp)
                    )
                    .clickable { gameState.hideTerminalElements = !hideFinals }
                    .padding(horizontal = 9.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = if (hideFinals) {
                        stringResource(Res.string.tome_active_only)
                    } else {
                        stringResource(Res.string.tome_hide_finals)
                    },
                    color = if (hideFinals) AlchemyPalette.BrassBright else AlchemyPalette.ParchmentMid,
                    fontSize = 11.sp,
                    fontFamily = FontFamily.Serif,
                    fontWeight = if (hideFinals) FontWeight.Bold else FontWeight.Normal
                )
            }
        }

        Spacer(Modifier.height(6.dp))

        // 2. Category Filter Tabs
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(5.dp)
        ) {
            CategoryFilterChip(
                label = stringResource(Res.string.tome_filter_all, discoveredAll.size),
                rune = "⚗️",
                isSelected = gameState.selectedCategory == null,
                accentColor = AlchemyPalette.BrassGold,
                onClick = { gameState.selectedCategory = null }
            )

            for (cat in ElementCategory.entries) {
                val countInCat = discoveredAll.count { it.category == cat }
                val totalInCat = AlcoholemyCatalog.elements.count { it.category == cat }
                CategoryFilterChip(
                    label = stringResource(
                        Res.string.tome_filter_category,
                        stringResource(cat.shortNameRes),
                        countInCat,
                        totalInCat
                    ),
                    rune = cat.rune,
                    isSelected = gameState.selectedCategory == cat,
                    accentColor = cat.borderColor,
                    onClick = {
                        gameState.selectedCategory =
                            if (gameState.selectedCategory == cat) null else cat
                    }
                )
            }
        }

        Spacer(Modifier.height(8.dp))

        // 3. Discovered Elements Grid
        if (elements.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = stringResource(Res.string.tome_empty_filter),
                    color = AlchemyPalette.ParchmentDim,
                    fontSize = 12.sp,
                    fontFamily = FontFamily.Serif,
                    fontStyle = FontStyle.Italic,
                    textAlign = TextAlign.Center
                )
            }
        } else {
            LazyVerticalGrid(
                columns = GridCells.Adaptive(minSize = TOME_TILE_MIN_WIDTH_DP.dp),
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(2.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(elements, key = { it.id }) { element ->
                    val addedCount = gameState.getMultiAddCount(element.id)
                    TomeElementCard(
                        element = element,
                        isMultiAddMode = gameState.keepElementMenuOpen,
                        addedCount = addedCount,
                        onSpawn = {
                            if (gameState.keepElementMenuOpen) {
                                gameState.addFromElementMenu(element.id)
                            } else {
                                gameState.spawnOnBoard(element.id)
                            }
                            onElementSpawned?.invoke()
                        },
                        onDecrement = {
                            gameState.decrementMultiAdd(element.id)
                        },
                        onRemoveAll = {
                            gameState.removeAllMultiAdd(element.id)
                        },
                        onInspect = {
                            gameState.inspectedElement = element
                        }
                    )
                }
            }
        }
    }
}

@Composable
private fun CategoryFilterChip(
    label: String,
    rune: String,
    isSelected: Boolean,
    accentColor: Color,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .clip(RoundedCornerShape(16.dp))
            .background(
                if (isSelected) accentColor.copy(alpha = 0.25f)
                else AlchemyPalette.PanelSurface
            )
            .border(
                width = if (isSelected) 1.4.dp else 1.dp,
                color = if (isSelected) accentColor else AlchemyPalette.BrassDark,
                shape = RoundedCornerShape(16.dp)
            )
            .clickable { onClick() }
            .padding(horizontal = 9.dp, vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = rune,
            fontSize = 11.sp,
            color = accentColor
        )
        Spacer(Modifier.width(4.dp))
        Text(
            text = label,
            color = if (isSelected) AlchemyPalette.ParchmentLight else AlchemyPalette.ParchmentMid,
            fontSize = 11.sp,
            fontFamily = FontFamily.Serif,
            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
        )
    }
}

internal const val TOME_MIN_TOUCH_TARGET_DP = 48
internal const val TOME_TILE_MIN_WIDTH_DP = 140
internal const val TOME_TILE_HEIGHT_DP = 132
internal const val TOME_CONTROL_GAP_DP = 2

internal data class TomeMultiAddTouchBounds(
    val tileWidthPx: Int,
    val tileHeightPx: Int,
    val deleteItemsX: Int,
    val deleteItemsY: Int,
    val deleteItemsWidthPx: Int,
    val deleteItemsHeightPx: Int,
    val removeItemX: Int,
    val removeItemY: Int,
    val removeItemWidthPx: Int,
    val removeItemHeightPx: Int,
    val leftMetaRightPx: Int,
    val leftMetaBottomPx: Int,
    val contentTopY: Int
) {
    fun hasValidTouchTargets(minTouchTargetPx: Int): Boolean =
        deleteItemsWidthPx >= minTouchTargetPx &&
            deleteItemsHeightPx >= minTouchTargetPx &&
            removeItemWidthPx >= minTouchTargetPx &&
            removeItemHeightPx >= minTouchTargetPx

    fun hasOverlap(): Boolean {
        val buttonsOverlapEachOther =
            deleteItemsX + deleteItemsWidthPx > removeItemX &&
                deleteItemsY < removeItemY + removeItemHeightPx &&
                deleteItemsY + deleteItemsHeightPx > removeItemY
        val overlapsLeftMeta =
            leftMetaRightPx > deleteItemsX && leftMetaBottomPx > deleteItemsY
        val overlapsContent =
            maxOf(deleteItemsY + deleteItemsHeightPx, removeItemY + removeItemHeightPx) > contentTopY
        val exceedsTile =
            deleteItemsX < 0 ||
                deleteItemsY < 0 ||
                removeItemX + removeItemWidthPx > tileWidthPx ||
                maxOf(deleteItemsY + deleteItemsHeightPx, removeItemY + removeItemHeightPx) > tileHeightPx ||
                contentTopY >= tileHeightPx
        return buttonsOverlapEachOther || overlapsLeftMeta || overlapsContent || exceedsTile
    }
}

internal fun computeTomeMultiAddTouchBounds(
    tileWidthPx: Int,
    tileHeightPx: Int,
    touchTargetPx: Int,
    buttonGapPx: Int,
    leftMetaRightPx: Int,
    leftMetaBottomPx: Int
): TomeMultiAddTouchBounds {
    val removeItemX = tileWidthPx - touchTargetPx
    val deleteItemsX = removeItemX - buttonGapPx - touchTargetPx
    return TomeMultiAddTouchBounds(
        tileWidthPx = tileWidthPx,
        tileHeightPx = tileHeightPx,
        deleteItemsX = deleteItemsX,
        deleteItemsY = 0,
        deleteItemsWidthPx = touchTargetPx,
        deleteItemsHeightPx = touchTargetPx,
        removeItemX = removeItemX,
        removeItemY = 0,
        removeItemWidthPx = touchTargetPx,
        removeItemHeightPx = touchTargetPx,
        leftMetaRightPx = leftMetaRightPx,
        leftMetaBottomPx = leftMetaBottomPx,
        contentTopY = touchTargetPx
    )
}

@Composable
private fun TomeElementCard(
    element: AlchemyElement,
    isMultiAddMode: Boolean,
    addedCount: Int,
    onSpawn: () -> Unit,
    onDecrement: () -> Unit,
    onRemoveAll: () -> Unit,
    onInspect: () -> Unit
) {
    val isTerminal = AlcoholemyCatalog.isTerminal(element.id)
    val isConsequence = element.category == ElementCategory.CONSEQUENCE
    val isAdded = addedCount > 0

    val cardBgColor = when {
        isAdded -> AlchemyPalette.CardBgSelected
        isConsequence -> Color(0xFF2B1216)
        else -> AlchemyPalette.CardBg
    }

    val cardBorderColor = when {
        isAdded -> AlchemyPalette.ElixirGreen
        else -> element.category.borderColor.copy(alpha = 0.65f)
    }

    Box(
        modifier = Modifier
            .height(TOME_TILE_HEIGHT_DP.dp)
            .clip(RoundedCornerShape(10.dp))
            .background(cardBgColor)
            .border(
                width = if (isAdded) 2.dp else 1.2.dp,
                color = cardBorderColor,
                shape = RoundedCornerShape(10.dp)
            )
            .clickable { onSpawn() }
    ) {
        // Top-left category rune / terminal indicator + Multi-Add counter pill
        Column(
            modifier = Modifier
                .align(Alignment.TopStart)
                .padding(start = 8.dp, top = 6.dp),
            verticalArrangement = Arrangement.spacedBy(3.dp),
            horizontalAlignment = Alignment.Start
        ) {
            Text(
                text = if (isTerminal) {
                    if (isConsequence) "💀" else "✦"
                } else {
                    element.category.rune
                },
                fontSize = 10.sp,
                color = element.category.borderColor
            )

            if (isAdded) {
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(6.dp))
                        .background(AlchemyPalette.ElixirGreen)
                        .padding(horizontal = 5.dp, vertical = 1.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = addedCount.toString(),
                        color = AlchemyPalette.ObsidianBg,
                        fontSize = 10.sp,
                        fontFamily = FontFamily.Monospace,
                        fontWeight = FontWeight.Bold
                    )
                }
            } else if (isMultiAddMode) {
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(6.dp))
                        .background(AlchemyPalette.ObsidianBg.copy(alpha = 0.65f))
                        .border(0.8.dp, AlchemyPalette.BrassDark, RoundedCornerShape(6.dp))
                        .padding(horizontal = 5.dp, vertical = 1.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "0",
                        color = AlchemyPalette.ParchmentDim,
                        fontSize = 9.5.sp,
                        fontFamily = FontFamily.Monospace
                    )
                }
            }
        }

        // Top-right 48x48dp Delete Items + Remove Item Controls (or Info '?' when not in Multi-Add)
        if (isAdded) {
            Row(
                modifier = Modifier.align(Alignment.TopEnd),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(TOME_CONTROL_GAP_DP.dp)
            ) {
                // Delete items touch target (48x48dp): removes all added instances of this element
                Box(
                    modifier = Modifier
                        .size(TOME_MIN_TOUCH_TARGET_DP.dp)
                        .clip(RoundedCornerShape(10.dp))
                        .clickable { onRemoveAll() },
                    contentAlignment = Alignment.Center
                ) {
                    Box(
                        modifier = Modifier
                            .size(32.dp)
                            .clip(CircleShape)
                            .background(AlchemyPalette.RegretCrimson.copy(alpha = 0.28f))
                            .border(1.dp, AlchemyPalette.RegretCrimson, CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "🗑️",
                            fontSize = 14.sp
                        )
                    }
                }

                // Remove item touch target (48x48dp): subtracts 1 instance of this element
                Box(
                    modifier = Modifier
                        .size(TOME_MIN_TOUCH_TARGET_DP.dp)
                        .clip(RoundedCornerShape(10.dp))
                        .clickable { onDecrement() },
                    contentAlignment = Alignment.Center
                ) {
                    Box(
                        modifier = Modifier
                            .size(32.dp)
                            .clip(CircleShape)
                            .background(AlchemyPalette.BrassDark)
                            .border(1.dp, AlchemyPalette.BrassGold, CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "−",
                            color = AlchemyPalette.ParchmentLight,
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        } else if (!isMultiAddMode) {
            // Standard mode: Info '?' button in top-right with 48x48dp touch target
            Box(
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .size(TOME_MIN_TOUCH_TARGET_DP.dp)
                    .clip(RoundedCornerShape(10.dp))
                    .clickable { onInspect() },
                contentAlignment = Alignment.Center
            ) {
                Box(
                    modifier = Modifier
                        .size(26.dp)
                        .clip(CircleShape)
                        .background(AlchemyPalette.ObsidianBg.copy(alpha = 0.65f))
                        .border(1.dp, AlchemyPalette.BrassDark, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "?",
                        color = AlchemyPalette.ParchmentMid,
                        fontSize = 11.sp,
                        fontFamily = FontFamily.Serif,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }

        // Center Icon + Element Name below the 48dp top touch-target row
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(
                    start = 8.dp,
                    top = TOME_MIN_TOUCH_TARGET_DP.dp,
                    end = 8.dp,
                    bottom = 8.dp
                ),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = element.icon,
                fontSize = 28.sp
            )
            Spacer(Modifier.height(3.dp))
            Text(
                text = stringResource(element.nameRes),
                color = if (isAdded) AlchemyPalette.BrassBright else AlchemyPalette.ParchmentLight,
                fontSize = 11.5.sp,
                lineHeight = 13.5.sp,
                fontFamily = FontFamily.Serif,
                fontWeight = if (isAdded) FontWeight.Bold else FontWeight.Medium,
                textAlign = TextAlign.Center,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}
