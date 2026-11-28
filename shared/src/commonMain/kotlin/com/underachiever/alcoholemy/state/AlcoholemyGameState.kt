package com.underachiever.alcoholemy.state

import alcoholemy.shared.generated.resources.Res
import alcoholemy.shared.generated.resources.hint_all_discovered
import alcoholemy.shared.generated.resources.hint_oracle
import alcoholemy.shared.generated.resources.hint_secret_recipe
import alcoholemy.shared.generated.resources.log_cleared_table
import alcoholemy.shared.generated.resources.log_crafted
import alcoholemy.shared.generated.resources.log_duplicated
import alcoholemy.shared.generated.resources.log_new_discovery
import alcoholemy.shared.generated.resources.log_no_reaction
import alcoholemy.shared.generated.resources.log_reset_progress
import alcoholemy.shared.generated.resources.log_tip_thanks
import alcoholemy.shared.generated.resources.log_welcome
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import com.underachiever.alcoholemy.billing.TipDrinkTier
import com.underachiever.alcoholemy.data.AlcoholemyCatalog
import com.underachiever.alcoholemy.db.AlcoholemySqliteDatabase
import com.underachiever.alcoholemy.model.AlchemyElement
import com.underachiever.alcoholemy.model.BoardInstance
import com.underachiever.alcoholemy.model.CombinationEffect
import com.underachiever.alcoholemy.model.DiscoveryEvent
import com.underachiever.alcoholemy.model.ElementCategory
import com.underachiever.alcoholemy.model.Recipe
import kotlin.math.hypot
import kotlin.random.Random
import org.jetbrains.compose.resources.stringResource

sealed interface LogEvent {
    val isSuccess: Boolean
    val isFirstDiscovery: Boolean

    data object Welcome : LogEvent {
        override val isSuccess: Boolean = true
        override val isFirstDiscovery: Boolean = false
    }

    data class Duplicated(val element: AlchemyElement) : LogEvent {
        override val isSuccess: Boolean = true
        override val isFirstDiscovery: Boolean = false
    }

    data class NewDiscovery(
        val parentA: AlchemyElement,
        val parentB: AlchemyElement,
        val result: AlchemyElement
    ) : LogEvent {
        override val isSuccess: Boolean = true
        override val isFirstDiscovery: Boolean = true
    }

    data class Crafted(
        val parentA: AlchemyElement,
        val parentB: AlchemyElement,
        val result: AlchemyElement
    ) : LogEvent {
        override val isSuccess: Boolean = true
        override val isFirstDiscovery: Boolean = false
    }

    data class NoReaction(
        val first: AlchemyElement,
        val second: AlchemyElement
    ) : LogEvent {
        override val isSuccess: Boolean = false
        override val isFirstDiscovery: Boolean = false
    }

    data object ClearedTable : LogEvent {
        override val isSuccess: Boolean = true
        override val isFirstDiscovery: Boolean = false
    }

    data object ResetProgress : LogEvent {
        override val isSuccess: Boolean = true
        override val isFirstDiscovery: Boolean = false
    }

    data class TipThanks(val tier: TipDrinkTier) : LogEvent {
        override val isSuccess: Boolean = true
        override val isFirstDiscovery: Boolean = true
    }
}

sealed interface HintEvent {
    data class AllDiscovered(val totalCount: Int) : HintEvent
    data class SecretRecipe(val first: AlchemyElement, val second: AlchemyElement) : HintEvent
    data class OracleRecipe(
        val first: AlchemyElement,
        val second: AlchemyElement,
        val result: AlchemyElement
    ) : HintEvent
}

