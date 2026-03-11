package com.roastkoff.todolist.ui

import android.widget.Toast
import org.koin.core.component.KoinComponent
import org.koin.core.component.inject
import android.content.Context

object ToastHelper : KoinComponent {
    val context: Context by inject()
}

actual fun showToast(message: String) {
    Toast.makeText(ToastHelper.context, message, Toast.LENGTH_SHORT).show()
}
