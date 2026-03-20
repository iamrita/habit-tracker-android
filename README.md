# Habit Tracker

A modern Android habit tracking app built with Kotlin, Jetpack Compose, and Material 3.

## Features

- **Create habits** with custom emoji icons and descriptions
- **Daily tracking** — tap to mark habits complete for today
- **Streak tracking** — see your current consecutive-day streaks
- **Week overview** — visual summary of the past 7 days at a glance
- **Monthly calendar** — see your completion history on a calendar grid
- **Stats** — total completions, current streak, and monthly counts
- **Delete habits** when you no longer need them
- **Dark mode** — follows system theme with dynamic Material You colors on Android 12+

## Architecture

- **UI**: Jetpack Compose with Material 3
- **Navigation**: Jetpack Navigation Compose
- **Database**: Room with KSP annotation processing
- **Architecture pattern**: MVVM with ViewModels and StateFlow
- **Language**: Kotlin

## Project Structure

```
app/src/main/java/com/amrita/habittracker/
├── data/
│   ├── Habit.kt              # Room entity
│   ├── HabitCompletion.kt     # Completion tracking entity
│   ├── HabitWithCompletions.kt # Relation model
│   ├── HabitDao.kt            # Data access object
│   ├── HabitDatabase.kt       # Room database
│   ├── HabitRepository.kt     # Repository layer
│   └── Converters.kt          # Room type converters
├── ui/
│   ├── Navigation.kt          # NavHost and routes
│   ├── theme/
│   │   ├── Color.kt
│   │   └── Theme.kt
│   └── habits/
│       ├── HabitListScreen.kt
│       ├── HabitListViewModel.kt
│       ├── AddHabitScreen.kt
│       ├── HabitDetailScreen.kt
│       └── HabitDetailViewModel.kt
├── HabitTrackerApp.kt         # Application class
└── MainActivity.kt            # Entry point
```

## Requirements

- Android Studio Hedgehog (2023.1.1) or later
- JDK 17
- Android SDK 34
- Min SDK 26 (Android 8.0)

## Build & Run

1. Open the project in Android Studio
2. Sync Gradle
3. Run on an emulator or device (API 26+)
