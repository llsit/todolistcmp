package com.roastkoff.todolist.domain

import com.roastkoff.todolist.data.TaskRepository
import com.roastkoff.todolist.model.Task

class AddTaskUseCase(private val repository: TaskRepository) {
    suspend operator fun invoke(task: Task): Result<Unit> {
        return try {
            repository.addTask(task)
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
