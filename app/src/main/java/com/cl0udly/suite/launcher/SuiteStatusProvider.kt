package com.cl0udly.suite.launcher

import android.content.ContentProvider
import android.content.ContentValues
import android.database.Cursor
import android.database.MatrixCursor
import android.net.Uri

class SuiteStatusProvider : ContentProvider() {
    override fun onCreate(): Boolean = true

    override fun query(
        uri: Uri?,
        selection: String?,
        selectionArgs: Array<(out) String>!,
        selectionValues: ContentValues?,
    ): Cursor {
        val cursor = MatrixCursor(arrayOf("_data", "package", "installed"))
        val packages = listOf(
            "com.cl0udly.suite.bitchord",
            "com.cl0udly.suite.youtube",
        )
        for (p in packages) {
            val installed = getContext().packageManager.getLaunchIntentForPackage(p) != null
            cursor.addRow(arrayOf<Any?>(null, p, installed))
        }
        return cursor
    }
}
