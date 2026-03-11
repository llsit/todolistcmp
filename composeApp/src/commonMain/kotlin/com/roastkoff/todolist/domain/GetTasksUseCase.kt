package com.roastkoff.todolist.domain

import com.roastkoff.todolist.data.TaskRepository
import com.roastkoff.todolist.model.Task
import kotlinx.coroutines.flow.Flow

class GetTasksUseCase(private val repository: TaskRepository) {
    operator fun invoke(): Flow<List<Task>> {
        return repository.getTasks()
    }
}
