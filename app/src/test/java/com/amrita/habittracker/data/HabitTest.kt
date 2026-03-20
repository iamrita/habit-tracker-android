package com.amrita.habittracker.data

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import java.time.LocalDate

class HabitTest {

    @Test
    fun `habit defaults have correct values`() {
        val habit = Habit(name = "Meditate")
        assertEquals("Meditate", habit.name)
        assertEquals("", habit.description)
        assertEquals("✅", habit.emoji)
        assertFalse(habit.isArchived)
        assertEquals(LocalDate.now(), habit.createdAt)
    }

    @Test
    fun `habit with custom emoji`() {
        val habit = Habit(name = "Exercise", emoji = "💪")
        assertEquals("💪", habit.emoji)
    }

    @Test
    fun `habit completion tracks correct date`() {
        val today = LocalDate.now()
        val completion = HabitCompletion(habitId = 1, date = today)
        assertEquals(1L, completion.habitId)
        assertEquals(today, completion.date)
    }

    @Test
    fun `habit with completions calculates streak`() {
        val today = LocalDate.now()
        val habit = Habit(id = 1, name = "Read")
        val completions = listOf(
            HabitCompletion(habitId = 1, date = today),
            HabitCompletion(habitId = 1, date = today.minusDays(1)),
            HabitCompletion(habitId = 1, date = today.minusDays(2)),
        )
        val hwc = HabitWithCompletions(habit = habit, completions = completions)

        val dates = hwc.completions.map { it.date }.toSet()
        var streak = 0
        var day = today
        while (dates.contains(day)) {
            streak++
            day = day.minusDays(1)
        }
        assertEquals(3, streak)
    }

    @Test
    fun `streak breaks with missing day`() {
        val today = LocalDate.now()
        val habit = Habit(id = 1, name = "Read")
        val completions = listOf(
            HabitCompletion(habitId = 1, date = today),
            HabitCompletion(habitId = 1, date = today.minusDays(2)),
        )
        val hwc = HabitWithCompletions(habit = habit, completions = completions)

        val dates = hwc.completions.map { it.date }.toSet()
        var streak = 0
        var day = today
        while (dates.contains(day)) {
            streak++
            day = day.minusDays(1)
        }
        assertEquals(1, streak)
    }

    @Test
    fun `converters round-trip LocalDate`() {
        val converters = Converters()
        val today = LocalDate.of(2026, 3, 20)
        val stored = converters.fromLocalDate(today)
        assertEquals("2026-03-20", stored)
        val restored = converters.toLocalDate(stored)
        assertEquals(today, restored)
    }
}
