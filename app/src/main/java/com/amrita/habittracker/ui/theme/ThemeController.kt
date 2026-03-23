package com.amrita.habittracker.ui.theme

import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import com.amrita.habittracker.data.ThemePreference

@Immutable
data class ThemeController(
    val preference: ThemePreference,
    val setPreference: (ThemePreference) -> Unit,
)

val LocalThemeController = staticCompositionLocalOf {
    ThemeController(ThemePreference.SYSTEM) { }
}
