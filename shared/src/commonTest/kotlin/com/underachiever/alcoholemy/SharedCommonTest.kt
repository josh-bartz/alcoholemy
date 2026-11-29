package com.underachiever.alcoholemy

import com.underachiever.alcoholemy.billing.TipJarCatalog
import com.underachiever.alcoholemy.data.AlcoholemyCatalog
import com.underachiever.alcoholemy.db.AlcoholemySqliteDatabase
import com.underachiever.alcoholemy.model.ElementCategory
import com.underachiever.alcoholemy.state.AlcoholemyGameState
import com.underachiever.alcoholemy.ui.computeCrucibleTopBarPlacement
import com.underachiever.alcoholemy.ui.computeCrucibleTopBarSizing
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNotNull
import kotlin.test.assertNull
import kotlin.test.assertTrue

class SharedCommonTest {

    @Test
    fun allRecipeElementIdsExistInCatalog() {
        val knownIds = AlcoholemyCatalog.elementById.keys
        for (recipe in AlcoholemyCatalog.recipes) {
            assertTrue(
                recipe.firstId in knownIds,
                "Unknown firstId '${recipe.firstId}' in recipe $recipe"
            )
            assertTrue(
                recipe.secondId in knownIds,
                "Unknown secondId '${recipe.secondId}' in recipe $recipe"
            )
            assertTrue(
                recipe.resultId in knownIds,
                "Unknown resultId '${recipe.resultId}' in recipe $recipe"
            )
        }
    }

    @Test
    fun noDuplicateRecipePairsExist() {
        val seen = mutableSetOf<Pair<String, String>>()
        for (recipe in AlcoholemyCatalog.recipes) {
            val key = recipe.canonicalKey()
            assertTrue(
                seen.add(key),
                "Duplicate recipe pair detected for $key"
            )
        }
    }

    @Test
    fun everyElementIsReachableFromStarters() {
        val discovered = AlcoholemyCatalog.getStarterIds().toMutableSet()
        var addedAny = true
        while (addedAny) {
            addedAny = false
            for (recipe in AlcoholemyCatalog.recipes) {
                if (recipe.firstId in discovered &&
                    recipe.secondId in discovered &&
                    recipe.resultId !in discovered
                ) {
                    discovered.add(recipe.resultId)
                    addedAny = true
                }
            }
        }

        val unreachable = AlcoholemyCatalog.elements.map { it.id }.filter { it !in discovered }
        assertTrue(
            unreachable.isEmpty(),
            "All elements must be reachable from starters, but unreachable: $unreachable"
        )
    }

    @Test
    fun irishCarBombWhileDancingProducesBeingSingle() {
        val state = AlcoholemyGameState()

        // Brew beer -> stout, spirit -> whiskey -> irish cream -> irish car bomb
        assertEquals("beer", state.combineByIds("grain", "yeast")?.id)
        assertEquals("roasted_grain", state.combineByIds("grain", "fire")?.id)
        assertEquals("stout", state.combineByIds("beer", "roasted_grain")?.id)

        assertEquals("alcohol", state.combineByIds("beer", "fire")?.id)
        assertEquals("oak_barrel", state.combineByIds("herb", "time")?.id)
        assertEquals("whiskey", state.combineByIds("alcohol", "oak_barrel")?.id)
        assertEquals("cream", state.combineByIds("water", "sugar")?.id)
        assertEquals("irish_cream", state.combineByIds("whiskey", "cream")?.id)

        val carBomb = state.combineByIds("stout", "irish_cream")
        assertNotNull(carBomb)
        assertEquals("irish_car_bomb", carBomb.id)
        assertEquals(ElementCategory.COCKTAIL, carBomb.category)

        val dancing = state.combineByIds("music", "alcohol")
        assertNotNull(dancing)
        assertEquals("dancing", dancing.id)
        assertEquals(ElementCategory.ACTION, dancing.category)

        val consequence = state.combineByIds("irish_car_bomb", "dancing")
        assertNotNull(consequence)
        assertEquals("being_single", consequence.id)
        assertEquals("Being Single", consequence.name)
        assertEquals(ElementCategory.CONSEQUENCE, consequence.category)
        assertTrue(state.discoveredConsequencesCount >= 1)
    }

