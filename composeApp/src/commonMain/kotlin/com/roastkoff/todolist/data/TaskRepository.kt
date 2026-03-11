package com.roastkoff.todolist.data

import com.roastkoff.todolist.model.Task
import kotlinx.coroutines.flow.Flow

interface TaskRepository {
    suspend fun addTask(task: Task)
    fun getTasks(): Flow<List<Task>>
    suspend fun toggleTask(taskId: Int)
}
