package com.amrita.habittracker

import android.app.Application
import com.amrita.habittracker.data.HabitDatabase

class HabitTrackerApp : Application() {
    val database: HabitDatabase by lazy { HabitDatabase.getInstance(this) }
}
