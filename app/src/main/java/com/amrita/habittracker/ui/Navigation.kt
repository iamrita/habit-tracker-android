package com.amrita.habittracker.ui

import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.amrita.habittracker.HabitTrackerApp
import com.amrita.habittracker.data.HabitRepository
import com.amrita.habittracker.export.HabitCsvShare
import com.amrita.habittracker.ui.habits.AddHabitScreen
import com.amrita.habittracker.ui.habits.HabitDetailScreen
import com.amrita.habittracker.ui.habits.HabitDetailViewModel
import com.amrita.habittracker.ui.habits.HabitListScreen
import com.amrita.habittracker.ui.habits.HabitListViewModel
import kotlinx.coroutines.launch

object Routes {
    const val HABIT_LIST = "habits"
    const val ADD_HABIT = "habits/add"
    const val HABIT_DETAIL = "habits/{habitId}"

    fun habitDetail(habitId: Long) = "habits/$habitId"
}

@Composable
fun HabitTrackerNavHost() {
    val navController = rememberNavController()
    val app = LocalContext.current.applicationContext as HabitTrackerApp
    val repository = HabitRepository(app.database.habitDao())

    NavHost(navController = navController, startDestination = Routes.HABIT_LIST) {
        composable(Routes.HABIT_LIST) {
            val vm: HabitListViewModel = viewModel(
                factory = HabitListViewModel.Factory(repository)
            )
            val scope = rememberCoroutineScope()
            val context = LocalContext.current
            HabitListScreen(
                viewModel = vm,
                onAddHabit = { navController.navigate(Routes.ADD_HABIT) },
                onHabitClick = { id -> navController.navigate(Routes.habitDetail(id)) },
                onExportHabitsCsv = {
                    scope.launch {
                        val csv = vm.buildHabitsExportCsv()
                        HabitCsvShare.share(context, csv)
                    }
                },
            )
        }

        composable(Routes.ADD_HABIT) {
            val vm: HabitListViewModel = viewModel(
                factory = HabitListViewModel.Factory(repository)
            )
            AddHabitScreen(
                viewModel = vm,
                onBack = { navController.popBackStack() },
            )
        }

        composable(
            Routes.HABIT_DETAIL,
            arguments = listOf(navArgument("habitId") { type = NavType.LongType }),
        ) { backStackEntry ->
            val habitId = backStackEntry.arguments?.getLong("habitId") ?: return@composable
            val vm: HabitDetailViewModel = viewModel(
                factory = HabitDetailViewModel.Factory(repository, habitId)
            )
            HabitDetailScreen(
                viewModel = vm,
                onBack = { navController.popBackStack() },
            )
        }
    }
}
