package com.roastkoff.todolist.data

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import com.roastkoff.todolist.model.Task
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import kotlinx.serialization.json.Json

class DataStoreTaskRepository(
    private val dataStore: DataStore<Preferences>
) : TaskRepository {

    private val tasksKey = stringPreferencesKey("tasks")

    override suspend fun addTask(task: Task) {
        dataStore.edit { preferences ->
            val currentTasks = getTasks().first()
            val updatedTasks = currentTasks + task
            preferences[tasksKey] = Json.encodeToString(updatedTasks)
        }
    }

    override fun getTasks(): Flow<List<Task>> {
        return dataStore.data.map { preferences ->
            val tasksJson = preferences[tasksKey] ?: "[]"
            try {
                Json.decodeFromString<List<Task>>(tasksJson)
            } catch (e: Exception) {
                emptyList()
            }
        }
    }

    override suspend fun toggleTask(taskId: Int) {
        dataStore.edit { preferences ->
            val currentTasks = getTasks().first()
            val updatedTasks = currentTasks.map {
                if (it.id == taskId) it.copy(isChecked = !it.isChecked) else it
            }
            preferences[tasksKey] = Json.encodeToString(updatedTasks)
        }
    }
}