    @Test
    fun buyMeADrink2006TiersAreConfiguredAndFunctional() {
        val amounts = TipJarCatalog.tiers.map { it.amountDollars }
        assertEquals(listOf(1, 2, 3, 4, 5, 10), amounts)

        val state = AlcoholemyGameState()
        assertEquals(0, state.totalDrinksTippedCount)

        val jagerbombTier = TipJarCatalog.tiers.first { it.amountDollars == 4 }
        state.buyDrinkTip(jagerbombTier)
        assertEquals(1, state.totalDrinksTippedCount)
        assertEquals(jagerbombTier, state.latestTippedTier)
    }

    @Test
    fun catalogFollowsAppStoreContentGuidelines() {
        val bannedIcons = setOf("🤢", "🤮", "🤕")
        val bannedPhrases = listOf("chug in", "drink if you", "take a shot", "paint stripper")

        for (element in AlcoholemyCatalog.elements) {
            assertTrue(
                element.icon !in bannedIcons,
                "Element '${element.id}' uses graphic icon '${element.icon}' (Guideline 1.1)"
            )
            val lowerFlavor = element.flavorText.lowercase()
            for (phrase in bannedPhrases) {
                assertTrue(
                    !lowerFlavor.contains(phrase),
                    "Element '${element.id}' flavorText contains prohibited phrase '$phrase' (Guideline 1.4.3)"
                )
            }
        }
    }

    @Test
    fun multiAddCounterIncrementDecrementAndRemoveAllWork() {
        val state = AlcoholemyGameState()
        state.clearBoard()
        state.keepElementMenuOpen = true

        assertEquals(0, state.getMultiAddCount("water"))
        assertEquals(0, state.boardInstances.size)

        // Tap 3 times -> counter increases to 3
        state.addFromElementMenu("water")
        state.addFromElementMenu("water")
        state.addFromElementMenu("water")
        assertEquals(3, state.getMultiAddCount("water"))
        assertEquals(3, state.boardInstances.count { it.elementId == "water" })

        // Minus subtracts 1 -> counter becomes 2
        state.decrementMultiAdd("water")
        assertEquals(2, state.getMultiAddCount("water"))
        assertEquals(2, state.boardInstances.count { it.elementId == "water" })

        // Delete removes all -> counter becomes 0
        state.removeAllMultiAdd("water")
        assertEquals(0, state.getMultiAddCount("water"))
        assertEquals(0, state.boardInstances.count { it.elementId == "water" })
    }

    @Test
    fun sqlitePersistenceAndIrreversibleWipeWork() {
        val db = AlcoholemySqliteDatabase(":memory:")
        try {
            val state1 = AlcoholemyGameState(db)
            assertEquals("beer", state1.combineByIds("grain", "yeast")?.id)
            assertEquals("ice", state1.combineByIds("water", "time")?.id)
            assertTrue("beer" in state1.discoveredIds)
            assertTrue("ice" in state1.discoveredIds)

            // Re-loading from the same SQLite database restores progress and board instances
            val state2 = AlcoholemyGameState(db)
            assertTrue("beer" in state2.discoveredIds)
            assertTrue("ice" in state2.discoveredIds)
            assertEquals(2, state2.discoveredRecipes.size)
            assertTrue(state2.boardInstances.any { it.elementId == "beer" })
            assertTrue(state2.boardInstances.any { it.elementId == "ice" })

            // Starting over irreversibly wipes the SQLite database back to starters
            state2.resetProgress()
            assertFalse("beer" in state2.discoveredIds)
            assertFalse("ice" in state2.discoveredIds)
            assertEquals(0, state2.discoveredRecipes.size)

            val savedAfterWipe = db.loadState()
            assertNotNull(savedAfterWipe)
            assertFalse("beer" in savedAfterWipe.discoveredIds)
            assertFalse("ice" in savedAfterWipe.discoveredIds)
            assertTrue(savedAfterWipe.discoveredRecipes.isEmpty())
            assertEquals(AlcoholemyCatalog.getStarterIds(), savedAfterWipe.discoveredIds)
        } finally {
            db.close()
        }
    }

