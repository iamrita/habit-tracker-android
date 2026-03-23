package com.amrita.habittracker.data

import org.junit.Assert.assertEquals
import org.junit.Test
import java.time.LocalDate

class HabitCsvFormatterTest {

    @Test
    fun escapeCsvField_plainUnchanged() {
        assertEquals("hello", HabitCsvFormatter.escapeCsvField("hello"))
    }

    @Test
    fun escapeCsvField_quotesCommasNewlines() {
        assertEquals(
            "\"a,b\"",
            HabitCsvFormatter.escapeCsvField("a,b"),
        )
        assertEquals(
            "\"say \"\"hi\"\"\"",
            HabitCsvFormatter.escapeCsvField("say \"hi\""),
        )
        assertEquals(
            "\"line1\nline2\"",
            HabitCsvFormatter.escapeCsvField("line1\nline2"),
        )
    }

    @Test
    fun format_includesHeaderAndRows() {
        val habit = Habit(
            id = 1L,
            name = "Read",
            description = "Notes, with comma",
            emoji = "📚",
            createdAt = LocalDate.of(2025, 1, 1),
            isArchived = false,
        )
        val hwc = HabitWithCompletions(
            habit = habit,
            completions = listOf(
                HabitCompletion(habitId = 1L, date = LocalDate.of(2025, 3, 1)),
            ),
        )
        val csv = HabitCsvFormatter.format(listOf(hwc))
        assert(csv.startsWith("\uFEFF"))
        val lines = csv.trimStart('\uFEFF').lines()
        assertEquals(
            "id,name,description,emoji,created_at,is_archived,completion_dates",
            lines.first(),
        )
        assertEquals(
            "1,\"Read\",\"Notes, with comma\",📚,2025-01-01,false,2025-03-01",
            lines[1],
        )
    }
}
