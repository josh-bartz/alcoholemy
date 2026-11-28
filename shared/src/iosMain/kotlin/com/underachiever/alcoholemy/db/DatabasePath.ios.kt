package com.underachiever.alcoholemy.db

import platform.Foundation.NSDocumentDirectory
import platform.Foundation.NSSearchPathForDirectoriesInDomains
import platform.Foundation.NSUserDomainMask

actual fun defaultDatabasePath(): String {
    val paths = NSSearchPathForDirectoriesInDomains(
        NSDocumentDirectory,
        NSUserDomainMask,
        true
    )
    val documentsDir = paths.firstOrNull() as? String
    return if (!documentsDir.isNullOrBlank()) {
        "$documentsDir/alcoholemy.db"
    } else {
        ":memory:"
    }
}
