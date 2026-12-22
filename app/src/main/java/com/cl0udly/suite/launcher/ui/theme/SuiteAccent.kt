package com.cl0udly.suite.launcher.ui.theme

import androidx.compose.ui.graphics.Color

enum class SuiteAccent { Default, Green, Orange }

object SuiteAccentColors {
    fun containerColor(accent: SuiteAccent): Color = when (accent) {
        SuiteAccent.Default -> Color(0xFFEADDFF)
        SuiteAccent.Green -> Color(0xFFD7F0DC)
        SuiteAccent.Orange -> Color(0xFFFFE0B2)
    }

    fun iconBackground(accent: SuiteAccent): Color = when (accent) {
        SuiteAccent.Default -> Color(0xFF6750A4)
        SuiteAccent.Green -> Color(0xFF2E7D32)
        SuiteAccent.Orange -> Color(0xFFEF6C00)
    }
}
