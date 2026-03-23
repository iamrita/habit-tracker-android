package com.amrita.habittracker.ui.habits

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.amrita.habittracker.data.Habit
import com.amrita.habittracker.data.HabitRepository
import com.amrita.habittracker.data.HabitWithCompletions
import com.amrita.habittracker.data.HabitCsvFormatter
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.time.LocalDate

class HabitListViewModel(private val repository: HabitRepository) : ViewModel() {

    val habits: StateFlow<List<HabitWithCompletions>> =
        repository.getActiveHabitsWithCompletions()
            .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())

    fun addHabit(name: String, description: String, emoji: String) {
        viewModelScope.launch {
            repository.addHabit(
                Habit(name = name, description = description, emoji = emoji)
            )
        }
    }

    fun toggleToday(habitId: Long) {
        viewModelScope.launch {
            repository.toggleCompletion(habitId, LocalDate.now())
        }
    }

    suspend fun buildHabitsExportCsv(): String {
        val habits = repository.getAllHabitsWithCompletions()
        return HabitCsvFormatter.format(habits)
    }

    class Factory(private val repository: HabitRepository) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            return HabitListViewModel(repository) as T
        }
    }
}