@Composable
fun LogEvent.resolveLocalizedText(): String = when (this) {
    is LogEvent.Welcome -> stringResource(Res.string.log_welcome)
    is LogEvent.Duplicated -> stringResource(
        Res.string.log_duplicated,
        element.icon,
        stringResource(element.nameRes)
    )
    is LogEvent.NewDiscovery -> stringResource(
        Res.string.log_new_discovery,
        parentA.icon,
        stringResource(parentA.nameRes),
        parentB.icon,
        stringResource(parentB.nameRes),
        result.icon,
        stringResource(result.nameRes)
    )
    is LogEvent.Crafted -> stringResource(
        Res.string.log_crafted,
        result.icon,
        stringResource(result.nameRes),
        stringResource(parentA.nameRes),
        stringResource(parentB.nameRes)
    )
    is LogEvent.NoReaction -> stringResource(
        Res.string.log_no_reaction,
        first.icon,
        stringResource(first.nameRes),
        second.icon,
        stringResource(second.nameRes)
    )
    is LogEvent.ClearedTable -> stringResource(Res.string.log_cleared_table)
    is LogEvent.ResetProgress -> stringResource(Res.string.log_reset_progress)
    is LogEvent.TipThanks -> stringResource(
        Res.string.log_tip_thanks,
        "${tier.icon} ${stringResource(tier.nameRes)}",
        tier.priceDisplay
    )
}

@Composable
fun HintEvent.resolveLocalizedText(): String = when (this) {
    is HintEvent.AllDiscovered -> stringResource(Res.string.hint_all_discovered, totalCount)
    is HintEvent.SecretRecipe -> stringResource(
        Res.string.hint_secret_recipe,
        first.icon,
        stringResource(first.nameRes),
        second.icon,
        stringResource(second.nameRes)
    )
    is HintEvent.OracleRecipe -> stringResource(
        Res.string.hint_oracle,
        first.icon,
        stringResource(first.nameRes),
        second.icon,
        stringResource(second.nameRes),
        stringResource(result.category.shortNameRes).lowercase(),
        result.icon
    )
}

data class LogEntry(
    val id: Long,
    val event: LogEvent,
    val isSuccess: Boolean = event.isSuccess,
    val isFirstDiscovery: Boolean = event.isFirstDiscovery
)

