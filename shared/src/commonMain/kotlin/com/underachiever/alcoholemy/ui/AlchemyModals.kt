package com.underachiever.alcoholemy.ui

import alcoholemy.shared.generated.resources.Res
import alcoholemy.shared.generated.resources.btn_cancel
import alcoholemy.shared.generated.resources.btn_close
import alcoholemy.shared.generated.resources.btn_close_plain
import alcoholemy.shared.generated.resources.btn_place_on_table
import alcoholemy.shared.generated.resources.btn_reset_all
import alcoholemy.shared.generated.resources.dossier_active_short
import alcoholemy.shared.generated.resources.dossier_formulas_header
import alcoholemy.shared.generated.resources.dossier_starter_element
import alcoholemy.shared.generated.resources.dossier_terminal_short
import alcoholemy.shared.generated.resources.dossier_undiscovered_formula
import alcoholemy.shared.generated.resources.grimoire_ready_to_craft
import alcoholemy.shared.generated.resources.grimoire_starter_label
import alcoholemy.shared.generated.resources.grimoire_subtitle
import alcoholemy.shared.generated.resources.grimoire_title
import alcoholemy.shared.generated.resources.grimoire_undiscovered_item
import alcoholemy.shared.generated.resources.grimoire_unknown_name
import alcoholemy.shared.generated.resources.modal_accept_fate
import alcoholemy.shared.generated.resources.modal_active_status
import alcoholemy.shared.generated.resources.modal_continue_transmuting
import alcoholemy.shared.generated.resources.modal_new_consequence_title
import alcoholemy.shared.generated.resources.modal_new_discovery_title
import alcoholemy.shared.generated.resources.modal_terminal_status
import alcoholemy.shared.generated.resources.reset_modal_body
import alcoholemy.shared.generated.resources.reset_modal_title
import alcoholemy.shared.generated.resources.tip_btn_order
import alcoholemy.shared.generated.resources.tip_modal_subtitle
import alcoholemy.shared.generated.resources.tip_modal_title
import alcoholemy.shared.generated.resources.tip_thanks_banner
import alcoholemy.shared.generated.resources.tip_total_rounds
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.underachiever.alcoholemy.billing.TipDrinkTier
import com.underachiever.alcoholemy.billing.TipJarCatalog
import com.underachiever.alcoholemy.data.AlcoholemyCatalog
import com.underachiever.alcoholemy.model.AlchemyElement
import com.underachiever.alcoholemy.model.DiscoveryEvent
import com.underachiever.alcoholemy.model.ElementCategory
import com.underachiever.alcoholemy.state.AlcoholemyGameState
import org.jetbrains.compose.resources.stringResource

