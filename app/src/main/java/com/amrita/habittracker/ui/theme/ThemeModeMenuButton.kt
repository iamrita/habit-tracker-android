package com.amrita.habittracker.ui.theme

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.BrightnessAuto
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.LightMode
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.amrita.habittracker.R
import com.amrita.habittracker.data.ThemePreference

@Composable
fun ThemeModeMenuButton(modifier: Modifier = Modifier) {
    val controller = LocalThemeController.current
    var expanded by remember { mutableStateOf(false) }

    IconButton(
        modifier = modifier,
        onClick = { expanded = true },
    ) {
        Icon(
            imageVector = when (controller.preference) {
                ThemePreference.LIGHT -> Icons.Filled.LightMode
                ThemePreference.DARK -> Icons.Filled.DarkMode
                ThemePreference.SYSTEM -> Icons.Filled.BrightnessAuto
            },
            contentDescription = stringResource(R.string.theme_mode_menu),
        )
    }

    DropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
        ThemePreference.entries.forEach { mode ->
            DropdownMenuItem(
                text = { Text(themeLabel(mode)) },
                onClick = {
                    controller.setPreference(mode)
                    expanded = false
                },
                leadingIcon = {
                    Icon(
                        imageVector = when (mode) {
                            ThemePreference.SYSTEM -> Icons.Filled.BrightnessAuto
                            ThemePreference.LIGHT -> Icons.Filled.LightMode
                            ThemePreference.DARK -> Icons.Filled.DarkMode
                        },
                        contentDescription = null,
                    )
                },
                trailingIcon = if (controller.preference == mode) {
                    {
                        Icon(
                            imageVector = Icons.Filled.Check,
                            contentDescription = null,
                        )
                    }
                } else {
                    null
                },
            )
        }
    }
}

@Composable
private fun themeLabel(mode: ThemePreference): String = when (mode) {
    ThemePreference.SYSTEM -> stringResource(R.string.theme_system_default)
    ThemePreference.LIGHT -> stringResource(R.string.theme_light)
    ThemePreference.DARK -> stringResource(R.string.theme_dark)
}
