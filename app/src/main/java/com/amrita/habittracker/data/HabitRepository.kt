package com.amrita.habittracker.data

import kotlinx.coroutines.flow.Flow
import java.time.LocalDate

class HabitRepository(private val dao: HabitDao) {

    fun getActiveHabitsWithCompletions(): Flow<List<HabitWithCompletions>> =
        dao.getActiveHabitsWithCompletions()

    suspend fun getAllHabitsWithCompletions(): List<HabitWithCompletions> =
        dao.getAllHabitsWithCompletions()

    fun getHabitWithCompletions(habitId: Long): Flow<HabitWithCompletions?> =
        dao.getHabitWithCompletions(habitId)

    suspend fun addHabit(habit: Habit): Long = dao.insertHabit(habit)

    suspend fun updateHabit(habit: Habit) = dao.updateHabit(habit)

    suspend fun deleteHabit(habit: Habit) = dao.deleteHabit(habit)

    suspend fun toggleCompletion(habitId: Long, date: LocalDate) {
        if (dao.isCompletedOn(habitId, date) > 0) {
            dao.removeCompletion(habitId, date)
        } else {
            dao.insertCompletion(HabitCompletion(habitId = habitId, date = date))
        }
    }
}
