package com.amrita.habittracker.ui.theme

import org.junit.Assert.assertEquals
import org.junit.Test

class ThemeModeTest {

    @Test
    fun `theme mode labels are correct`() {
        assertEquals("System", ThemeMode.SYSTEM.label)
        assertEquals("Light", ThemeMode.LIGHT.label)
        assertEquals("Dark", ThemeMode.DARK.label)
    }

    @Test
    fun `theme mode entries count`() {
        assertEquals(3, ThemeMode.entries.size)
    }

    @Test
    fun `theme mode values match names`() {
        assertEquals("SYSTEM", ThemeMode.SYSTEM.name)
        assertEquals("LIGHT", ThemeMode.LIGHT.name)
        assertEquals("DARK", ThemeMode.DARK.name)
    }
}
