package com.amrita.habittracker.ui.habits

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.amrita.habittracker.data.HabitRepository
import com.amrita.habittracker.data.HabitWithCompletions
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class HabitDetailViewModel(
    private val repository: HabitRepository,
    habitId: Long,
) : ViewModel() {

    val habit: StateFlow<HabitWithCompletions?> =
        repository.getHabitWithCompletions(habitId)
            .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), null)

    fun deleteHabit() {
        viewModelScope.launch {
            habit.value?.habit?.let { repository.deleteHabit(it) }
        }
    }

    class Factory(
        private val repository: HabitRepository,
        private val habitId: Long,
    ) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            return HabitDetailViewModel(repository, habitId) as T
        }
    }
}
