package com.underachiever.alcoholemy.db

import android.content.Context

object AndroidDatabaseHolder {
    @Volatile
    var dbFilePath: String? = null

    fun init(context: Context) {
        val dbFile = context.applicationContext.getDatabasePath("alcoholemy.db")
        dbFile.parentFile?.mkdirs()
        dbFilePath = dbFile.absolutePath
    }
}

actual fun defaultDatabasePath(): String =
    AndroidDatabaseHolder.dbFilePath ?: ":memory:"
