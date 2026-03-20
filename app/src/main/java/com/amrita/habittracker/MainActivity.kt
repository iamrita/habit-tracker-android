package com.amrita.habittracker

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.amrita.habittracker.ui.HabitTrackerNavHost
import com.amrita.habittracker.ui.theme.HabitTrackerTheme
import com.amrita.habittracker.ui.theme.ThemeMode
import com.amrita.habittracker.ui.theme.ThemePreference

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val themePreference = ThemePreference(applicationContext)

        setContent {
            val themeMode by themePreference.themeMode
                .collectAsStateWithLifecycle(initialValue = ThemeMode.SYSTEM)

            HabitTrackerTheme(themeMode = themeMode) {
                HabitTrackerNavHost(
                    themePreference = themePreference,
                )
            }
        }
    }
}