@Composable
fun DiscoveryPopupModal(
    discovery: DiscoveryEvent,
    onDismiss: () -> Unit
) {
    val element = discovery.element
    val isConsequence = element.category == ElementCategory.CONSEQUENCE
    val accentColor = if (isConsequence) AlchemyPalette.RegretCrimson else AlchemyPalette.BrassGold

    ModalScrim(onDismiss = onDismiss) {
        Column(
            modifier = Modifier
                .widthIn(max = 380.dp)
                .fillMaxWidth(0.92f)
                .shadow(20.dp, RoundedCornerShape(14.dp))
                .clip(RoundedCornerShape(14.dp))
                .background(AlchemyPalette.PanelSurface)
                .border(2.dp, accentColor, RoundedCornerShape(14.dp))
                .padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = if (isConsequence) {
                    stringResource(Res.string.modal_new_consequence_title)
                } else {
                    stringResource(Res.string.modal_new_discovery_title)
                },
                color = accentColor,
                fontSize = 12.sp,
                fontFamily = FontFamily.Serif,
                fontWeight = FontWeight.Bold,
                letterSpacing = 1.4.sp,
                textAlign = TextAlign.Center
            )

            Spacer(Modifier.height(12.dp))

            // Formula pill: Parent A + Parent B
            Row(
                modifier = Modifier
                    .clip(RoundedCornerShape(20.dp))
                    .background(AlchemyPalette.ObsidianBg)
                    .border(1.dp, AlchemyPalette.BrassDark, RoundedCornerShape(20.dp))
                    .padding(horizontal = 14.dp, vertical = 6.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Text(
                    text = "${discovery.parentA.icon} ${stringResource(discovery.parentA.nameRes)}",
                    color = AlchemyPalette.ParchmentMid,
                    fontSize = 12.sp,
                    fontFamily = FontFamily.Serif
                )
                Text(
                    text = "+",
                    color = AlchemyPalette.BrassGold,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "${discovery.parentB.icon} ${stringResource(discovery.parentB.nameRes)}",
                    color = AlchemyPalette.ParchmentMid,
                    fontSize = 12.sp,
                    fontFamily = FontFamily.Serif
                )
            }

            Spacer(Modifier.height(14.dp))

            // Big centerpiece emblem
            Box(
                modifier = Modifier
                    .size(86.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .background(element.category.badgeColor)
                    .border(2.dp, element.category.borderColor, RoundedCornerShape(16.dp)),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = element.icon,
                    fontSize = 46.sp
                )
            }

            Spacer(Modifier.height(10.dp))

            Text(
                text = stringResource(element.nameRes),
                color = AlchemyPalette.ParchmentLight,
                fontSize = 22.sp,
                fontFamily = FontFamily.Serif,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center
            )

            Spacer(Modifier.height(4.dp))

            // Category + ABV badge row
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "${element.category.rune} ${stringResource(element.category.displayNameRes)}",
                    color = element.category.borderColor,
                    fontSize = 12.sp,
                    fontFamily = FontFamily.Serif,
                    fontWeight = FontWeight.SemiBold
                )
                if (element.abvText.isNotEmpty()) {
                    Text(
                        text = "• ${element.abvText}",
                        color = AlchemyPalette.BrassBright,
                        fontSize = 11.sp,
                        fontFamily = FontFamily.Monospace
                    )
                }
            }

            Spacer(Modifier.height(12.dp))

            // Localized Flavor quote box
            val localizedFlavor = stringResource(element.flavorTextRes)
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(8.dp))
                    .background(AlchemyPalette.ObsidianBg.copy(alpha = 0.7f))
                    .border(1.dp, AlchemyPalette.BrassDark, RoundedCornerShape(8.dp))
                    .padding(12.dp)
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = "\"$localizedFlavor\"",
                        color = AlchemyPalette.ParchmentLight,
                        fontSize = 13.sp,
                        fontFamily = FontFamily.Serif,
                        fontStyle = FontStyle.Italic,
                        textAlign = TextAlign.Center
                    )
                }
            }

            Spacer(Modifier.height(14.dp))

            val isTerminal = AlcoholemyCatalog.isTerminal(element.id)
            Text(
                text = if (isTerminal) {
                    stringResource(Res.string.modal_terminal_status)
                } else {
                    stringResource(Res.string.modal_active_status)
                },
                color = if (isTerminal) AlchemyPalette.ParchmentDim else AlchemyPalette.ElixirGreen,
                fontSize = 11.sp,
                fontFamily = FontFamily.Serif,
                textAlign = TextAlign.Center
            )

            Spacer(Modifier.height(14.dp))

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(8.dp))
                    .background(accentColor)
                    .clickable { onDismiss() }
                    .padding(vertical = 10.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = if (isConsequence) {
                        stringResource(Res.string.modal_accept_fate)
                    } else {
                        stringResource(Res.string.modal_continue_transmuting)
                    },
                    color = AlchemyPalette.ObsidianBg,
                    fontSize = 13.sp,
                    fontFamily = FontFamily.Serif,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 1.sp
                )
            }
        }
    }
}

