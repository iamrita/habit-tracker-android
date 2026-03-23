package com.amrita.habittracker.data

/**
 * Builds CSV for habit export (RFC 4180-style quoting). UTF-8; optional BOM helps Excel open correctly.
 */
object HabitCsvFormatter {

    private const val HEADER =
        "id,name,description,emoji,created_at,is_archived,completion_dates"

    fun format(habits: List<HabitWithCompletions>): String {
        val lines = ArrayList<String>(habits.size + 1)
        lines.add(HEADER)
        for (hwc in habits) {
            val h = hwc.habit
            val dates = hwc.completions
                .map { it.date.toString() }
                .distinct()
                .sorted()
                .joinToString(";")
            lines.add(
                listOf(
                    h.id.toString(),
                    escapeCsvField(h.name),
                    escapeCsvField(h.description),
                    escapeCsvField(h.emoji),
                    h.createdAt.toString(),
                    if (h.isArchived) "true" else "false",
                    escapeCsvField(dates),
                ).joinToString(","),
            )
        }
        return "\uFEFF" + lines.joinToString("\r\n")
    }

    internal fun escapeCsvField(raw: String): String {
        if (raw.isEmpty()) return ""
        val needsQuotes = raw.any { it == ',' || it == '"' || it == '\n' || it == '\r' }
        if (!needsQuotes) return raw
        return "\"" + raw.replace("\"", "\"\"") + "\""
    }
}
