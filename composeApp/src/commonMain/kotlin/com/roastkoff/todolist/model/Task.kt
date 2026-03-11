package com.roastkoff.todolist.model

import kotlinx.serialization.Serializable

@Serializable
data class Task(
    val id: Int,
    val title: String,
    val emoji: String,
    val dueLabel: String,
    val isOverdue: Boolean = false,
    var isChecked: Boolean = false
)

@Serializable
data class TaskCategory(val emoji: String, val label: String)
