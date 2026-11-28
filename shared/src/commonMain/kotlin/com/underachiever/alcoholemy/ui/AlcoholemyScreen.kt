package com.underachiever.alcoholemy.ui

import alcoholemy.shared.generated.resources.Res
import alcoholemy.shared.generated.resources.app_title
import alcoholemy.shared.generated.resources.btn_clear
import alcoholemy.shared.generated.resources.btn_elements
import alcoholemy.shared.generated.resources.btn_grimoire
import alcoholemy.shared.generated.resources.btn_hint
import alcoholemy.shared.generated.resources.header_consequences_count
import alcoholemy.shared.generated.resources.header_discovered_count
import alcoholemy.shared.generated.resources.log_welcome
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.underachiever.alcoholemy.ads.AlchemyBannerAdBar
import com.underachiever.alcoholemy.state.AlcoholemyGameState
import com.underachiever.alcoholemy.state.resolveLocalizedText
import org.jetbrains.compose.resources.stringResource

@Composable
fun AlcoholemyScreen(
    gameState: AlcoholemyGameState = remember { AlcoholemyGameState() }
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(AlchemyPalette.ObsidianBg)
            .safeContentPadding()
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 6.dp, vertical = 4.dp)
        ) {
            // 1. Compact Two-Line Top Header Box:
            //    Line 1: Still + App Name (1 line) + discovery counters
            //    Line 2: All action buttons (Elements, Hint, Grimoire, Clear, Reset)
            AlchemyHeaderBar(gameState = gameState)

            Spacer(Modifier.height(4.dp))

            // 2. Compact 1-Line Oracle Hint / Activity Ticker Strip
            AlchemyStatusTicker(gameState = gameState)

            Spacer(Modifier.height(4.dp))

            // 3. Full Play Area: Crucible Board occupies the entire workspace!
            CrucibleBoard(
                gameState = gameState,
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
            )

            Spacer(Modifier.height(4.dp))

            // 4. Bottom Banner Ad Dock
            AlchemyBannerAdBar()
        }

        // 5. Animated Element Menu Modal (always mounted so both enter and exit animations play)
        ElementMenuModal(
            visible = gameState.showElementMenuModal,
            gameState = gameState,
            onDismiss = {
                gameState.showElementMenuModal = false
                gameState.resetMultiAddSession()
            }
        )

        val currentDiscovery = gameState.latestDiscovery
        if (currentDiscovery != null) {
            DiscoveryPopupModal(
                discovery = currentDiscovery,
                onDismiss = { gameState.dismissDiscoveryModal() }
            )
        }

        val inspected = gameState.inspectedElement
        if (inspected != null) {
            ElementDossierModal(
                element = inspected,
                gameState = gameState,
                onDismiss = { gameState.inspectedElement = null }
            )
        }

        if (gameState.showGrimoireModal) {
            GrimoireEncyclopediaModal(
                gameState = gameState,
                onDismiss = { gameState.showGrimoireModal = false }
            )
        }

        if (gameState.showTipJarModal) {
            BuyMeADrinkModal(
                gameState = gameState,
                onDismiss = { gameState.showTipJarModal = false }
            )
        }

        if (gameState.showResetConfirmModal) {
            ResetConfirmModal(
                onConfirmReset = { gameState.resetProgress() },
                onDismiss = { gameState.showResetConfirmModal = false }
            )
        }
    }
}

