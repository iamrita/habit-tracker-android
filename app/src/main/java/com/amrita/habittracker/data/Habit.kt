package com.amrita.habittracker.data

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.time.LocalDate

@Entity(tableName = "habits")
data class Habit(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val name: String,
    val description: String = "",
    val emoji: String = "✅",
    val createdAt: LocalDate = LocalDate.now(),
    val isArchived: Boolean = false,
)
