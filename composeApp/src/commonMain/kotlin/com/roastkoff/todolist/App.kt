package com.roastkoff.todolist

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.ui.NavDisplay
import com.roastkoff.todolist.ui.AddTaskScreen
import com.roastkoff.todolist.ui.HomeScreen
import com.roastkoff.todolist.ui.LoginScreen
import com.roastkoff.todolist.ui.ProfileScreen
import com.roastkoff.todolist.ui.theme.BackgroundColor
import kotlinx.serialization.Serializable
import org.koin.compose.koinInject
import org.koin.compose.navigation3.koinEntryProvider
import org.koin.core.annotation.KoinExperimentalAPI
import org.koin.dsl.module
import org.koin.dsl.navigation3.navigation

@Serializable
data object Home : NavKey

@Serializable
data object Login : NavKey

@Serializable
data object AddTask : NavKey

@Serializable
data object Profile : NavKey

@OptIn(KoinExperimentalAPI::class)
val routesModule = module {
    navigation<Profile> {
        ProfileScreen()
    }

    navigation<Login> {
        LoginScreen {
            get<Navigator>().goTo(Home)
        }
    }

    navigation<Home> {
        RootNavScreen(
            onNavigateAddTask = { get<Navigator>().goTo(AddTask) },
            onClickProfile = { get<Navigator>().goTo(Profile) }
        )
    }

    navigation<AddTask> {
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
    MaterialTheme {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(BackgroundColor)
        ) {
            HomeScreen(
                onClickAddTask = onNavigateAddTask,
                onClickProfile = onClickProfile
            )
        }
    }
}
