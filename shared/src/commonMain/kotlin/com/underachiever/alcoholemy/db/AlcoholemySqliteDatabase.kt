package com.underachiever.alcoholemy.db

import androidx.sqlite.SQLiteConnection
import androidx.sqlite.driver.bundled.BundledSQLiteDriver
import androidx.sqlite.execSQL
import com.underachiever.alcoholemy.model.BoardInstance

data class SavedAlchemyState(
    val discoveredIds: Set<String>,
    val discoveredRecipes: Set<Pair<String, String>>,
    val boardInstances: List<BoardInstance>,
    val totalDrinksTipped: Int
)

class AlcoholemySqliteDatabase(
    val dbPath: String = defaultDatabasePath()
) {
    private val driver = BundledSQLiteDriver()
    private val connection: SQLiteConnection = driver.open(dbPath)

    init {
        createTables()
    }

    private fun createTables() {
        connection.execSQL(
            """
            CREATE TABLE IF NOT EXISTS discovered_elements (
                element_id TEXT PRIMARY KEY NOT NULL
            )
            """.trimIndent()
        )
        connection.execSQL(
            """
            CREATE TABLE IF NOT EXISTS discovered_recipes (
                first_id TEXT NOT NULL,
                second_id TEXT NOT NULL,
                PRIMARY KEY (first_id, second_id)
            )
            """.trimIndent()
        )
        connection.execSQL(
            """
            CREATE TABLE IF NOT EXISTS board_instances (
                instance_id INTEGER PRIMARY KEY NOT NULL,
                element_id TEXT NOT NULL,
                x REAL NOT NULL,
                y REAL NOT NULL,
                created_at_tick INTEGER NOT NULL
            )
            """.trimIndent()
        )
        connection.execSQL(
            """
            CREATE TABLE IF NOT EXISTS player_meta (
                meta_key TEXT PRIMARY KEY NOT NULL,
                int_value INTEGER NOT NULL
            )
            """.trimIndent()
        )
    }

    fun loadState(): SavedAlchemyState? {
        val discovered = mutableSetOf<String>()
        connection.prepare("SELECT element_id FROM discovered_elements").use { stmt ->
            while (stmt.step()) {
                discovered.add(stmt.getText(0))
            }
        }

        if (discovered.isEmpty()) {
            return null
        }

        val recipes = mutableSetOf<Pair<String, String>>()
        connection.prepare("SELECT first_id, second_id FROM discovered_recipes").use { stmt ->
            while (stmt.step()) {
                recipes.add(stmt.getText(0) to stmt.getText(1))
            }
        }

        val instances = mutableListOf<BoardInstance>()
        connection.prepare(
            "SELECT instance_id, element_id, x, y, created_at_tick FROM board_instances ORDER BY instance_id ASC"
        ).use { stmt ->
            while (stmt.step()) {
                instances.add(
                    BoardInstance(
                        instanceId = stmt.getLong(0),
                        elementId = stmt.getText(1),
                        x = stmt.getDouble(2).toFloat(),
                        y = stmt.getDouble(3).toFloat(),
                        createdAtTick = stmt.getLong(4)
                    )
                )
            }
        }

        var drinksTipped = 0
        connection.prepare(
            "SELECT int_value FROM player_meta WHERE meta_key = 'total_drinks_tipped'"
        ).use { stmt ->
            if (stmt.step()) {
                drinksTipped = stmt.getLong(0).toInt()
            }
        }

        return SavedAlchemyState(
            discoveredIds = discovered,
            discoveredRecipes = recipes,
            boardInstances = instances,
            totalDrinksTipped = drinksTipped
        )
    }

    fun saveDiscoveredElement(elementId: String) {
        connection.prepare(
            "INSERT OR IGNORE INTO discovered_elements (element_id) VALUES (?)"
        ).use { stmt ->
            stmt.bindText(1, elementId)
            stmt.step()
        }
    }

    fun saveDiscoveredElements(elementIds: Set<String>) {
        connection.execSQL("BEGIN TRANSACTION")
        try {
            for (id in elementIds) {
                saveDiscoveredElement(id)
            }
            connection.execSQL("COMMIT")
        } catch (t: Throwable) {
            connection.execSQL("ROLLBACK")
            throw t
        }
    }

    fun saveDiscoveredRecipe(firstId: String, secondId: String) {
        connection.prepare(
            "INSERT OR IGNORE INTO discovered_recipes (first_id, second_id) VALUES (?, ?)"
        ).use { stmt ->
            stmt.bindText(1, firstId)
            stmt.bindText(2, secondId)
            stmt.step()
        }
    }

    fun saveBoardInstances(instances: List<BoardInstance>) {
        connection.execSQL("BEGIN TRANSACTION")
        try {
            connection.execSQL("DELETE FROM board_instances")
            connection.prepare(
                "INSERT INTO board_instances (instance_id, element_id, x, y, created_at_tick) VALUES (?, ?, ?, ?, ?)"
            ).use { stmt ->
                for (inst in instances) {
                    stmt.reset()
                    stmt.bindLong(1, inst.instanceId)
                    stmt.bindText(2, inst.elementId)
                    stmt.bindDouble(3, inst.x.toDouble())
                    stmt.bindDouble(4, inst.y.toDouble())
                    stmt.bindLong(5, inst.createdAtTick)
                    stmt.step()
                }
            }
            connection.execSQL("COMMIT")
        } catch (t: Throwable) {
            connection.execSQL("ROLLBACK")
            throw t
        }
    }

    fun saveDrinksTippedCount(count: Int) {
        connection.prepare(
            "INSERT OR REPLACE INTO player_meta (meta_key, int_value) VALUES ('total_drinks_tipped', ?)"
        ).use { stmt ->
            stmt.bindLong(1, count.toLong())
            stmt.step()
        }
    }

    /**
     * Irreversibly wipes all progress tables from the local SQLite database.
     */
    fun wipeDatabaseIrreversibly() {
        connection.execSQL("BEGIN TRANSACTION")
        try {
            connection.execSQL("DELETE FROM discovered_elements")
            connection.execSQL("DELETE FROM discovered_recipes")
            connection.execSQL("DELETE FROM board_instances")
            connection.execSQL("DELETE FROM player_meta")
            connection.execSQL("COMMIT")
        } catch (t: Throwable) {
            connection.execSQL("ROLLBACK")
            throw t
        }
        connection.execSQL("VACUUM")
    }

    fun close() {
        connection.close()
    }
}
