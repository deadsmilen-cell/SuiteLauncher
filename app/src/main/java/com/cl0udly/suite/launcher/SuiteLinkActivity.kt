package com.cl0udly.suite.launcher

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity

class SuiteLinkActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val data = intent.data
        val segment = data?.pathSegments?.lastOrNull()
        val packageName = segment?.let { "com.cl0udly.suite.$it" }
        val launch = packageName?.let { packageManager.getLaunchIntentForPackage(it) }
        launch?.let { startActivity(it.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)) }
        finish()
    }
}