    @Test
    fun draggableHintDialogStateWorks() {
        val db = AlcoholemySqliteDatabase(":memory:")
        try {
            val state = AlcoholemyGameState(db)
            assertNull(state.activeHintEvent)
            assertEquals(0f, state.hintDialogOffsetX)
            assertEquals(0f, state.hintDialogOffsetY)

            state.requestHint()
            assertNotNull(state.activeHintEvent)

            // Drag the hint dialog freely
            state.moveHintDialogBy(45f, -30f)
            assertEquals(45f, state.hintDialogOffsetX)
            assertEquals(-30f, state.hintDialogOffsetY)

            // Close button removes the hint dialog
            state.dismissHint()
            assertNull(state.activeHintEvent)
        } finally {
            db.close()
        }
    }

    @Test
    fun buyMeADrinkButtonNeverCoversWorkAreaHintText() {
        // 1. Standard phone width: hint text wraps to the left of the "Buy Me a Drink" button
        val phoneWidthPx = 360
        val buttonWidthPx = 132
        val buttonHeightPx = 26
        val gapPx = 8
        val minHintWidthPx = 120

        val phoneSizing = computeCrucibleTopBarSizing(
            availableWidthPx = phoneWidthPx,
            buttonWidthPx = buttonWidthPx,
            horizontalGapPx = gapPx,
            minSideBySideHintWidthPx = minHintWidthPx
        )
        assertFalse(phoneSizing.isStacked)
        assertEquals(220, phoneSizing.hintMaxWidthPx)

        val phonePlacement = computeCrucibleTopBarPlacement(
            availableWidthPx = phoneWidthPx,
            sizing = phoneSizing,
            hintWidthPx = phoneSizing.hintMaxWidthPx,
            hintHeightPx = 24,
            buttonWidthPx = buttonWidthPx,
            buttonHeightPx = buttonHeightPx,
            horizontalGapPx = gapPx,
            buttonTopInsetPx = 2,
            stackedVerticalGapPx = 6
        )
        assertFalse(
            phonePlacement.hasOverlap(),
            "Buy Me a Drink button must not overlap work-area hint text on phone screens"
        )
        assertTrue(phonePlacement.hintX + phonePlacement.hintWidthPx + gapPx <= phonePlacement.buttonX)
        assertEquals(phoneWidthPx - buttonWidthPx, phonePlacement.buttonX)

        // 2. Narrow split-screen / large font scale: button stacks cleanly below hint text
        val narrowWidthPx = 220
        val narrowSizing = computeCrucibleTopBarSizing(
            availableWidthPx = narrowWidthPx,
            buttonWidthPx = buttonWidthPx,
            horizontalGapPx = gapPx,
            minSideBySideHintWidthPx = minHintWidthPx
        )
        assertTrue(narrowSizing.isStacked)
        assertEquals(narrowWidthPx, narrowSizing.hintMaxWidthPx)

        val narrowPlacement = computeCrucibleTopBarPlacement(
            availableWidthPx = narrowWidthPx,
            sizing = narrowSizing,
            hintWidthPx = narrowWidthPx,
            hintHeightPx = 36,
            buttonWidthPx = buttonWidthPx,
            buttonHeightPx = buttonHeightPx,
            horizontalGapPx = gapPx,
            buttonTopInsetPx = 2,
            stackedVerticalGapPx = 6
        )
        assertFalse(
            narrowPlacement.hasOverlap(),
            "Buy Me a Drink button must stack cleanly below work-area hint text on narrow screens"
        )
        assertTrue(narrowPlacement.hintY + narrowPlacement.hintHeightPx + 6 <= narrowPlacement.buttonY)
    }
}
