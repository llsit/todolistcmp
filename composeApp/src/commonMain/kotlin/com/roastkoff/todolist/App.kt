package com.roastkoff.todolist

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.toMutableStateList
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.roastkoff.todolist.ui.BackgroundColor
import com.roastkoff.todolist.ui.GridScreen
import com.roastkoff.todolist.ui.ListScreen
import com.roastkoff.todolist.ui.Task
import com.roastkoff.todolist.ui.ViewMode

@Composable
@Preview
fun App() {
    val sampleTasks = listOf(
        Task(1, "Plan Japan trip & book tickets", "✈️", "2 days overdue", isOverdue = true),
        Task(2, "Check my book reviews and reply to fan mail", "📘", "1 day"),
        Task(3, "Weekly grocery", "🛒", "2 days"),
        Task(4, "Pick up jacket from dry clean", "🫧", "3 days"),
        Task(5, "Email Mark the invoice", "💌", "4 days"),
        Task(6, "Presentation follow up", "🖥️", "1 week"),
    )

    var viewMode by remember { mutableStateOf(ViewMode.GRID) }
    val tasks = remember { sampleTasks.map { it.copy() }.toMutableStateList() }

    MaterialTheme {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(BackgroundColor)
        ) {
            when (viewMode) {
                ViewMode.GRID -> GridScreen(
                    tasks = tasks,
                    onToggleView = { viewMode = ViewMode.LIST },
                    onCheckTask = { id ->
                        val idx = tasks.indexOfFirst { it.id == id }
                        if (idx >= 0) tasks[idx] =
                            tasks[idx].copy(isChecked = !tasks[idx].isChecked)
                    }
                )

                ViewMode.LIST -> ListScreen(
                    tasks = tasks,
                    onToggleView = { viewMode = ViewMode.GRID },
                    onCheckTask = { id ->
                        val idx = tasks.indexOfFirst { it.id == id }
                        if (idx >= 0) tasks[idx] =
                            tasks[idx].copy(isChecked = !tasks[idx].isChecked)
                    }
                )
            }
        }
    }
}