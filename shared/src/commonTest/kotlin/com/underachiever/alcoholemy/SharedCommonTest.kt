package com.underachiever.alcoholemy

import com.underachiever.alcoholemy.billing.TipJarCatalog
import com.underachiever.alcoholemy.data.AlcoholemyCatalog
import com.underachiever.alcoholemy.db.AlcoholemySqliteDatabase
import com.underachiever.alcoholemy.model.ElementCategory
import com.underachiever.alcoholemy.state.AlcoholemyGameState
import com.underachiever.alcoholemy.ui.BOARD_TILE_HEIGHT_DP
import com.underachiever.alcoholemy.ui.BOARD_TILE_WIDTH_DP
import com.underachiever.alcoholemy.ui.MIN_TOUCH_TARGET_DP
import com.underachiever.alcoholemy.ui.TOME_CONTROL_GAP_DP
import com.underachiever.alcoholemy.ui.TOME_MIN_TOUCH_TARGET_DP
import com.underachiever.alcoholemy.ui.TOME_TILE_HEIGHT_DP
import com.underachiever.alcoholemy.ui.TOME_TILE_MIN_WIDTH_DP
import com.underachiever.alcoholemy.ui.computeBoardTileTouchBounds
import com.underachiever.alcoholemy.ui.computeCrucibleTopBarPlacement
import com.underachiever.alcoholemy.ui.computeCrucibleTopBarSizing
import com.underachiever.alcoholemy.ui.computeTomeMultiAddTouchBounds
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
    fun impulseShoppingPlusTimeProducesBeingTakenToCollections() {
        val db = AlcoholemySqliteDatabase(":memory:")
        try {
            val state = AlcoholemyGameState(db)

            val impulseShopping = state.combineByIds("phone", "sugar")
            assertNotNull(impulseShopping)
            assertEquals("online_shopping", impulseShopping.id)
            assertEquals("Impulse Shopping", impulseShopping.name)
            assertEquals(ElementCategory.ACTION, impulseShopping.category)

            // Order-independent recipe lookup
            assertEquals(
                "being_taken_to_collections",
                AlcoholemyCatalog.findRecipe("online_shopping", "time")?.resultId
            )
            assertEquals(
                "being_taken_to_collections",
                AlcoholemyCatalog.findRecipe("time", "online_shopping")?.resultId
            )

            val collections = state.combineByIds("online_shopping", "time")
            assertNotNull(collections)
            assertEquals("being_taken_to_collections", collections.id)
            assertEquals("Being Taken to Collections", collections.name)
            assertEquals("💸", collections.icon)
            assertEquals(ElementCategory.CONSEQUENCE, collections.category)
            assertTrue(AlcoholemyCatalog.isTerminal("being_taken_to_collections"))
            assertTrue("being_taken_to_collections" in state.discoveredIds)
            assertTrue(state.discoveredConsequencesCount >= 1)

            // Verify SQLite persistence restores the new consequence and recipe
            val reloadedState = AlcoholemyGameState(db)
            assertTrue("being_taken_to_collections" in reloadedState.discoveredIds)
            assertTrue(("online_shopping" to "time") in reloadedState.discoveredRecipes)
        } finally {
            db.close()
        }
    }

    @Test
    fun phonePlusWaterProducesWhiskey() {
        val db = AlcoholemySqliteDatabase(":memory:")
        try {
            val state = AlcoholemyGameState(db)

            assertTrue("phone" in state.discoveredIds)
            assertTrue("water" in state.discoveredIds)
            assertFalse("whiskey" in state.discoveredIds)

            // Order-independent recipe lookup
            assertEquals(
                "whiskey",
                AlcoholemyCatalog.findRecipe("phone", "water")?.resultId
            )
            assertEquals(
                "whiskey",
                AlcoholemyCatalog.findRecipe("water", "phone")?.resultId
            )
            assertTrue(
                AlcoholemyCatalog.getRecipesForResult("whiskey").any { it.matches("phone", "water") }
            )

            val whiskey = state.combineByIds("phone", "water")
            assertNotNull(whiskey)
            assertEquals("whiskey", whiskey.id)
            assertEquals("Whiskey", whiskey.name)
            assertEquals("🥃", whiskey.icon)
            assertEquals(ElementCategory.SPIRIT, whiskey.category)
            assertFalse(AlcoholemyCatalog.isTerminal("whiskey"))
            assertTrue("whiskey" in state.discoveredIds)
            assertTrue(("phone" to "water") in state.discoveredRecipes)

            // Reverse ingredient order also crafts Whiskey
            val reverseWhiskey = state.combineByIds("water", "phone")
            assertNotNull(reverseWhiskey)
            assertEquals("whiskey", reverseWhiskey.id)

            // Verify SQLite persistence restores the unlocked spirit and recipe
            val reloadedState = AlcoholemyGameState(db)
            assertTrue("whiskey" in reloadedState.discoveredIds)
            assertTrue(("phone" to "water") in reloadedState.discoveredRecipes)
        } finally {
            db.close()
        }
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

    @Test
    fun removeAndMultiAddDeleteTouchTargetsAre48x48InsideEnlargedElementTiles() {
        assertEquals(48, TOME_MIN_TOUCH_TARGET_DP)
        assertEquals(48, MIN_TOUCH_TARGET_DP)
        assertTrue(TOME_TILE_MIN_WIDTH_DP >= 140)
        assertTrue(TOME_TILE_HEIGHT_DP >= 132)
        assertTrue(BOARD_TILE_WIDTH_DP >= 108)
        assertTrue(BOARD_TILE_HEIGHT_DP >= 116)

        // Verify Multi-Add TomeElementCard at minimum width (140dp) and standard phone 2-col width (155dp)
        // across 1x and 3x densities
        for (density in listOf(1, 3)) {
            val minTargetPx = 48 * density
            val gapPx = TOME_CONTROL_GAP_DP * density
            val leftMetaRightPx = 38 * density // 8dp start + rune/2-digit counter pill (~30dp)
            val leftMetaBottomPx = 40 * density

            for (tileWidthDp in listOf(TOME_TILE_MIN_WIDTH_DP, 155, 172)) {
                val bounds = computeTomeMultiAddTouchBounds(
                    tileWidthPx = tileWidthDp * density,
                    tileHeightPx = TOME_TILE_HEIGHT_DP * density,
                    touchTargetPx = TOME_MIN_TOUCH_TARGET_DP * density,
                    buttonGapPx = gapPx,
                    leftMetaRightPx = leftMetaRightPx,
                    leftMetaBottomPx = leftMetaBottomPx
                )
                assertTrue(
                    bounds.hasValidTouchTargets(minTargetPx),
                    "Multi-add remove item and delete items touch targets must each be at least 48x48dp"
                )
                assertFalse(
                    bounds.hasOverlap(),
                    "Multi-add 48x48dp touch targets must not overlap each other, counter pill, or tile content (width=${tileWidthDp}dp)"
                )
            }

            // Verify BoardElementTile 48x48dp quick-remove touch target inside enlarged board tile
            val boardBounds = computeBoardTileTouchBounds(
                tileWidthPx = BOARD_TILE_WIDTH_DP * density,
                tileHeightPx = BOARD_TILE_HEIGHT_DP * density,
                removeTouchTargetPx = MIN_TOUCH_TARGET_DP * density,
                runeRightPx = 24 * density
            )
            assertTrue(
                boardBounds.hasValidRemoveTouchTarget(minTargetPx),
                "Selected board tile remove-item touch target must be at least 48x48dp"
            )
            assertFalse(
                boardBounds.hasOverlap(),
                "Board tile 48x48dp remove-item touch target must not overlap category rune or tile content"
            )
        }
    }
}
