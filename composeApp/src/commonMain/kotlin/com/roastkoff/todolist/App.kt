package com.roastkoff.todolist

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.toMutableStateList
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.ui.NavDisplay
import com.roastkoff.todolist.ui.AddTaskScreen
import com.roastkoff.todolist.ui.HomeScreen
import com.roastkoff.todolist.ui.LoginScreen
import com.roastkoff.todolist.ui.ProfileScreen
import com.roastkoff.todolist.ui.Task
import com.roastkoff.todolist.ui.theme.BackgroundColor
import kotlinx.serialization.Serializable
import org.koin.compose.koinInject
import org.koin.compose.navigation3.koinEntryProvider
import org.koin.core.annotation.KoinExperimentalAPI
import org.koin.dsl.module
import org.koin.dsl.navigation3.navigation

@Serializable
data object RouteA : NavKey

@Serializable
data object RouteLogin : NavKey

@Serializable
data object AddTaskRoute : NavKey

@Serializable
data object ProfileRoute : NavKey

@OptIn(KoinExperimentalAPI::class)
val routesModule = module {
    navigation<ProfileRoute> {
        ProfileScreen()
    }

    navigation<RouteLogin> {
        LoginScreen {
            get<Navigator>().goTo(RouteA)
        }
    }

    navigation<RouteA> {
        RootNavScreen(
            onNavigateAddTask = { get<Navigator>().goTo(AddTaskRoute) },
            onClickProfile = { get<Navigator>().goTo(ProfileRoute) }
        )
    }

    navigation<AddTaskRoute> {
        AddTaskScreen { get<Navigator>().goBack() }
    }
}

@OptIn(KoinExperimentalAPI::class)
@Composable
@Preview
fun App() {

    val navigator: Navigator = koinInject()
    val entryProvider = koinEntryProvider<Any>()

    NavDisplay(
        backStack = navigator.backStack,
        onBack = { navigator.goBack() },
        entryProvider = entryProvider
    )
}

@Composable
fun RootNavScreen(onNavigateAddTask: () -> Unit, onClickProfile: () -> Unit) {
    val sampleTasks = listOf(
        Task(1, "Plan Japan trip & book tickets", "✈️", "2 days overdue", isOverdue = true),
        Task(2, "Check my book reviews and reply to fan mail", "📘", "1 day"),
        Task(3, "Weekly grocery", "🛒", "2 days"),
        Task(4, "Pick up jacket from dry clean", "🫧", "3 days"),
        Task(5, "Email Mark the invoice", "💌", "4 days"),
        Task(6, "Presentation follow up", "🖥️", "1 week"),
    )

    val tasks = remember { sampleTasks.map { it.copy() }.toMutableStateList() }

    MaterialTheme {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(BackgroundColor)
        ) {
            HomeScreen(
                tasks = tasks,
                onCheckTask = { id ->
                    val idx = tasks.indexOfFirst { it.id == id }
                    if (idx >= 0) tasks[idx] =
                        tasks[idx].copy(isChecked = !tasks[idx].isChecked)
                },
                onClickAddTask = onNavigateAddTask,
                onClickProfile = onClickProfile
            )
        }
    }
}