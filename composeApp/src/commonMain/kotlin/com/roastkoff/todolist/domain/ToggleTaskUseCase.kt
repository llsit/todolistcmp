package com.roastkoff.todolist.domain

import com.roastkoff.todolist.data.TaskRepository

class ToggleTaskUseCase(private val repository: TaskRepository) {
    suspend operator fun invoke(taskId: Int) {
        repository.toggleTask(taskId)
    }
}