class AlcoholemyGameState(
    val database: AlcoholemySqliteDatabase = AlcoholemySqliteDatabase()
) {
    private var nextId = 1L

    // Set of discovered element IDs
    var discoveredIds by mutableStateOf(AlcoholemyCatalog.getStarterIds())
        private set

    // Set of discovered recipe canonical pairs
    var discoveredRecipes by mutableStateOf<Set<Pair<String, String>>>(emptySet())
        private set

    // Active element tiles floating on the Alchemy Crucible workspace
    val boardInstances = mutableStateListOf<BoardInstance>()

    // Visual effects on the board
    val activeEffects = mutableStateListOf<CombinationEffect>()

    // Quick-combine slot selection (when user taps an item on board or uses quick mix)
    var selectedBoardInstanceId by mutableStateOf<Long?>(null)
        private set

    // Latest discovery modal/banner event
    var latestDiscovery by mutableStateOf<DiscoveryEvent?>(null)
        private set

    // Current hint event and draggable floating hint dialog offset (in px)
    var activeHintEvent by mutableStateOf<HintEvent?>(null)
        private set
    var hintDialogOffsetX by mutableStateOf(0f)
        private set
    var hintDialogOffsetY by mutableStateOf(0f)
        private set

    // Activity ticker log at the top of the workspace
    val recentLogs = mutableStateListOf<LogEntry>()

    // Sidebar / Tome filtering state
    var selectedCategory by mutableStateOf<ElementCategory?>(null)
    var searchQuery by mutableStateOf("")
    var hideTerminalElements by mutableStateOf(false)
    var showElementMenuModal by mutableStateOf(false)
    var keepElementMenuOpen by mutableStateOf(false)
    private val multiAddSpawnedIds = mutableStateMapOf<String, List<Long>>()
    var showGrimoireModal by mutableStateOf(false)
    var showTipJarModal by mutableStateOf(false)
    var latestTippedTier by mutableStateOf<TipDrinkTier?>(null)
    var totalDrinksTippedCount by mutableStateOf(0)
    var showResetConfirmModal by mutableStateOf(false)
    var inspectedElement by mutableStateOf<AlchemyElement?>(null)

    // Board dimensions in px (updated by Canvas onSizeChanged)
    var boardWidthPx by mutableStateOf(800f)
    var boardHeightPx by mutableStateOf(600f)

    init {
        addLog(LogEvent.Welcome)
        val saved = database.loadState()
        if (saved != null) {
            discoveredIds = AlcoholemyCatalog.getStarterIds() + saved.discoveredIds
            discoveredRecipes = saved.discoveredRecipes
            totalDrinksTippedCount = saved.totalDrinksTipped
            boardInstances.clear()
            boardInstances.addAll(saved.boardInstances)
            val maxId = saved.boardInstances.maxOfOrNull { maxOf(it.instanceId, it.createdAtTick) } ?: 0L
            nextId = maxId + 1L
        } else {
            spawnInitialStarters()
            database.saveDiscoveredElements(discoveredIds)
            database.saveBoardInstances(boardInstances)
        }
    }

    private fun allocateId(): Long = nextId++

    private fun spawnInitialStarters() {
        val starters = listOf("water", "grain", "yeast", "fire")
        val positions = listOf(
            0.28f to 0.30f,
            0.65f to 0.28f,
            0.32f to 0.65f,
            0.64f to 0.64f
        )
        starters.zip(positions).forEach { (id, pos) ->
            boardInstances.add(
                BoardInstance(
                    instanceId = allocateId(),
                    elementId = id,
                    x = pos.first,
                    y = pos.second
                )
            )
        }
    }

    val discoveredElements: List<AlchemyElement>
        get() = AlcoholemyCatalog.elements.filter { it.id in discoveredIds }

    val filteredCatalogElements: List<AlchemyElement>
        get() {
            val query = searchQuery.trim().lowercase()
            return discoveredElements.filter { element ->
                val matchesCategory = selectedCategory == null || element.category == selectedCategory
                val matchesQuery = query.isEmpty() ||
                    element.name.lowercase().contains(query) ||
                    element.flavorText.lowercase().contains(query)
                val matchesTerminal = !hideTerminalElements || !AlcoholemyCatalog.isTerminal(element.id)
                matchesCategory && matchesQuery && matchesTerminal
            }
        }

    val totalElementCount: Int
        get() = AlcoholemyCatalog.elements.size

    val discoveredCount: Int
        get() = discoveredIds.size

    val totalConsequencesCount: Int
        get() = AlcoholemyCatalog.elements.count { it.category == ElementCategory.CONSEQUENCE }

    val discoveredConsequencesCount: Int
        get() = discoveredElements.count { it.category == ElementCategory.CONSEQUENCE }

    /**
     * Spawn an element from the Tome onto the Crucible board using normalized coordinates (0f..1f).
     */
    fun spawnOnBoard(
        elementId: String,
        normX: Float? = null,
        normY: Float? = null
    ): BoardInstance {
        val jitterX = (normX ?: (0.22f + Random.nextFloat() * 0.56f)).coerceIn(0.10f, 0.90f)
        val jitterY = (normY ?: (0.20f + Random.nextFloat() * 0.58f)).coerceIn(0.12f, 0.86f)

        val instance = BoardInstance(
            instanceId = allocateId(),
            elementId = elementId,
            x = jitterX,
            y = jitterY,
            createdAtTick = allocateId()
        )
        boardInstances.add(instance)
        database.saveBoardInstances(boardInstances)
        return instance
    }

    /**
     * Returns how many times [elementId] has been added during the current Multi-Add session.
     */
    fun getMultiAddCount(elementId: String): Int =
        multiAddSpawnedIds[elementId]?.size ?: 0

    /**
     * Spawns [elementId] on the board and increments its Multi-Add counter.
     */
    fun addFromElementMenu(elementId: String): BoardInstance {
        val instance = spawnOnBoard(elementId)
        val currentList = multiAddSpawnedIds[elementId].orEmpty()
        multiAddSpawnedIds[elementId] = currentList + instance.instanceId
        return instance
    }

    /**
     * Subtracts 1 from [elementId]'s Multi-Add counter and removes the last added instance from the board.
     */
    fun decrementMultiAdd(elementId: String) {
        val currentList = multiAddSpawnedIds[elementId].orEmpty()
        if (currentList.isEmpty()) return
        val lastInstanceId = currentList.last()
        removeBoardInstance(lastInstanceId)
        val remaining = currentList.dropLast(1)
        if (remaining.isEmpty()) {
            multiAddSpawnedIds.remove(elementId)
        } else {
            multiAddSpawnedIds[elementId] = remaining
        }
    }

    /**
     * Removes all instances of [elementId] added during the current Multi-Add session and resets its counter to 0.
     */
    fun removeAllMultiAdd(elementId: String) {
        val currentList = multiAddSpawnedIds.remove(elementId).orEmpty()
        for (id in currentList) {
            removeBoardInstance(id)
        }
    }

    /**
     * Resets the Multi-Add session counters (e.g. when the Elements menu is closed).
     */
    fun resetMultiAddSession() {
        multiAddSpawnedIds.clear()
    }

    /**
     * Duplicate an existing board instance right next to it (classic Alchemy double-tap).
     */
    fun duplicateInstance(instanceId: Long) {
        val existing = boardInstances.find { it.instanceId == instanceId } ?: return
        spawnOnBoard(
            elementId = existing.elementId,
            normX = (existing.x + 0.08f).coerceIn(0.10f, 0.90f),
            normY = (existing.y + 0.06f).coerceIn(0.12f, 0.86f)
        )
        val elem = AlcoholemyCatalog.getElement(existing.elementId)
        if (elem != null) {
            addLog(LogEvent.Duplicated(elem))
        }
    }

    /**
     * Move a board instance during drag. Coordinates are normalized (0f..1f).
     */
    fun moveInstance(instanceId: Long, newNormX: Float, newNormY: Float) {
        val index = boardInstances.indexOfFirst { it.instanceId == instanceId }
        if (index == -1) return
        val current = boardInstances[index]
        boardInstances[index] = current.copy(
            x = newNormX.coerceIn(0.05f, 0.95f),
            y = newNormY.coerceIn(0.05f, 0.95f)
        )
    }

    /**
     * Called when a board instance is tapped.
     * If another board instance is currently selected, attempts to combine them!
     */
    fun onBoardInstanceTapped(instanceId: Long) {
        val currentSelected = selectedBoardInstanceId
        if (currentSelected == null) {
            selectedBoardInstanceId = instanceId
        } else if (currentSelected == instanceId) {
            selectedBoardInstanceId = null
        } else {
            val first = boardInstances.find { it.instanceId == currentSelected }
            val second = boardInstances.find { it.instanceId == instanceId }
            selectedBoardInstanceId = null
            if (first != null && second != null) {
                attemptCombineInstances(first, second)
            }
        }
    }

    /**
     * Called when drag finishes on a board instance.
     * Checks if dropped into the trash zone or onto another element tile.
     */
    fun onDragEnd(instanceId: Long, combineRadiusNormX: Float = 0.14f, combineRadiusNormY: Float = 0.14f) {
        val dragged = boardInstances.find { it.instanceId == instanceId } ?: return

        // Trash zone in bottom-right corner (x > 0.84, y > 0.82)
        if (dragged.x > 0.84f && dragged.y > 0.82f) {
            boardInstances.removeAll { it.instanceId == instanceId }
            if (selectedBoardInstanceId == instanceId) {
                selectedBoardInstanceId = null
            }
            database.saveBoardInstances(boardInstances)
            return
        }

        // Find nearest other board instance within combination radius
        val target = boardInstances
            .filter { it.instanceId != instanceId }
            .minByOrNull { other ->
                val dx = (other.x - dragged.x) / combineRadiusNormX
                val dy = (other.y - dragged.y) / combineRadiusNormY
                hypot(dx, dy)
            }

        if (target != null) {
            val dx = (target.x - dragged.x) / combineRadiusNormX
            val dy = (target.y - dragged.y) / combineRadiusNormY
            if (hypot(dx, dy) <= 1.15f) {
                attemptCombineInstances(dragged, target)
                return
            }
        }
        database.saveBoardInstances(boardInstances)
    }

    /**
     * Combine two board instances if a valid recipe exists.
     */
    fun attemptCombineInstances(first: BoardInstance, second: BoardInstance): Boolean {
        val elemA = AlcoholemyCatalog.getElement(first.elementId) ?: return false
        val elemB = AlcoholemyCatalog.getElement(second.elementId) ?: return false
        val midX = ((first.x + second.x) / 2f).coerceIn(0.12f, 0.88f)
        val midY = ((first.y + second.y) / 2f).coerceIn(0.14f, 0.84f)

        val recipe = AlcoholemyCatalog.findRecipe(elemA.id, elemB.id)
        if (recipe != null) {
            val resultElem = AlcoholemyCatalog.getElement(recipe.resultId) ?: return false
            val isFirstTime = resultElem.id !in discoveredIds

            // Unlock element & recipe
            val canonicalRecipe = recipe.canonicalKey()
            discoveredIds = discoveredIds + resultElem.id
            discoveredRecipes = discoveredRecipes + canonicalRecipe
            database.saveDiscoveredElement(resultElem.id)
            database.saveDiscoveredRecipe(canonicalRecipe.first, canonicalRecipe.second)

            // Remove the two ingredients and spawn the result at the midpoint
            boardInstances.removeAll { it.instanceId == first.instanceId || it.instanceId == second.instanceId }
            if (selectedBoardInstanceId == first.instanceId || selectedBoardInstanceId == second.instanceId) {
                selectedBoardInstanceId = null
            }

            boardInstances.add(
                BoardInstance(
                    instanceId = allocateId(),
                    elementId = resultElem.id,
                    x = midX,
                    y = midY,
                    createdAtTick = allocateId()
                )
            )
            database.saveBoardInstances(boardInstances)

            recordEffect(
                x = midX,
                y = midY,
                isSuccess = true,
                isNewDiscovery = isFirstTime,
                resultElement = resultElem
            )

            if (isFirstTime) {
                latestDiscovery = DiscoveryEvent(
                    element = resultElem,
                    parentA = elemA,
                    parentB = elemB,
                    isFirstTime = true,
                    customNote = ""
                )
                addLog(LogEvent.NewDiscovery(elemA, elemB, resultElem))
            } else {
                addLog(LogEvent.Crafted(elemA, elemB, resultElem))
            }
            activeHintEvent = null
            return true
        } else {
            // Nudge the two instances slightly apart so they don't stay stacked on failed mix
            val indexA = boardInstances.indexOfFirst { it.instanceId == first.instanceId }
            val indexB = boardInstances.indexOfFirst { it.instanceId == second.instanceId }
            if (indexA != -1 && indexB != -1) {
                boardInstances[indexA] = first.copy(
                    x = (midX - 0.06f).coerceIn(0.08f, 0.92f),
                    y = (midY - 0.03f).coerceIn(0.08f, 0.88f)
                )
                boardInstances[indexB] = second.copy(
                    x = (midX + 0.06f).coerceIn(0.08f, 0.92f),
                    y = (midY + 0.03f).coerceIn(0.08f, 0.88f)
                )
            }
            recordEffect(x = midX, y = midY, isSuccess = false, isNewDiscovery = false)
            addLog(LogEvent.NoReaction(elemA, elemB))
            return false
        }
    }

    /**
     * Direct combination of two element IDs (used for testing or direct quick-mix).
     */
    fun combineByIds(firstId: String, secondId: String): AlchemyElement? {
        val instA = spawnOnBoard(firstId, 0.45f, 0.48f)
        val instB = spawnOnBoard(secondId, 0.55f, 0.48f)
        val success = attemptCombineInstances(instA, instB)
        return if (success) {
            val recipe = AlcoholemyCatalog.findRecipe(firstId, secondId)
            recipe?.let { AlcoholemyCatalog.getElement(it.resultId) }
        } else {
            null
        }
    }

    fun clearBoard() {
        boardInstances.clear()
        multiAddSpawnedIds.clear()
        selectedBoardInstanceId = null
        activeEffects.clear()
        database.saveBoardInstances(boardInstances)
        addLog(LogEvent.ClearedTable)
    }

    fun removeBoardInstance(instanceId: Long) {
        boardInstances.removeAll { it.instanceId == instanceId }
        if (selectedBoardInstanceId == instanceId) {
            selectedBoardInstanceId = null
        }
        database.saveBoardInstances(boardInstances)
    }

    fun dismissDiscoveryModal() {
        latestDiscovery = null
    }

    /**
     * Generates an alchemical hint for an undiscovered element whose two ingredients ARE already discovered.
     */
    fun requestHint() {
        val availableRecipes = AlcoholemyCatalog.recipes.filter { recipe ->
            recipe.firstId in discoveredIds &&
                recipe.secondId in discoveredIds &&
                recipe.resultId !in discoveredIds
        }

        if (availableRecipes.isEmpty()) {
            val untriedRecipes = AlcoholemyCatalog.recipes.filter { recipe ->
                recipe.firstId in discoveredIds &&
                    recipe.secondId in discoveredIds &&
                    recipe.canonicalKey() !in discoveredRecipes
            }
            activeHintEvent = if (untriedRecipes.isEmpty()) {
                HintEvent.AllDiscovered(AlcoholemyCatalog.elements.size)
            } else {
                val pick = untriedRecipes.random()
                val a = AlcoholemyCatalog.getElement(pick.firstId)!!
                val b = AlcoholemyCatalog.getElement(pick.secondId)!!
                HintEvent.SecretRecipe(a, b)
            }
            return
        }

        // Prioritize Consequences or Cocktails if available, otherwise random available recipe
        val prioritized = availableRecipes.sortedByDescending { recipe ->
            val res = AlcoholemyCatalog.getElement(recipe.resultId)
            when (res?.category) {
                ElementCategory.CONSEQUENCE -> 3
                ElementCategory.COCKTAIL -> 2
                else -> 1
            }
        }
        val chosen: Recipe = prioritized.take(5).random()
        val first = AlcoholemyCatalog.getElement(chosen.firstId)!!
        val second = AlcoholemyCatalog.getElement(chosen.secondId)!!
        val result = AlcoholemyCatalog.getElement(chosen.resultId)!!

        activeHintEvent = HintEvent.OracleRecipe(first, second, result)
    }

    fun dismissHint() {
        activeHintEvent = null
    }

    fun moveHintDialogBy(deltaX: Float, deltaY: Float) {
        hintDialogOffsetX += deltaX
        hintDialogOffsetY += deltaY
    }

    fun resetHintDialogPosition() {
        hintDialogOffsetX = 0f
        hintDialogOffsetY = 0f
    }

    fun buyDrinkTip(tier: TipDrinkTier) {
        totalDrinksTippedCount += 1
        latestTippedTier = tier
        database.saveDrinksTippedCount(totalDrinksTippedCount)
        addLog(LogEvent.TipThanks(tier))
    }

    /**
     * Irreversibly wipes the local SQLite database and resets progress to the original 11 starter elements.
     */
    fun resetProgress() {
        database.wipeDatabaseIrreversibly()
        discoveredIds = AlcoholemyCatalog.getStarterIds()
        discoveredRecipes = emptySet()
        boardInstances.clear()
        multiAddSpawnedIds.clear()
        activeEffects.clear()
        selectedBoardInstanceId = null
        latestDiscovery = null
        activeHintEvent = null
        latestTippedTier = null
        totalDrinksTippedCount = 0
        showResetConfirmModal = false
        recentLogs.clear()
        addLog(LogEvent.ResetProgress)
        spawnInitialStarters()
        database.saveDiscoveredElements(discoveredIds)
        database.saveBoardInstances(boardInstances)
    }

    private fun recordEffect(
        x: Float,
        y: Float,
        isSuccess: Boolean,
        isNewDiscovery: Boolean,
        resultElement: AlchemyElement? = null
    ) {
        if (activeEffects.size > 6) {
            activeEffects.removeAt(0)
        }
        activeEffects.add(
            CombinationEffect(
                id = allocateId(),
                x = x,
                y = y,
                isSuccess = isSuccess,
                isNewDiscovery = isNewDiscovery,
                resultElement = resultElement
            )
        )
    }

    fun consumeEffect(effectId: Long) {
        activeEffects.removeAll { it.id == effectId }
    }

    private fun addLog(event: LogEvent) {
        recentLogs.add(
            0,
            LogEntry(
                id = allocateId(),
                event = event
            )
        )
        if (recentLogs.size > 25) {
            recentLogs.removeAt(recentLogs.lastIndex)
        }
    }
}
