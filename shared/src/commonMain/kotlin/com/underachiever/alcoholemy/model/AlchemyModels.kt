package com.underachiever.alcoholemy.model

import alcoholemy.shared.generated.resources.Res
import alcoholemy.shared.generated.resources.cat_action_full
import alcoholemy.shared.generated.resources.cat_action_short
import alcoholemy.shared.generated.resources.cat_cocktail_full
import alcoholemy.shared.generated.resources.cat_cocktail_short
import alcoholemy.shared.generated.resources.cat_consequence_full
import alcoholemy.shared.generated.resources.cat_consequence_short
import alcoholemy.shared.generated.resources.cat_fermented_full
import alcoholemy.shared.generated.resources.cat_fermented_short
import alcoholemy.shared.generated.resources.cat_ingredient_full
import alcoholemy.shared.generated.resources.cat_ingredient_short
import alcoholemy.shared.generated.resources.cat_scenario_full
import alcoholemy.shared.generated.resources.cat_scenario_short
import alcoholemy.shared.generated.resources.cat_spirit_full
import alcoholemy.shared.generated.resources.cat_spirit_short
import androidx.compose.ui.graphics.Color
import org.jetbrains.compose.resources.StringResource

enum class ElementCategory(
    val displayName: String,
    val shortName: String,
    val displayNameRes: StringResource,
    val shortNameRes: StringResource,
    val rune: String,
    val badgeColor: Color,
    val borderColor: Color
) {
    INGREDIENT(
        displayName = "Ingredients & Mixers",
        shortName = "Base",
        displayNameRes = Res.string.cat_ingredient_full,
        shortNameRes = Res.string.cat_ingredient_short,
        rune = "🜃",
        badgeColor = Color(0xFF2D4A3E),
        borderColor = Color(0xFF66A182)
    ),
    FERMENTED(
        displayName = "Brews & Wines",
        shortName = "Brews",
        displayNameRes = Res.string.cat_fermented_full,
        shortNameRes = Res.string.cat_fermented_short,
        rune = "🜄",
        badgeColor = Color(0xFF5C4218),
        borderColor = Color(0xFFD4A037)
    ),
    SPIRIT(
        displayName = "Distilled Spirits",
        shortName = "Spirits",
        displayNameRes = Res.string.cat_spirit_full,
        shortNameRes = Res.string.cat_spirit_short,
        rune = "🜂",
        badgeColor = Color(0xFF5A251B),
        borderColor = Color(0xFFD86C4F)
    ),
    COCKTAIL(
        displayName = "Cocktails & Shots",
        shortName = "Cocktails",
        displayNameRes = Res.string.cat_cocktail_full,
        shortNameRes = Res.string.cat_cocktail_short,
        rune = "🜁",
        badgeColor = Color(0xFF3D2554),
        borderColor = Color(0xFFB37EE8)
    ),
    ACTION(
        displayName = "Impulsive Actions",
        shortName = "Actions",
        displayNameRes = Res.string.cat_action_full,
        shortNameRes = Res.string.cat_action_short,
        rune = "⚡",
        badgeColor = Color(0xFF1F3B5C),
        borderColor = Color(0xFF5CA0E6)
    ),
    SCENARIO(
        displayName = "Vibes & Scenarios",
        shortName = "Scenarios",
        displayNameRes = Res.string.cat_scenario_full,
        shortNameRes = Res.string.cat_scenario_short,
        rune = "🏛",
        badgeColor = Color(0xFF4A3525),
        borderColor = Color(0xFFC2956B)
    ),
    CONSEQUENCE(
        displayName = "Consequences & Regrets",
        shortName = "Regrets",
        displayNameRes = Res.string.cat_consequence_full,
        shortNameRes = Res.string.cat_consequence_short,
        rune = "💀",
        badgeColor = Color(0xFF5E1620),
        borderColor = Color(0xFFFF4D6D)
    )
}

data class AlchemyElement(
    val id: String,
    val name: String,
    val nameRes: StringResource,
    val icon: String,
    val category: ElementCategory,
    val flavorText: String,
    val flavorTextRes: StringResource,
    val abvText: String = "",
    val isStarter: Boolean = false
)

data class Recipe(
    val firstId: String,
    val secondId: String,
    val resultId: String,
    val discoveryNote: String = ""
) {
    fun matches(a: String, b: String): Boolean =
        (firstId == a && secondId == b) || (firstId == b && secondId == a)

    fun canonicalKey(): Pair<String, String> =
        if (firstId <= secondId) firstId to secondId else secondId to firstId
}

data class BoardInstance(
    val instanceId: Long,
    val elementId: String,
    val x: Float,
    val y: Float,
    val createdAtTick: Long = 0L
)

data class DiscoveryEvent(
    val element: AlchemyElement,
    val parentA: AlchemyElement,
    val parentB: AlchemyElement,
    val isFirstTime: Boolean,
    val customNote: String
)

data class CombinationEffect(
    val id: Long,
    val x: Float,
    val y: Float,
    val isSuccess: Boolean,
    val isNewDiscovery: Boolean,
    val resultElement: AlchemyElement? = null
)
