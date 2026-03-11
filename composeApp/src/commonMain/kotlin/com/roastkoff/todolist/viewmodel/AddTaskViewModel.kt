package com.roastkoff.todolist.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.roastkoff.todolist.domain.AddTaskUseCase
import com.roastkoff.todolist.model.Task
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.launch

class AddTaskViewModel(
    private val addTaskUseCase: AddTaskUseCase
) : ViewModel() {

    private val _uiEvent = MutableSharedFlow<AddTaskUiEvent>()
    val uiEvent = _uiEvent.asSharedFlow()

    fun addTask(title: String, emoji: String, dueLabel: String) {
        viewModelScope.launch {
            val task = Task(
                id = (0..1000000).random(), // Simple ID generation
                title = title,
                emoji = emoji,
                dueLabel = dueLabel
            )
            val result = addTaskUseCase(task)
            if (result.isSuccess) {
                _uiEvent.emit(AddTaskUiEvent.Success)
            } else {
                _uiEvent.emit(AddTaskUiEvent.Error("Failed to add task"))
            }
        }
    }
}

sealed class AddTaskUiEvent {
    object Success : AddTaskUiEvent()
    data class Error(val message: String) : AddTaskUiEvent()
}