@Composable
private fun AlchemyHeaderBar(gameState: AlcoholemyGameState) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(8.dp))
            .background(AlchemyPalette.PanelSurface)
            .border(1.2.dp, AlchemyPalette.BrassGold.copy(alpha = 0.75f), RoundedCornerShape(8.dp))
            .padding(horizontal = 8.dp, vertical = 5.dp),
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        // Line 1: Still icon + App Name on one line, with compact counters on the right
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = stringResource(Res.string.app_title),
                color = AlchemyPalette.BrassGold,
                fontSize = 15.sp,
                fontFamily = FontFamily.Serif,
                fontWeight = FontWeight.Bold,
                letterSpacing = 1.sp,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.weight(1f)
            )

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(5.dp)
            ) {
                // Discovered Counter Pill
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(10.dp))
                        .background(AlchemyPalette.ObsidianBg)
                        .border(1.dp, AlchemyPalette.BrassMuted, RoundedCornerShape(10.dp))
                        .padding(horizontal = 6.dp, vertical = 1.dp)
                ) {
                    Text(
                        text = stringResource(
                            Res.string.header_discovered_count,
                            gameState.discoveredCount,
                            gameState.totalElementCount
                        ),
                        color = AlchemyPalette.ParchmentLight,
                        fontSize = 10.sp,
                        fontFamily = FontFamily.Monospace,
                        fontWeight = FontWeight.Bold,
                        maxLines = 1
                    )
                }

                // Consequences / Regrets Counter Pill
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(10.dp))
                        .background(Color(0xFF2B1015))
                        .border(1.dp, AlchemyPalette.RegretCrimson.copy(alpha = 0.7f), RoundedCornerShape(10.dp))
                        .padding(horizontal = 6.dp, vertical = 1.dp)
                ) {
                    Text(
                        text = stringResource(
                            Res.string.header_consequences_count,
                            gameState.discoveredConsequencesCount,
                            gameState.totalConsequencesCount
                        ),
                        color = Color(0xFFFF8FA3),
                        fontSize = 10.sp,
                        fontFamily = FontFamily.Monospace,
                        fontWeight = FontWeight.Bold,
                        maxLines = 1
                    )
                }
            }
        }

        // Line 2: All action buttons on the second line
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(4.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            HeaderActionButton(
                icon = "🧪",
                label = stringResource(Res.string.btn_elements),
                accentColor = AlchemyPalette.ElixirGreen,
                isHighlighted = true,
                modifier = Modifier.weight(1.25f),
                onClick = { gameState.showElementMenuModal = true }
            )
            HeaderActionButton(
                icon = "🔮",
                label = stringResource(Res.string.btn_hint),
                accentColor = AlchemyPalette.BrassBright,
                modifier = Modifier.weight(1f),
                onClick = { gameState.requestHint() }
            )
            HeaderActionButton(
                icon = "📖",
                label = stringResource(Res.string.btn_grimoire),
                accentColor = AlchemyPalette.BrassGold,
                modifier = Modifier.weight(1.15f),
                onClick = { gameState.showGrimoireModal = true }
            )
            HeaderActionButton(
                icon = "🧹",
                label = stringResource(Res.string.btn_clear),
                accentColor = AlchemyPalette.ParchmentMid,
                modifier = Modifier.weight(1f),
                onClick = { gameState.clearBoard() }
            )
            HeaderActionButton(
                icon = "🍻",
                label = "",
                accentColor = AlchemyPalette.BrassBright,
                onClick = { gameState.showTipJarModal = true }
            )
            HeaderActionButton(
                icon = "↺",
                label = "",
                accentColor = AlchemyPalette.RegretCrimson,
                onClick = { gameState.showResetConfirmModal = true }
            )
        }
    }
}

@Composable
private fun HeaderActionButton(
    icon: String,
    label: String,
    accentColor: Color,
    isHighlighted: Boolean = false,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Row(
        modifier = modifier
            .clip(RoundedCornerShape(6.dp))
            .background(
                if (isHighlighted) accentColor.copy(alpha = 0.18f)
                else AlchemyPalette.ObsidianBg
            )
            .border(
                width = 1.dp,
                color = if (isHighlighted) accentColor else accentColor.copy(alpha = 0.55f),
                shape = RoundedCornerShape(6.dp)
            )
            .clickable { onClick() }
            .padding(horizontal = 6.dp, vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Center
    ) {
        Text(
            text = icon,
            fontSize = 11.sp,
            color = accentColor,
            maxLines = 1
        )
        if (label.isNotEmpty()) {
            Spacer(Modifier.width(3.dp))
            Text(
                text = label,
                color = AlchemyPalette.ParchmentLight,
                fontSize = 10.5.sp,
                fontFamily = FontFamily.Serif,
                fontWeight = FontWeight.SemiBold,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

@Composable
private fun AlchemyStatusTicker(gameState: AlcoholemyGameState) {
    val hintEvent = gameState.activeHintEvent
    val latestLog = gameState.recentLogs.firstOrNull()

    val bgColor = when {
        hintEvent != null -> Color(0xFF2D2210)
        latestLog?.isFirstDiscovery == true -> Color(0xFF1E3224)
        latestLog?.isSuccess == false -> Color(0xFF2A1818)
        else -> AlchemyPalette.PanelSurface
    }

    val borderColor = when {
        hintEvent != null -> AlchemyPalette.BrassBright
        latestLog?.isFirstDiscovery == true -> AlchemyPalette.ElixirGreen
        latestLog?.isSuccess == false -> AlchemyPalette.RegretCrimson.copy(alpha = 0.6f)
        else -> AlchemyPalette.BrassDark
    }

    val statusText = when {
        hintEvent != null -> hintEvent.resolveLocalizedText()
        latestLog != null -> latestLog.event.resolveLocalizedText()
        else -> stringResource(Res.string.log_welcome)
    }

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(6.dp))
            .background(bgColor)
            .border(1.dp, borderColor, RoundedCornerShape(6.dp))
            .padding(horizontal = 8.dp, vertical = 3.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = statusText,
            color = if (hintEvent != null) AlchemyPalette.BrassBright else AlchemyPalette.ParchmentLight,
            fontSize = 11.sp,
            fontFamily = FontFamily.Serif,
            fontStyle = if (latestLog?.isSuccess == false && hintEvent == null) FontStyle.Italic else FontStyle.Normal,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier.weight(1f)
        )

        if (hintEvent != null) {
            Text(
                text = "✕",
                color = AlchemyPalette.ParchmentMid,
                fontSize = 11.sp,
                modifier = Modifier
                    .clickable { gameState.dismissHint() }
                    .padding(start = 6.dp)
            )
        }
    }
}
