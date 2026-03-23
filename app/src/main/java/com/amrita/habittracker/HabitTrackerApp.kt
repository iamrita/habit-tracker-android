package com.amrita.habittracker

import android.app.Application
import com.amrita.habittracker.data.HabitDatabase
import com.amrita.habittracker.data.ThemePreferenceRepository

class HabitTrackerApp : Application() {
    val database: HabitDatabase by lazy { HabitDatabase.getInstance(this) }
    val themePreferenceRepository: ThemePreferenceRepository by lazy { ThemePreferenceRepository(this) }
}