@Composable
fun ElementDossierModal(
    element: AlchemyElement,
    gameState: AlcoholemyGameState,
    onDismiss: () -> Unit
) {
    val isTerminal = AlcoholemyCatalog.isTerminal(element.id)
    val recipesForElement = AlcoholemyCatalog.getRecipesForResult(element.id)

    ModalScrim(onDismiss = onDismiss) {
        Column(
            modifier = Modifier
                .widthIn(max = 370.dp)
                .fillMaxWidth(0.9f)
                .clip(RoundedCornerShape(12.dp))
                .background(AlchemyPalette.PanelSurface)
                .border(1.5.dp, element.category.borderColor, RoundedCornerShape(12.dp))
                .padding(18.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(60.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(element.category.badgeColor)
                        .border(1.5.dp, element.category.borderColor, RoundedCornerShape(12.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    Text(text = element.icon, fontSize = 32.sp)
                }

                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = stringResource(element.nameRes),
                        color = AlchemyPalette.ParchmentLight,
                        fontSize = 19.sp,
                        fontFamily = FontFamily.Serif,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "${element.category.rune} ${stringResource(element.category.displayNameRes)}",
                        color = element.category.borderColor,
                        fontSize = 12.sp,
                        fontFamily = FontFamily.Serif
                    )
                    if (element.abvText.isNotEmpty()) {
                        Text(
                            text = element.abvText,
                            color = AlchemyPalette.BrassBright,
                            fontSize = 11.sp,
                            fontFamily = FontFamily.Monospace
                        )
                    }
                }
            }

            Spacer(Modifier.height(12.dp))

            Text(
                text = "\"${stringResource(element.flavorTextRes)}\"",
                color = AlchemyPalette.ParchmentMid,
                fontSize = 13.sp,
                fontFamily = FontFamily.Serif,
                fontStyle = FontStyle.Italic,
                textAlign = TextAlign.Center
            )

            Spacer(Modifier.height(12.dp))

            // Recipes that create this element
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(8.dp))
                    .background(AlchemyPalette.ObsidianBg)
                    .border(1.dp, AlchemyPalette.BrassDark, RoundedCornerShape(8.dp))
                    .padding(10.dp)
            ) {
                Column {
                    Text(
                        text = stringResource(Res.string.dossier_formulas_header),
                        color = AlchemyPalette.BrassGold,
                        fontSize = 10.sp,
                        fontFamily = FontFamily.Monospace,
                        letterSpacing = 1.sp
                    )
                    Spacer(Modifier.height(4.dp))
                    if (element.isStarter) {
                        Text(
                            text = stringResource(Res.string.dossier_starter_element),
                            color = AlchemyPalette.ParchmentMid,
                            fontSize = 12.sp,
                            fontFamily = FontFamily.Serif
                        )
                    } else {
                        for (recipe in recipesForElement) {
                            val unlocked = recipe.canonicalKey() in gameState.discoveredRecipes ||
                                (recipe.firstId in gameState.discoveredIds && recipe.secondId in gameState.discoveredIds)
                            val a = AlcoholemyCatalog.getElement(recipe.firstId)
                            val b = AlcoholemyCatalog.getElement(recipe.secondId)
                            if (a != null && b != null) {
                                Text(
                                    text = if (unlocked) {
                                        "• ${a.icon} ${stringResource(a.nameRes)} + ${b.icon} ${stringResource(b.nameRes)}"
                                    } else {
                                        stringResource(Res.string.dossier_undiscovered_formula)
                                    },
                                    color = if (unlocked) AlchemyPalette.ParchmentLight else AlchemyPalette.ParchmentDim,
                                    fontSize = 12.sp,
                                    fontFamily = FontFamily.Serif
                                )
                            }
                        }
                    }
                }
            }

            Spacer(Modifier.height(10.dp))

            Text(
                text = if (isTerminal) {
                    stringResource(Res.string.dossier_terminal_short)
                } else {
                    stringResource(Res.string.dossier_active_short)
                },
                color = if (isTerminal) AlchemyPalette.ParchmentDim else AlchemyPalette.ElixirGreen,
                fontSize = 11.sp,
                fontFamily = FontFamily.Serif
            )

            Spacer(Modifier.height(14.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .clip(RoundedCornerShape(8.dp))
                        .background(AlchemyPalette.PanelSurfaceLight)
                        .border(1.dp, AlchemyPalette.BrassMuted, RoundedCornerShape(8.dp))
                        .clickable { onDismiss() }
                        .padding(vertical = 9.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = stringResource(Res.string.btn_close_plain),
                        color = AlchemyPalette.ParchmentLight,
                        fontSize = 12.sp,
                        fontFamily = FontFamily.Serif
                    )
                }

                Box(
                    modifier = Modifier
                        .weight(1f)
                        .clip(RoundedCornerShape(8.dp))
                        .background(AlchemyPalette.BrassGold)
                        .clickable {
                            gameState.spawnOnBoard(element.id)
                            onDismiss()
                        }
                        .padding(vertical = 9.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = stringResource(Res.string.btn_place_on_table),
                        color = AlchemyPalette.ObsidianBg,
                        fontSize = 12.sp,
                        fontFamily = FontFamily.Serif,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}

@Composable
fun GrimoireEncyclopediaModal(
    gameState: AlcoholemyGameState,
    onDismiss: () -> Unit
) {
    ModalScrim(onDismiss = onDismiss) {
        Column(
            modifier = Modifier
                .widthIn(max = 520.dp)
                .fillMaxWidth(0.95f)
                .fillMaxHeight(0.86f)
                .clip(RoundedCornerShape(14.dp))
                .background(AlchemyPalette.PanelSurface)
                .border(2.dp, AlchemyPalette.BrassGold, RoundedCornerShape(14.dp))
                .padding(16.dp)
        ) {
            // Header
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = stringResource(Res.string.grimoire_title),
                        color = AlchemyPalette.BrassGold,
                        fontSize = 15.sp,
                        fontFamily = FontFamily.Serif,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = stringResource(
                            Res.string.grimoire_subtitle,
                            gameState.discoveredCount,
                            gameState.totalElementCount,
                            gameState.discoveredConsequencesCount,
                            gameState.totalConsequencesCount
                        ),
                        color = AlchemyPalette.ParchmentMid,
                        fontSize = 10.5.sp,
                        fontFamily = FontFamily.Monospace
                    )
                }

                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(6.dp))
                        .background(AlchemyPalette.ObsidianBg)
                        .border(1.dp, AlchemyPalette.BrassMuted, RoundedCornerShape(6.dp))
                        .clickable { onDismiss() }
                        .padding(horizontal = 10.dp, vertical = 5.dp)
                ) {
                    Text(
                        text = stringResource(Res.string.btn_close),
                        color = AlchemyPalette.ParchmentLight,
                        fontSize = 12.sp,
                        fontFamily = FontFamily.Serif
                    )
                }
            }

            Spacer(Modifier.height(10.dp))

            // Category sections list
            LazyColumn(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                for (category in ElementCategory.entries) {
                    val catElements = AlcoholemyCatalog.elements.filter { it.category == category }
                    val unlockedInCat = catElements.count { it.id in gameState.discoveredIds }

                    item(key = "header_${category.name}") {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(6.dp))
                                .background(category.badgeColor.copy(alpha = 0.65f))
                                .border(1.dp, category.borderColor.copy(alpha = 0.7f), RoundedCornerShape(6.dp))
                                .padding(horizontal = 10.dp, vertical = 6.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "${category.rune} ${stringResource(category.displayNameRes)}",
                                color = AlchemyPalette.ParchmentLight,
                                fontSize = 13.sp,
                                fontFamily = FontFamily.Serif,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = "$unlockedInCat / ${catElements.size}",
                                color = category.borderColor,
                                fontSize = 11.sp,
                                fontFamily = FontFamily.Monospace,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }

                    items(catElements, key = { "grimoire_${it.id}" }) { elem ->
                        val isUnlocked = elem.id in gameState.discoveredIds
                        val recipes = AlcoholemyCatalog.getRecipesForResult(elem.id)
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(7.dp))
                                .background(AlchemyPalette.ObsidianBg.copy(alpha = 0.65f))
                                .border(
                                    1.dp,
                                    if (isUnlocked) AlchemyPalette.BrassDark else Color(0xFF261F1A),
                                    RoundedCornerShape(7.dp)
                                )
                                .clickable(enabled = isUnlocked) {
                                    onDismiss()
                                    gameState.inspectedElement = elem
                                }
                                .padding(horizontal = 10.dp, vertical = 7.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = if (isUnlocked) elem.icon else "🔒",
                                fontSize = 22.sp,
                                modifier = Modifier.width(34.dp)
                            )
                            Column(modifier = Modifier.weight(1f)) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Text(
                                        text = if (isUnlocked) {
                                            stringResource(elem.nameRes)
                                        } else {
                                            stringResource(Res.string.grimoire_unknown_name)
                                        },
                                        color = if (isUnlocked) AlchemyPalette.ParchmentLight else AlchemyPalette.ParchmentDim,
                                        fontSize = 13.sp,
                                        fontFamily = FontFamily.Serif,
                                        fontWeight = FontWeight.Bold
                                    )
                                    if (isUnlocked && elem.abvText.isNotEmpty()) {
                                        Spacer(Modifier.width(6.dp))
                                        Text(
                                            text = "(${elem.abvText})",
                                            color = AlchemyPalette.BrassGold,
                                            fontSize = 10.sp,
                                            fontFamily = FontFamily.Monospace
                                        )
                                    }
                                }
                                if (isUnlocked) {
                                    val firstRecipe = recipes.firstOrNull()
                                    val formulaStr = if (elem.isStarter) {
                                        stringResource(Res.string.grimoire_starter_label)
                                    } else if (firstRecipe != null) {
                                        val a = AlcoholemyCatalog.getElement(firstRecipe.firstId)
                                        val b = AlcoholemyCatalog.getElement(firstRecipe.secondId)
                                        val aName = a?.let { stringResource(it.nameRes) } ?: ""
                                        val bName = b?.let { stringResource(it.nameRes) } ?: ""
                                        "${a?.icon ?: ""} $aName + ${b?.icon ?: ""} $bName"
                                    } else ""
                                    Text(
                                        text = "$formulaStr — ${stringResource(elem.flavorTextRes)}",
                                        color = AlchemyPalette.ParchmentMid,
                                        fontSize = 11.sp,
                                        fontFamily = FontFamily.Serif,
                                        maxLines = 2
                                    )
                                } else {
                                    val craftableRecipe = recipes.firstOrNull {
                                        it.firstId in gameState.discoveredIds && it.secondId in gameState.discoveredIds
                                    }
                                    if (craftableRecipe != null) {
                                        val a = AlcoholemyCatalog.getElement(craftableRecipe.firstId)
                                        val aName = a?.let { stringResource(it.nameRes) } ?: ""
                                        Text(
                                            text = stringResource(
                                                Res.string.grimoire_ready_to_craft,
                                                a?.icon ?: "",
                                                aName
                                            ),
                                            color = AlchemyPalette.BrassBright,
                                            fontSize = 11.sp,
                                            fontFamily = FontFamily.Serif,
                                            fontStyle = FontStyle.Italic
                                        )
                                    } else {
                                        Text(
                                            text = stringResource(
                                                Res.string.grimoire_undiscovered_item,
                                                stringResource(category.shortNameRes).lowercase(),
                                                recipes.size
                                            ),
                                            color = AlchemyPalette.ParchmentDim,
                                            fontSize = 11.sp,
                                            fontFamily = FontFamily.Serif,
                                            fontStyle = FontStyle.Italic
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun ResetConfirmModal(
    onConfirmReset: () -> Unit,
    onDismiss: () -> Unit
) {
    ModalScrim(onDismiss = onDismiss) {
        Column(
            modifier = Modifier
                .widthIn(max = 340.dp)
                .fillMaxWidth(0.88f)
                .clip(RoundedCornerShape(12.dp))
                .background(AlchemyPalette.PanelSurface)
                .border(1.5.dp, AlchemyPalette.RegretCrimson, RoundedCornerShape(12.dp))
                .padding(18.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = stringResource(Res.string.reset_modal_title),
                color = AlchemyPalette.RegretCrimson,
                fontSize = 14.sp,
                fontFamily = FontFamily.Serif,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center
            )
            Spacer(Modifier.height(8.dp))
            Text(
                text = stringResource(Res.string.reset_modal_body),
                color = AlchemyPalette.ParchmentMid,
                fontSize = 12.sp,
                fontFamily = FontFamily.Serif,
                textAlign = TextAlign.Center
            )
            Spacer(Modifier.height(16.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .clip(RoundedCornerShape(8.dp))
                        .background(AlchemyPalette.PanelSurfaceLight)
                        .border(1.dp, AlchemyPalette.BrassMuted, RoundedCornerShape(8.dp))
                        .clickable { onDismiss() }
                        .padding(vertical = 9.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = stringResource(Res.string.btn_cancel),
                        color = AlchemyPalette.ParchmentLight,
                        fontSize = 12.sp,
                        fontFamily = FontFamily.Serif
                    )
                }
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .clip(RoundedCornerShape(8.dp))
                        .background(AlchemyPalette.RegretCrimson)
                        .clickable { onConfirmReset() }
                        .padding(vertical = 9.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = stringResource(Res.string.btn_reset_all),
                        color = Color.White,
                        fontSize = 12.sp,
                        fontFamily = FontFamily.Serif,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}

@Composable
fun BuyMeADrinkModal(
    gameState: AlcoholemyGameState,
    onDismiss: () -> Unit
) {
    val latestTipped = gameState.latestTippedTier

    ModalScrim(onDismiss = onDismiss) {
        Column(
            modifier = Modifier
                .widthIn(max = 480.dp)
                .fillMaxWidth(0.94f)
                .fillMaxHeight(0.86f)
                .shadow(20.dp, RoundedCornerShape(14.dp))
                .clip(RoundedCornerShape(14.dp))
                .background(AlchemyPalette.PanelSurface)
                .border(2.dp, AlchemyPalette.BrassGold, RoundedCornerShape(14.dp))
                .padding(16.dp)
        ) {
            // Header Row
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = stringResource(Res.string.tip_modal_title),
                        color = AlchemyPalette.BrassGold,
                        fontSize = 15.sp,
                        fontFamily = FontFamily.Serif,
                        fontWeight = FontWeight.Bold
                    )
                    if (gameState.totalDrinksTippedCount > 0) {
                        Text(
                            text = stringResource(
                                Res.string.tip_total_rounds,
                                gameState.totalDrinksTippedCount
                            ),
                            color = AlchemyPalette.ElixirGreen,
                            fontSize = 11.sp,
                            fontFamily = FontFamily.Monospace,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }

                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(6.dp))
                        .background(AlchemyPalette.ObsidianBg)
                        .border(1.dp, AlchemyPalette.BrassMuted, RoundedCornerShape(6.dp))
                        .clickable { onDismiss() }
                        .padding(horizontal = 10.dp, vertical = 5.dp)
                ) {
                    Text(
                        text = stringResource(Res.string.btn_close),
                        color = AlchemyPalette.ParchmentLight,
                        fontSize = 12.sp,
                        fontFamily = FontFamily.Serif
                    )
                }
            }

            Spacer(Modifier.height(6.dp))

            Text(
                text = stringResource(Res.string.tip_modal_subtitle),
                color = AlchemyPalette.ParchmentMid,
                fontSize = 12.sp,
                fontFamily = FontFamily.Serif,
                fontStyle = FontStyle.Italic
            )

            // Thank-you toast banner when a drink is ordered
            if (latestTipped != null) {
                Spacer(Modifier.height(8.dp))
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(8.dp))
                        .background(Color(0xFF1B3324))
                        .border(1.dp, AlchemyPalette.ElixirGreen, RoundedCornerShape(8.dp))
                        .padding(horizontal = 10.dp, vertical = 8.dp)
                ) {
                    Text(
                        text = stringResource(
                            Res.string.tip_thanks_banner,
                            "${latestTipped.icon} ${stringResource(latestTipped.nameRes)}",
                            latestTipped.priceDisplay
                        ),
                        color = AlchemyPalette.ParchmentLight,
                        fontSize = 12.sp,
                        fontFamily = FontFamily.Serif,
                        fontWeight = FontWeight.SemiBold,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }

            Spacer(Modifier.height(10.dp))

            // 2006 Drink Tip Menu Cards ($1, $2, $3, $4, $5, $10)
            LazyColumn(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(TipJarCatalog.tiers, key = { it.id }) { tier ->
                    TipDrinkCard(
                        tier = tier,
                        onOrder = { gameState.buyDrinkTip(tier) }
                    )
                }
            }
        }
    }
}

@Composable
private fun TipDrinkCard(
    tier: TipDrinkTier,
    onOrder: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(10.dp))
            .background(AlchemyPalette.ObsidianBg.copy(alpha = 0.78f))
            .border(1.2.dp, tier.accentColor.copy(alpha = 0.75f), RoundedCornerShape(10.dp))
            .clickable { onOrder() }
            .padding(10.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        // Drink Icon Badge
        Box(
            modifier = Modifier
                .size(48.dp)
                .clip(RoundedCornerShape(10.dp))
                .background(tier.accentColor.copy(alpha = 0.2f))
                .border(1.dp, tier.accentColor, RoundedCornerShape(10.dp)),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = tier.icon,
                fontSize = 24.sp
            )
        }

        // 2006 Drink Name & Lore
        Column(modifier = Modifier.weight(1f)) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Text(
                    text = stringResource(tier.nameRes),
                    color = AlchemyPalette.ParchmentLight,
                    fontSize = 13.5.sp,
                    fontFamily = FontFamily.Serif,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "• ${tier.priceDisplay}",
                    color = AlchemyPalette.BrassBright,
                    fontSize = 12.sp,
                    fontFamily = FontFamily.Monospace,
                    fontWeight = FontWeight.Bold
                )
            }
            Spacer(Modifier.height(2.dp))
            Text(
                text = stringResource(tier.descriptionRes),
                color = AlchemyPalette.ParchmentMid,
                fontSize = 11.sp,
                lineHeight = 13.5.sp,
                fontFamily = FontFamily.Serif
            )
        }

        // Order Tip Button
        Box(
            modifier = Modifier
                .clip(RoundedCornerShape(7.dp))
                .background(AlchemyPalette.BrassGold)
                .clickable { onOrder() }
                .padding(horizontal = 10.dp, vertical = 7.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = stringResource(Res.string.tip_btn_order, tier.priceDisplay),
                color = AlchemyPalette.ObsidianBg,
                fontSize = 11.5.sp,
                fontFamily = FontFamily.Serif,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
private fun ModalScrim(
    onDismiss: () -> Unit,
    content: @Composable () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black.copy(alpha = 0.74f))
            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = null,
                onClick = onDismiss
            ),
        contentAlignment = Alignment.Center
    ) {
        Box(
            modifier = Modifier.clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = null,
                onClick = {}
            )
        ) {
            content()
        }
    }
}
