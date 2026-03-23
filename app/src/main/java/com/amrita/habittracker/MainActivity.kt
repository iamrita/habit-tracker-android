package com.amrita.habittracker

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.amrita.habittracker.data.ThemePreference
import com.amrita.habittracker.ui.HabitTrackerNavHost
import com.amrita.habittracker.ui.theme.HabitTrackerTheme
import com.amrita.habittracker.ui.theme.LocalThemeController
import com.amrita.habittracker.ui.theme.ThemeController
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val themeRepository = (application as HabitTrackerApp).themePreferenceRepository

        setContent {
            val themePreference by themeRepository.themePreference.collectAsStateWithLifecycle(
                initialValue = ThemePreference.SYSTEM,
            )
            val darkTheme = when (themePreference) {
                ThemePreference.SYSTEM -> isSystemInDarkTheme()
                ThemePreference.LIGHT -> false
                ThemePreference.DARK -> true
            }
            val scope = rememberCoroutineScope()
            val themeController = remember(themePreference) {
                ThemeController(
                    preference = themePreference,
                    setPreference = { mode ->
                        scope.launch { themeRepository.setThemePreference(mode) }
                    },
                )
            }

            CompositionLocalProvider(LocalThemeController provides themeController) {
                HabitTrackerTheme(darkTheme = darkTheme) {
                    HabitTrackerNavHost()
                }
            }
        }
    }
}
